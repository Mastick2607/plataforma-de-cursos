package com.microservices.gateway.producer;

import com.microservice.shared.event.CourseEnrollmentEventDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.reactive.ReactiveKafkaProducerTemplate;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
@Component // 1. Indica que es un bean de Spring
@RequiredArgsConstructor
@Slf4j
public class Producer {

    private static final String ENROLLMENT_TOPIC = "enrollment-events";

    private final ReactiveKafkaProducerTemplate<String, CourseEnrollmentEventDTO> kafkaTemplate;

    public Mono<Void> sendEnrollmentMessage(CourseEnrollmentEventDTO dto){

       String UserId = dto.getUserId().toString();

        log.info("GATEWAY -> Produciendo evento", ENROLLMENT_TOPIC);

        return kafkaTemplate.send(ENROLLMENT_TOPIC,UserId,dto)
                .doOnSuccess(sendResult -> {
                    // Log de éxito: se ejecuta cuando Kafka ACABA de confirmar la recepción
                    log.info("GATEWAY -> Envío exitoso. Partition: {}, Offset: {}",
                            sendResult.recordMetadata().partition(),
                            sendResult.recordMetadata().offset());
                })
                .doOnError(e -> {
                    // Log de error: si falla la conexión o el envío
                    log.error("GATEWAY -> ERROR al enviar evento ", e.getMessage());
                })
                // Convertimos el Mono<SenderResult> a Mono<Void> para que el controlador no reciba detalles de Kafka.
                .then();
    }

    }


