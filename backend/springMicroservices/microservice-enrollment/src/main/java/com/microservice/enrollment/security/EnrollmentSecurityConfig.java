package com.microservice.enrollment.security;

import com.microservice.enrollment.security.filters.EnrollmentJwtAuthorizationFilter;
import com.microservice.enrollment.security.jwt.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableGlobalMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
@EnableGlobalMethodSecurity(prePostEnabled = true)
public class EnrollmentSecurityConfig {


//        @Autowired
//        JwtUtils jwtUtils;

        @Autowired
        EnrollmentJwtAuthorizationFilter jwtAuthorizationFilter;

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

            return httpSecurity
                    .csrf(csrf -> csrf.disable())
                    .authorizeHttpRequests(auth -> {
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
