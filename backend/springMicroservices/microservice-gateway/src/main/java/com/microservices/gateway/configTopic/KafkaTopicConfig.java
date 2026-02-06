package com.microservices.gateway.configTopic;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.config.TopicConfig;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaTopicConfig {

//    public static final String ENROLLMENT_TOPIC = "enrollment-events";
//    @Bean
//    public NewTopic generateTopic(){
//
//        Map<String, String> configurations = new HashMap<>();
//        configurations.put(TopicConfig.CLEANUP_POLICY_CONFIG,TopicConfig.CLEANUP_POLICY_DELETE);
//        configurations.put(TopicConfig.RETENTION_MS_CONFIG, "86400000");//Tiempo de retencion de mensajes - por defecto -1
//        configurations.put(TopicConfig.SEGMENT_BYTES_CONFIG, "1073741824");//Tiempo maximo del segmento - 1GB
//        configurations.put(TopicConfig.MAX_MESSAGE_BYTES_CONFIG, "1000012");//Tamaño maximo de cada mensaje - por defecto 1MB
//
//        return TopicBuilder.name(ENROLLMENT_TOPIC)
//                .partitions(1)
//                .replicas(2)
//                .configs(configurations)
//                .build();
//
//    }
}
