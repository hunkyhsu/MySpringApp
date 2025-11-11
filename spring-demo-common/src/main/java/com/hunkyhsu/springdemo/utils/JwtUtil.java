package com.hunkyhsu.springdemo.utils;

import com.hunkyhsu.springdemo.constant.JwtClaimsConstant;
import com.hunkyhsu.springdemo.properties.JwtProperties;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {
    private static JwtProperties jwtProperties;

    /**
     * Generate token string using claims.
     *
     * @param username the username
     * @param claims the claims
     * @return the string
     */
    public static String generateToken(String username, Map<String, Object> claims) {
        long expiration = System.currentTimeMillis() + jwtProperties.getAdminTtl();
        // generate a fixed key based on the secret key
        Key key = Keys.hmacShaKeyFor(jwtProperties.getAdminSecretKey().getBytes(StandardCharsets.UTF_8));

        return Jwts.builder()
                .setSubject(username)
                .setClaims(claims)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(expiration))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Extract username string.
     *
     * @param token the token
     * @return the string
     */
    public String extractUsername(String token){
        return extractFromClaims(token, Claims::getSubject);
    }

    /**
     * Extract expiration date.
     *
     * @param token the token
     * @return the date
     */
    public Date extractExpiration(String token){
        return extractFromClaims(token, Claims::getExpiration);
    }

    /**
     * Extract one specif claim from claims.
     *
     * @param <T>            the type parameter
     * @param token          the token
     * @param claimsResolver the claims resolver
     * @return the t
     */
    public <T> T extractFromClaims(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = parseToken(token);
        return claimsResolver.apply(claims);
    }

    /**
     * Parse token claims and extract all Claims.
     *
     * @param token the token
     * @return the claims
     */
    public static Claims parseToken(String token){
        return Jwts.parserBuilder()
                .setSigningKey(jwtProperties.getAdminSecretKey().getBytes(StandardCharsets.UTF_8))
                .build()
                .parseClaimsJws(token)
                .getBody();
    }


    /**
     * Validate token.
     *
     * @param token the token
     * @return the boolean
     */
    public boolean validateToken(String token, String username) {
        final String usernameToken = extractUsername(token);
        return (usernameToken.equals(username));
    }
}
