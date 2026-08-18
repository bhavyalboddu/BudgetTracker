package com.bhavya.authservice.service;
import javax.crypto.SecretKey;

import org.springframework.stereotype.Service;
import com.bhavya.authservice.model.User;

import io.jsonwebtoken.Jwts;

@Service
public class JWTService {

    private final SecretKey key;

    public JWTService() {
        key = Jwts.SIG.HS256.key().build();
    }

    public String generateToken(User user) {
        String jwt = Jwts.builder()
        .subject(user.getEmail())
        .claim("userId", user.getId())
        .signWith(key)
        .compact();
        return jwt;
    }

    public Long extractUserId(String token, SecretKey key) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().get("userId", Long.class);
    }

    public String extractEmail(String token, SecretKey key) {
        return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload().getSubject();
    }
}
