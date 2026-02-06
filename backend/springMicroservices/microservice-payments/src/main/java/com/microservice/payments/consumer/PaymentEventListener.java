package com.microservice.payments.consumer;

import com.microservice.payments.model.entity.Payment;
import com.microservice.payments.model.entity.PaymentStatus;
import com.microservice.payments.service.PaymentService;
import com.microservice.payments.service.PaymentServiceImpl;
import com.microservice.shared.event.CourseEnrollmentEventDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Slf4j
public class PaymentEventListener {

/*
    @Autowired
    private PaymentServiceImpl paymentService;


    @KafkaListener(topics = "enrollment-events", groupId ="payment-group" )
    public void handleEnrollmentCreateEvent( CourseEnrollmentEventDTO event){
        log.info("PAYMENTS CONSUMER -> Recibido evento de Inscripcion/Pago(1). EventId: {}", event.getEventId());

        Payment payment = Payment.builder()
                .eventId(event.getEventId())
                .userId(event.getUserId())
                .courseId(event.getCourseId())
                .transactionDate(event.getEnrollmentDate())
                .status(PaymentStatus.COMPLETED)
                .amountTotal(event.getAmountTotal())
                .currency(event.getCurrency())
                .paymentMethod(event.getPaymentMethod())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        try{
        paymentService.save(payment);

        } catch (Exception e) {
            log.error("Fallo crítico al procesar pago con EventId {}: {}", event.getEventId(), e.getMessage());
            // Manejo de errores de Kafka...
        }
    }


 */
}
