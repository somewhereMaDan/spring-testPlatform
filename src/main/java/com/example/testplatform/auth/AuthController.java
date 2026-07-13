package com.example.testplatform.auth;

import com.example.testplatform.dto.AuthResponse;
import com.example.testplatform.dto.LoginRequest;
import com.example.testplatform.dto.RegisterRequest;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {
  private final AuthService authService;

  @PostMapping("/register")
  public ResponseEntity<String> register(@RequestBody RegisterRequest req) {
    authService.register(req);
    return ResponseEntity.ok("registered");
  }

  @PostMapping("/login")
  public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest req) {
    return ResponseEntity.ok(authService.login(req));
    // AuthResponse automatically serializes it to { "token": "eyJhbGciOi..." }
  }
}
