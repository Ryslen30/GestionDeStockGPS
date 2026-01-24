package com.stage.GestionGPS.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private Long expiration;

    // Generate token
    public String generateToken(String codeBureau) {
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, codeBureau);
    }

    // Create token with claims
    private String createToken(Map<String, Object> claims, String subject) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);

        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .setClaims(claims)              // ✅ setClaims (not claims)
                .setSubject(subject)            // ✅ setSubject (not subject)
                .setIssuedAt(now)              // ✅ setIssuedAt (not issuedAt)
                .setExpiration(expiryDate)     // ✅ setExpiration (not expiration)
                .signWith(key, SignatureAlgorithm.HS256)  // ✅ signWith with algorithm
                .compact();
    }

    // Extract codeBureau from token
    public String extractCodeBureau(String token) {
        return extractAllClaims(token).getSubject();
    }

    // Extract all claims
    private Claims extractAllClaims(String token) {
        SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        return Jwts.parserBuilder()            // ✅ parserBuilder (not parser)
                .setSigningKey(key)            // ✅ setSigningKey
                .build()
                .parseClaimsJws(token)         // ✅ parseClaimsJws (not parseSignedClaims)
                .getBody();                    // ✅ getBody (not getPayload)
    }

    // Check if token is expired
    public Boolean isTokenExpired(String token) {
        return extractAllClaims(token).getExpiration().before(new Date());
    }

    // Validate token
    public Boolean validateToken(String token, String codeBureau) {
        final String extractedCodeBureau = extractCodeBureau(token);
        return (extractedCodeBureau.equals(codeBureau) && !isTokenExpired(token));
    }
}