package com.microservice.auth.security;

import com.microservice.auth.entity.UserEntity;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class JwtService {
/*
    @Value("${jwt.secret}")
    private String secretKey;

    private final long EXPIRATION = 100 * 60 *60;

public String generateToken(UserEntity user){

    return Jwts.builder()
            .setSubject(user.getEmail())
            .claim("role",user.getRole())
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION))
            .signWith(Keys.hmacShaKeyFor(secretKey.getBytes()), SignatureAlgorithm.HS256)
            .compact();
}

public Claims extractClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(secretKey.getBytes())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean isValid(String token, UserEntity user){

    final String email = extractClaims(token).getSubject();
    return email.equals(user.getEmail()) && !isTokenExpired(token);
    }


    private boolean isTokenExpired(String token){

      return extractClaims(token).getExpiration().before(new Date());
     }

*/



}
