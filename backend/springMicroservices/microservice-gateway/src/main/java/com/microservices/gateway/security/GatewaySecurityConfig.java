package com.microservices.gateway.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableReactiveMethodSecurity;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.server.SecurityWebFilterChain;

// Gateway Service - GatewaySecurityConfig.java
@Configuration
@EnableWebFluxSecurity
@EnableReactiveMethodSecurity
public class GatewaySecurityConfig {

 /*   @Autowired
    private JwtAuthenticationManager authenticationManager;

    @Autowired
    private SecurityContextRepository securityContextRepository;
*/
    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http,
                                                         JwtReactiveAuthenticationManager jwtReactiveAuthenticationManager,
                                                         JwtServerSecurityContextRepository jwtServerSecurityContextRepository
                                                         ) {
        return http
                // Nueva sintaxis para Spring Security 6.1+
                .csrf(csrf -> csrf.disable())
                .formLogin(formLogin -> formLogin.disable())
                .httpBasic(httpBasic -> httpBasic.disable())
                .authenticationManager(jwtReactiveAuthenticationManager)
                .securityContextRepository(jwtServerSecurityContextRepository)
                .authorizeExchange(exchanges -> exchanges
                        // ADAPTAR: Rutas de tu Auth Service actual
                            .pathMatchers("/api/user/login", "/api/auth/register").permitAll()
                        .pathMatchers("/api/user/hello").permitAll()
                        .pathMatchers(HttpMethod.GET, "/api/payments/success", "/api/payments/cancel").permitAll()
                        .pathMatchers(HttpMethod.POST, "/api/payments/webhook").permitAll()
                       // .pathMatchers("/api/payments/**").permitAll()

                        // MIGRAR: Permisos que tenías en Auth SecurityConfig
                        .pathMatchers(HttpMethod.POST, "/api/payments/checkout").hasAnyRole("STUDENT")
                        .pathMatchers(HttpMethod.POST, "/api/user/create").hasAnyRole("ADMIN", "TEACHER")
                        .pathMatchers(HttpMethod.DELETE, "/api/user/delete").hasRole("ADMIN")
                        .pathMatchers("/api/user/create").authenticated()
                        .pathMatchers("/api/user/hellosecured").hasAnyRole("ADMIN")
                        // AGREGAR: Rutas de otros microservicios
                        .pathMatchers(HttpMethod.GET, "/api/student/**").hasAnyRole("ADMIN", "TEACHER", "STUDENT")
                        .pathMatchers(HttpMethod.POST, "/api/student/**").hasAnyRole("ADMIN", "TEACHER","STUDENT")
                        .pathMatchers(HttpMethod.GET, "/api/course/**").hasAnyRole("ADMIN", "TEACHER", "STUDENT")
                        .pathMatchers(HttpMethod.POST, "/api/course/**").hasAnyRole("ADMIN", "TEACHER")
                        .pathMatchers(HttpMethod.POST, "/api/teacher/**").hasAnyRole("ADMIN", "TEACHER")
                        .pathMatchers(HttpMethod.GET, "/api/teacher/**").hasAnyRole("ADMIN", "TEACHER")

                  //      .pathMatchers(HttpMethod.POST, "/api/gateway/enrollment").hasAnyRole("ADMIN", "STUDENT")

                        // El endpoint para consultar el historial de pagos
                        //.pathMatchers(HttpMethod.POST, "/api/payments/**").hasAnyRole("ADMIN", "STUDENT")

                        .anyExchange().authenticated()
                )
                .build();
    }
}