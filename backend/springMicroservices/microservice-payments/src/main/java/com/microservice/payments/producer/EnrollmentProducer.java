package com.microservice.payments.producer;

import com.microservice.shared.event.CourseEnrollmentEventDTO;
import com.microservice.shared.event.UserCreatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class EnrollmentProducer {

    private final KafkaTemplate<String, CourseEnrollmentEventDTO> kafkaTemplate;
    private static final String TOPIC = "enrollment-events";


    public EnrollmentProducer(KafkaTemplate<String, CourseEnrollmentEventDTO> kafkaTemplate)
    {
        this.kafkaTemplate = kafkaTemplate;

    }

    public void sendEnrollmentCreatedEvent(CourseEnrollmentEventDTO event){
        // Usa el userId como clave para asegurar el orden de los mensajes por usuario.
        kafkaTemplate.send(TOPIC,String.valueOf(event.getUserId()),event);
        System.out.println("-> AUTH: CourseEnrollmentEventDTO enviado al tópico " + TOPIC);

    }
}
