package com.microservice.payments.config;

/*import feign.RequestInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Configuration
public class FeignSecurityConfiguration {


    @Bean
    public RequestInterceptor requestTokenBearerInterceptor(){

        return template -> {
            // 1. Obtiene el objeto Authentication del contexto de seguridad del thread
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            // 2. Verifica que haya un usuario autenticado y que sea un token JWT
            if (authentication != null && authentication instanceof JwtAuthenticationToken) {

                // Extrae el token (la cadena JWT)
                String tokenValue = ((JwtAuthenticationToken) authentication).getToken().getTokenValue();

                // 3. Añade el token completo a la cabecera de la solicitud Feign
                template.header("Authorization", "Bearer " + tokenValue);
                System.out.println("DEBUG: Token JWT propagado a Feign."); // Línea de depuración
            } else {
                System.out.println("DEBUG: No se encontró token JWT en SecurityContextHolder.");
            }
        };
    }

}
*/