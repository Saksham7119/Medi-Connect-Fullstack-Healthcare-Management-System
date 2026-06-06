package com.Medi_Connect.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }

    public String generateToken(Integer userId, String email, Integer userType) {

        return Jwts.builder()
                .setSubject(email)                          // email goes in "sub" field
                .claim("userId", userId)                    // our custom fields
                .claim("email", email)
                .claim("userType", userType)
                .setIssuedAt(new Date())                    // when token was created
                .setExpiration(new Date(System.currentTimeMillis() + expiration))  // when it expires
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)  // sign with our secret
                .compact();
    }

    public Claims getAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String getEmailFromToken(String token) {
        return getAllClaims(token).getSubject();
    }

    public Integer getUserIdFromToken(String token) {
        return getAllClaims(token).get("userId", Integer.class);
    }

    public Integer getUserTypeFromToken(String token) {
        return getAllClaims(token).get("userType", Integer.class);
    }

    public boolean isTokenExpired(String token) {
        Date expirationDate = getAllClaims(token).getExpiration();
        return expirationDate.before(new Date());
    }

    public boolean validateToken(String token, String email) {
        String tokenEmail = getEmailFromToken(token);
        return (tokenEmail.equals(email) && !isTokenExpired(token));
    }

}
