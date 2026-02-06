package com.microservices.gateway.security.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
@Slf4j
public class JwtUtils {


    @Value("${jwt.secret}")
    private String secretKey;


    @Value("${jwt.expiration}")
    private String timeExpiration;

    //Generar Token de acceso
    public String generateAccesToken(String username, Collection<? extends GrantedAuthority> authorities){

        //Extraer roles para incluir en el token
        List<String> roles = authorities.stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        Map<String,Object> claims = new HashMap<>();
        claims.put("roles",roles);
        claims.put("username",username);
        /////////////////////////////////////////////////////

        return Jwts.builder()
                .setClaims(claims)
                .setSubject(username)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + Long.parseLong(timeExpiration)))
                .signWith(getSignatureKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    // AGREGAR: Métodos para extraer roles
    public List<String> getRolesFromToken(String token){
        Claims claims = extractAllClaims(token);
        return (List <String>) claims.get("roles");
    }

    //obtener firma del token
    public Key getSignatureKey(){
        byte[] keyBytes = Decoders.BASE64.decode((secretKey));
        return Keys.hmacShaKeyFor(keyBytes);
    }

    //Validar token de acceso
    public Boolean isTokenValid(String token){

        try{
            Jwts.parserBuilder()
                    .setSigningKey(getSignatureKey())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
            return true;

        } catch (Exception e) {
            log.error("invalid Token, error: ".concat(e.getMessage()));
            return false;
        }
    }

    //obtener el username del token por medio del metodo que extrajo solo un claim
    public String  getUsernameFromToken(String token){
        return  getClaim(token,Claims::getSubject);
    }


    //Obtener un solo claim
    public <T> T getClaim(String token, Function<Claims,T> claimsTFunction){

        Claims claims = extractAllClaims(token);
        return claimsTFunction.apply(claims);
    }

    //Obtener todos los claims del token
    public Claims extractAllClaims(String token){
        return   Jwts.parserBuilder()
                .setSigningKey(getSignatureKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }



}
