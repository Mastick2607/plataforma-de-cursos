package com.microservices.gateway.security;

import com.microservices.gateway.security.jwt.JwtUtils;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.ReactiveAuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;

@Component
@Slf4j
@RequiredArgsConstructor
public class JwtReactiveAuthenticationManager implements ReactiveAuthenticationManager {

    @Autowired
    private  JwtUtils jwtUtils;

    @Override
    public Mono<Authentication> authenticate(Authentication authentication) {
        String authToken = authentication.getCredentials().toString();

        try {
            if (jwtUtils.isTokenValid(authToken)) {
                String username = jwtUtils.getUsernameFromToken(authToken);
                Claims claims = jwtUtils.extractAllClaims(authToken);

                // Extraer roles del token
                List<String> roles = (List<String>) claims.get("roles");

                if (roles == null || roles.isEmpty()) {
                    log.warn("No roles found in token for user: {}", username);
                    return Mono.empty();
                }

                List<GrantedAuthority> authorities = roles.stream()
                        .map(SimpleGrantedAuthority::new)
                        .collect(Collectors.toList());

                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(username, null, authorities);

                log.debug("Authentication successful for user: {} with roles: {}", username, roles);
                return Mono.just(auth);
            } else {
                log.warn("Invalid JWT token");
                return Mono.empty();
            }
        } catch (Exception e) {
            log.error("JWT authentication error: {}", e.getMessage());
            return Mono.empty();
        }
    }
}
