package com.example.testplatform.auth;

import com.example.testplatform.dto.UserPrincipal;
import com.example.testplatform.exception.UnauthorizedException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

@Component
public class JwtFilter extends OncePerRequestFilter {
  @Value("${jwt.secret}")
  private String secret;

  @Override
  protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain filterChain) throws ServletException, IOException {
    String header = req.getHeader("Authorization");

    if (header == null || !header.startsWith(("Bearer "))) {
      filterChain.doFilter(req, res);
      return;
    }

    String token = header.substring(7);

    try {
      SecretKey key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
      Claims claims = Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();

      String email = claims.getSubject();

      UUID userId = UUID.fromString(claims.get("userId").toString());
      String role = claims.get("role").toString();

      var principal = new UserPrincipal(userId, email, role);

      var auth = new UsernamePasswordAuthenticationToken(principal, null, List.of(new SimpleGrantedAuthority("ROLE_" + role)));
//      Current user:
//      userId = ""
//      email = abc@test.com
//      authorities = [ROLE_ADMIN]

      SecurityContextHolder.getContext().setAuthentication(auth);
      // this stores data like req.user  (line 51 and 53) so we'll be able to fetch data for the user throughout the login session
      System.out.println("JWT FILTER EXECUTED");

      System.out.println(
          SecurityContextHolder
              .getContext()
              .getAuthentication()
      );
    } catch (Exception e) {
      e.printStackTrace();
    }
    filterChain.doFilter(req, res);
  }
}
