package com.zomato.JwtUtil;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private long jwtExpirationMillis;
 
    private Key getSigningKey() {
        return Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }
 
    public String generateToken(String username, String role) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpirationMillis);

        String encodedUsername = Base64.getEncoder().encodeToString(username.getBytes(StandardCharsets.UTF_8));
        String encodedRole = Base64.getEncoder().encodeToString(role.getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .setSubject(encodedUsername)      // Base64 encoded username as subject
                .claim("role", encodedRole)       // Base64 encoded role as claim
                .setIssuedAt(now)
                .setExpiration(expiryDate)
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token) throws JwtException {
        String encodedUsername = extractClaim(token, Claims::getSubject);
        if (encodedUsername != null) {
            return new String(Base64.getDecoder().decode(encodedUsername), StandardCharsets.UTF_8);
        }
        return null;
    }

    public String getRole(String token) {
        String encodedRole = extractClaim(token, claims -> claims.get("role", String.class));
        if (encodedRole != null) {
            return new String(Base64.getDecoder().decode(encodedRole), StandardCharsets.UTF_8);
        }
        return null;
    }  
 
    public Date extractExpiration(String token) throws JwtException {
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) throws JwtException {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) throws JwtException {
        return Jwts.parserBuilder()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public boolean isTokenExpired(String token) throws JwtException {
        Date expirationDate = extractExpiration(token);
        return expirationDate.before(new Date());
    }

    public boolean isTokenValid(String token, String usernameParameter) throws JwtException {
        final String extractedUsername = extractUsername(token);

        if (isTokenExpired(token)) {
            throw new ExpiredJwtException(null, null, "Token has expired.");
        }

        return extractedUsername.equals(usernameParameter);
    }
}
