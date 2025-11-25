package com.fresco.ecommerce.service;

import com.fresco.ecommerce.models.UserInfo;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

// Import required annotations and add business logics

public class JwtService {

    public static final String SECRET = "5367566B59703373367639792F423F4528482B4D6251655468576D5A71347";
    public static final long JWT_TOKEN_VALIDITY = 900000;
    public String extractUsername(String token) {
        return null;
    }

    public Date extractExpiration(String token) {
        return null;
    }
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        return null;
    }

    private Claims extractAllClaims(String token) {
        return null;
    }

    private Boolean isTokenExpired(String token) {
         return null;
    }

    public Boolean validateToken(String token, UserDetails userDetails) {
        return null;
    }
    
    public String generateToken(String userName){
        return null;
    }

    private String createToken(Map<String, Object> claims, String userName) {
        return null;
    }

    private Key getSignKey() {
        return null;
    }
}
