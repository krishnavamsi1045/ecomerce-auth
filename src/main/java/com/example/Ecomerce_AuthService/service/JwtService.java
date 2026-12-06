package com.example.Ecomerce_AuthService.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.time.Instant;
import java.util.HashMap;

@Service
public class JwtService {

    private static  final Logger log = LoggerFactory.getLogger(JwtService.class);


    @Value("${secretKey}")
    private  String secretKey;

    public String generateToken(String email, String role){
        log.info("started generating token");
        HashMap<String,Object> claims = new HashMap<>();
        claims.put("role",role);
        Instant curr = Instant.now();
        return Jwts.builder()
                .subject(email)
                .expiration(Date.from(curr.plusSeconds(900)))
                .issuedAt(Date.from(curr))
                .claims(claims)
                .signWith(getKey())
                .compact();
    }

    private SecretKey getKey(){
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    public Claims validateAndExtractClaims(String token){
        log.info("started validating token");
        return Jwts.parser()
                .verifyWith(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public boolean isExpired(String token){
        var claims =  validateAndExtractClaims(token);
        return claims.getExpiration().before(Date.from(Instant.now()));
    }


}
