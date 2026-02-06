package com.microservices.gateway.configTopic;

import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(KafkaProperties.class)
public class KafkaPropertiesConfig {


    // Este bean se crea y se llena con los valores de application.yml (spring.kafka.*)
    @Bean
    public KafkaProperties kafkaProperties() {
        return new KafkaProperties();
    }
}
