package com.microservices.gateway.configTopic;

//import com.fasterxml.jackson.databind.JsonSerializer;
import com.microservice.shared.event.CourseEnrollmentEventDTO;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.kafka.support.serializer.JsonSerializer;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.core.reactive.ReactiveKafkaProducerTemplate;
import reactor.kafka.sender.SenderOptions;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class ReactiveKafkaProducerConfig {

    private final KafkaProperties kafkaProperties;

    // Spring Boot inyecta automáticamente KafkaProperties (de application.yml)
    public ReactiveKafkaProducerConfig(KafkaProperties kafkaProperties) {
        this.kafkaProperties = kafkaProperties;
    }

    // 1. Configura las propiedades específicas para el productor
 /*   @Bean
    public Map<String, Object> producerConfigs() {
        // Obtenemos las propiedades base de application.yml (ej: bootstrap-servers)
        Map<String, Object> props = new HashMap<>(kafkaProperties.buildProducerProperties());

        // Clave: String | Valor: El DTO será serializado a JSON
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);

        // Opcional: Configuraciones recomendadas para producción
        // props.put(ProducerConfig.ACKS_CONFIG, "all"); // Esperar confirmación de todos los réplicas
        // props.put(ProducerConfig.RETRIES_CONFIG, 3); // Reintentos en caso de fallo

        return props;
    }

    // 2. Crea la factoría de productor estándar de Spring Kafka
    @Bean
 //   @Primary
    public ProducerFactory<Object, Object> producerFactory() {
        return new DefaultKafkaProducerFactory<>(producerConfigs());
    }


  */


    @Bean
    public ProducerFactory<String, CourseEnrollmentEventDTO> producerFactory() {
        // La lógica de configuración se mueve aquí:
        Map<String, Object> props = new HashMap<>(kafkaProperties.buildProducerProperties());

        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);

        return new DefaultKafkaProducerFactory<>(props);
    }

    // 3. Crea la plantilla reactiva de Kafka que usaremos en el productor
    // Este es el bean que inyecta EnrollmentProducer
    @Bean
    public ReactiveKafkaProducerTemplate<String, CourseEnrollmentEventDTO> reactiveKafkaProducerTemplate(
            // Spring ahora inyecta el ProducerFactory que acabamos de definir
            ProducerFactory<String, CourseEnrollmentEventDTO> producerFactory) {

        SenderOptions<String, CourseEnrollmentEventDTO> senderOptions =
                SenderOptions.create(producerFactory.getConfigurationProperties());

        return new ReactiveKafkaProducerTemplate<>(senderOptions);
    }
}
