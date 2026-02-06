package com.microservices.gateway.controller;

import com.microservice.shared.event.CourseEnrollmentEventDTO;
import com.microservices.gateway.dto.EnrollmentRequestDTO;
import com.microservices.gateway.producer.Producer;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/gateway")
public class EnrollmentController {

//    @Autowired
//    private CourseEnrollmentEventDTO courseEnrollmentEventDTO;

    @Autowired
    private Producer enrollmentProducer;
//
//    @PostMapping("/enrollment")
//    @ResponseStatus(HttpStatus.CREATED)
//    public Mono<ResponseEntity<String>> handleEnrollment(@Valid @RequestBody EnrollmentRequestDTO request) {
//
//        try {
//            CourseEnrollmentEventDTO event = CourseEnrollmentEventDTO.builder()
//                    .eventId(UUID.randomUUID().toString())
//                    .courseId(request.getCourseId())
//                    .userId(request.getUserId())
//                    .enrollmentDate(request.getEnrollmentDate())// Fecha/hora en que se inició la inscripción
//                    .amountTotal(request.getAmountTotal())              // Cantidad total a pagar (Pagos)
//                    .currency(request.getCurrency())           // Moneda (ej: "USD", "COP")
//                    .paymentMethod(request.getPaymentMethod())
//                    .build();
//
//            Mono<Void> producerResult = enrollmentProducer.sendEnrollmentMessage(event);
//            return producerResult
//                    .then(Mono.just(new ResponseEntity<>("Proceso de inscripción iniciado.", HttpStatus.ACCEPTED)))
//                    .onErrorResume(e -> Mono.just(new ResponseEntity<>("Error interno.", HttpStatus.INTERNAL_SERVER_ERROR)));
//
//        } catch (Exception e) {
//            log.error("Error al extraer userId del token: {}", e.getMessage());
//            return Mono.just(new ResponseEntity<>("Token inválido o expirado.", HttpStatus.FORBIDDEN));
//        }
//    }
}





