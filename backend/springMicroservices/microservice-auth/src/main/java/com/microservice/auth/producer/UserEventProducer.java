package com.microservice.auth.producer;
import com.microservice.shared.event.UserCreatedEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class UserEventProducer {

    private final KafkaTemplate<String, UserCreatedEvent> kafkaTemplate;
   private static final String TOPIC = "user-events";


   public UserEventProducer(KafkaTemplate<String, UserCreatedEvent> kafkaTemplate)
   {
       this.kafkaTemplate = kafkaTemplate;

   }

   public void  sendUserCreatedEvent(UserCreatedEvent event){
       // Usa el userId como clave para asegurar el orden de los mensajes por usuario.
       kafkaTemplate.send(TOPIC,String.valueOf(event.getUserId()),event);
       System.out.println("-> AUTH: UserCreatedEvent enviado al tópico " + TOPIC);

   }
}
