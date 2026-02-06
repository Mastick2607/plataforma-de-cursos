package com.microservice.payments.service;

import com.microservice.payments.client.EnrollmentClient;
import com.microservice.payments.exception.AlreadyEnrolledException;
import com.microservice.payments.model.dto.PaymentRequest;
import com.microservice.payments.model.dto.StripeResponse;
import com.microservice.payments.model.entity.Payment;
import com.microservice.payments.model.entity.PaymentItem;
import com.microservice.payments.model.entity.PaymentStatus;
import com.microservice.payments.persistence.PaymentRepository;
import com.microservice.payments.producer.EnrollmentProducer;
import com.microservice.shared.event.CourseEnrollmentEventDTO;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class PaymentServiceImpl implements PaymentService {
 @Autowired
 private PaymentRepository paymentRepository;

    @Autowired
    private EnrollmentProducer enrollmentProducer;

    @Autowired
    private EnrollmentClient enrollmentClient;

 @Value("${stripe.secretKey}")
 private String secretKey;

//    @Override
//    public Payment save(Payment payment) {
//        try {
//            // Se intenta guardar...
//            Payment savedPayment = paymentRepository.save(payment);
//
//            return savedPayment;
//
//        } catch (DataIntegrityViolationException e) {
//            // Si la DB detecta un eventId duplicado, Hibernate la lanza.
//            log.warn("IDEMPOTENCIA DETECTADA: El EventId {} ya fue procesado. Ignorando mensaje duplicado.", payment.getEventId());
//            return null;
//
//        }
//    }

    @Override
    public StripeResponse initiatePayment(PaymentRequest request)  {
        Stripe.apiKey = secretKey;

        log.info("Iniciando proceso de pago para el usuario: {}", request.getUserId());

        // 1. Validación de Inscripción Previa (Evitar compras duplicadas)
        for (Long courseId : request.getCourseIds()) {
            boolean isEnrolled = enrollmentClient.isUserEnrolledInCourse(request.getUserId(), courseId);
            if (isEnrolled) {
                log.warn("El usuario {} ya está inscrito en el curso {}", request.getUserId(), courseId);
                throw new AlreadyEnrolledException("Ya posees el curso con ID: " + courseId + " en tu biblioteca.");
            }
        }

        // 1. Guardar una transacción PENDING
        // 2. Construcción del Objeto Maestro (Payment)
        Payment transaction = Payment.builder()
                .userId(request.getUserId())
               // .courseId(request.getCourseId())
                .amountTotal(request.getAmountTotal())
                .currency(request.getCurrency())
               // .quantity(request.getQuantity())
                .status(PaymentStatus.PENDING)
                .transactionDate(LocalDateTime.now())
                .createdAt(LocalDateTime.now())
                .build();


        // 3. Mapeo de Items del DTO a la Entidad (Detalle)
        request.getItems().forEach(itemDto -> {
            PaymentItem detail = PaymentItem.builder()
                    .courseId(itemDto.getCourseId())
                    .courseName(itemDto.getCourseName())
                    .price(itemDto.getPrice())
                    .quantity(itemDto.getQuantity() != null ? itemDto.getQuantity() : 1) // Manejo de cantidad
                    .build();

            // Sincronización bidireccional mediante el helper
            transaction.addPaymentItem(detail);
        });


        // 4. Guardado en Base de Datos (Persiste Payment y PaymentItems por CascadeType.ALL)
        Payment savedPaymentPending = paymentRepository.save(transaction);

        // 2. Crear Metadata para Stripe
        Map<String, String> metaData = new HashMap<>();
        metaData.put("userId", request.getUserId().toString());
        metaData.put("paymentId", savedPaymentPending.getId().toString());
        metaData.put("courseIds", request.getCourseIds().stream()
                .map(String::valueOf)
                .collect(Collectors.joining(",")));

        List<SessionCreateParams.LineItem> stripeLineItems = new ArrayList<>();

        savedPaymentPending.getItems().forEach(item -> {
        // Convertir monto a centavos
        Long amountInCents = item.getPrice().multiply(new java.math.BigDecimal(100)).longValue();

        SessionCreateParams.LineItem.PriceData.ProductData productData = SessionCreateParams.LineItem.PriceData.ProductData.builder()
                .setName(item.getCourseName()).build();

        SessionCreateParams.LineItem.PriceData priceData =  SessionCreateParams.LineItem.PriceData.builder()
                .setCurrency(savedPaymentPending.getCurrency())
                .setUnitAmount(amountInCents)
                .setProductData(productData)
                .build();

        SessionCreateParams.LineItem lineItem =  SessionCreateParams.LineItem.builder()
                .setQuantity(item.getQuantity().longValue())
                .setPriceData(priceData)
                .build();

            // Agregamos el item a la lista, osea en cada iteracion del foreach se agrega un objeto
            // de course a la lista de tipo  List<SessionCreateParams.LineItem>
            stripeLineItems.add(lineItem);
        });

        SessionCreateParams params = SessionCreateParams.builder()
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setSuccessUrl("http://localhost:8080/api/payments/success")
                .setCancelUrl("http://localhost:8080/api/payments/cancel")
                .addAllLineItem(stripeLineItems)
                .putAllMetadata(metaData)
                .build();

        Session session =null;

        try {

            session = Session.create(params);

            savedPaymentPending.setStripeTransactionId(session.getId());
            paymentRepository.save(savedPaymentPending);

        } catch (StripeException e) {
         System.out.println(e.getMessage());
        }

        return StripeResponse.builder()
                .status("SUCCESS")
                .message("Payment session created")
                .sessionId(session.getId())
                .sessionUrl(session.getUrl())
                .build();
    }

    @Override
    @Transactional
    public void handleSucessfulPayment(Session session) {

        // El tipo de retorno es void

        // 1. Extraer Metadata
        Map<String, String> metadata = session.getMetadata();
        Long userId = Long.valueOf(metadata.get("userId"));
        // agregar  el "paymentId" que viene de la metadata
        // Long paymentId = Long.valueOf(metadata.get("paymentId"));
        //modicar para traer varrios idcourses de la metadata
        //Long courseId = Long.valueOf(metadata.get("courseId"));
        // Recuperar la lista de IDs de cursos (venían separados por comas)
        String courseIdsRaw = metadata.get("courseIds");
        List<Long> courseIds = Arrays.stream(courseIdsRaw.split(","))
                .map(Long::valueOf)
                .collect(Collectors.toList());
        String stripeId = session.getId();

// 2. Buscar y actualizar la transacción PENDING (usando Optional)

        Optional<Payment> transactionOpt = paymentRepository.findByStripeTransactionId(stripeId);

        if (transactionOpt.isEmpty()) {
            log.warn("Webhook recibido para Stripe ID {} pero no se encontró la transacción en BD.", stripeId);
            return;
        }

        Payment transaction = transactionOpt.get();

        // 3. Actualizar el estado de la transacción a COMPLETED y los demas campos faltantes
        transaction.setStatus(PaymentStatus.COMPLETED);
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setPaymentMethod(session.getPaymentMethodTypes().get(0));
        paymentRepository.save(transaction);
        log.info("Transacción {} actualizada a COMPLETED. User: {}", stripeId, userId);


        String kafkaEventId = UUID.randomUUID().toString();

        // 4. Publicar el Evento Kafka (usando el Producer imperativo)
        CourseEnrollmentEventDTO event = CourseEnrollmentEventDTO.builder()
                .eventId(kafkaEventId)
                .userId(userId)
                .courseIds(courseIds)//modificar el enrollment(Consumer) para que pueda recibir varios courseIds
                .enrollmentDate(LocalDateTime.now())
               // .status("PAID_SUCCESS")
                .build();

        enrollmentProducer.sendEnrollmentCreatedEvent(event);

    }


}
