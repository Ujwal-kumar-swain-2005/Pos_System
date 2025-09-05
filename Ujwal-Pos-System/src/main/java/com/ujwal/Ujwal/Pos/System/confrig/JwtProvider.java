package com.ujwal.Ujwal.Pos.System.confrig;

import io.jsonwebtoken.*;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;

@Component
public class JwtProvider {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    private SecretKey secretKey;

    @PostConstruct
    public void init() {
        this.secretKey = new SecretKeySpec(secret.getBytes(StandardCharsets.UTF_8), "HmacSHA512");
        System.out.println("JWT Secret Initialized: " + Base64.getEncoder().encodeToString(secretKey.getEncoded()));
    }

    public Long getUserIdFromToken(String token) {
        Claims claims = parseToken(cleanToken(token));
        return Long.valueOf(claims.getSubject());
    }

    public String getUserRoleFromToken(String token) {
        Claims claims = parseToken(cleanToken(token));
        return claims.get("role", String.class);
    }

    public String generateToken(String username) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + expiration);

        System.out.println("Secret at token generation: " + Base64.getEncoder().encodeToString(secretKey.getEncoded()));

        return Jwts.builder()
                .subject(username)
                .issuedAt(now)
                .expiration(expiry)
                .signWith(secretKey, Jwts.SIG.HS512)
                .compact();
    }

    public String getUsernameFromToken(String token) {
        Claims claims = parseToken(cleanToken(token));
        return claims.getSubject();
    }

    public boolean validateToken(String token) {
        try {
            System.out.println("Secret at token validation: " + Base64.getEncoder().encodeToString(secretKey.getEncoded()));
            parseToken(cleanToken(token));
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    private String cleanToken(String token) {
        if (token == null || token.trim().isEmpty()) {
            throw new IllegalArgumentException("Token cannot be null or empty");
        }

        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }

        String cleanToken = token.replaceAll("\\s+", "");

        if (cleanToken.split("\\.").length != 3) {
            throw new IllegalArgumentException("Invalid JWT token format");
        }

        return cleanToken;
    }

    private Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
