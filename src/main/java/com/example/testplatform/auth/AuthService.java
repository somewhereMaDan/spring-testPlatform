package com.example.testplatform.auth;

import com.example.testplatform.Repository.UserRepository;
import com.example.testplatform.dto.AuthResponse;
import com.example.testplatform.dto.LoginRequest;
import com.example.testplatform.dto.RegisterRequest;
import com.example.testplatform.entities.User;
import com.example.testplatform.exception.ConflictException;
import com.example.testplatform.exception.UnauthorizedException;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {
  private final UserRepository UserModal;
  private final PasswordEncoder passEncoder;
  private final JwtService jwt;

  public void register(RegisterRequest req) {
    if (UserModal.existsByEmail(req.email())) {
      throw new ConflictException("User already exists");
    }

    User user = new User();

    user.setName(req.name());
    user.setEmail(req.email());
    user.setPassword(passEncoder.encode(req.password()));
    user.setRole(User.Role.USER);

    UserModal.save(user);
  }

  public AuthResponse login(LoginRequest req) {
    User user = UserModal.findByEmail(req.email())
        .orElseThrow(() -> new UnauthorizedException("Invalid Credentials"));

    boolean valid = passEncoder.matches(req.password(), user.getPassword());

    if(!valid){
      throw new UnauthorizedException("Invalid Credentials");
    }

    String token = jwt.generateToken(user);
    return new AuthResponse(token);
  }
}
