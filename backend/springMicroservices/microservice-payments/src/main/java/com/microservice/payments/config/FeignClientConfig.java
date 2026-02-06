package com.microservice.payments.config;

import com.microservice.payments.config.JWTRequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextListener;

@Configuration
public class FeignClientConfig {

    // 1. Bean para el RequestInterceptor (se aplicará a todos los Feign Clients)
    @Bean
    public JWTRequestInterceptor jwtRequestInterceptor() {
        return new JWTRequestInterceptor();
    }

    // 2. Bean crucial para habilitar el acceso a la solicitud actual (RequestContextHolder)
    @Bean
    public RequestContextListener requestContextListener() {
        return new RequestContextListener();
    }

}
