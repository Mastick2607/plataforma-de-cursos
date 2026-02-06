package com.microservice.payments.security;

import com.microservice.payments.security.filters.PaymentJwtAuthorizationFilter;
import com.microservice.payments.security.jwt.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class PaymentSecurityConfig {


        @Autowired
        JwtUtils jwtUtils;

        @Autowired
        PaymentJwtAuthorizationFilter jwtAuthorizationFilter;

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

            return httpSecurity
                    .csrf(csrf -> csrf.disable())
                    .authorizeHttpRequests(auth -> {
                        auth.requestMatchers(HttpMethod.GET, "/api/payments/success", "/api/payments/cancel").permitAll();

                        auth.requestMatchers(HttpMethod.POST, "/api/payments/webhook").permitAll();
//                        auth.requestMatchers(HttpMethod.POST, "/api/payments/checkout").permitAll();
//                        auth.requestMatchers(HttpMethod.GET, "/api/payments/sucess", "/api/payments/cancel").permitAll();

                        //       auth.requestMatchers(HttpMethod.POST, "/api/payments/**").permitAll();
                        // Todas las rutas de este microservicio requieren autenticación
                                  auth.anyRequest().authenticated();
                    })
                    .sessionManagement(session -> {
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
                    })
                    .addFilterBefore(jwtAuthorizationFilter, UsernamePasswordAuthenticationFilter.class) // Aquí se usa la variable de la instancia
                    .build();
        }
}
