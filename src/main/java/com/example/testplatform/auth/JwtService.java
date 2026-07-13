package com.example.testplatform.auth;

import com.example.testplatform.entities.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {
  @Value("${jwt.secret}")
  private String secret;

  @Value("${jwt.expiration}")
  private Long expiration;

  public String generateToken(User user){
    SecretKey key = Keys.hmacShaKeyFor(
        secret.getBytes(StandardCharsets.UTF_8)
    );
    return Jwts.builder()
        .subject(user.getEmail())
        .claims(Map.of("role", user.getRole().name(), "userId", user.getId()))
        .issuedAt(new Date())
        .expiration(
            new Date(System.currentTimeMillis() + expiration)
        )
        .signWith(key)
        .compact();
  }
}
