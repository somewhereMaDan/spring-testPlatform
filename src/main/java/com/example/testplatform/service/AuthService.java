package com.example.testplatform.service;

import com.example.testplatform.Repository.UserRepository;
import com.example.testplatform.dto.RegisterRequest;
import com.example.testplatform.entities.User;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;

@AllArgsConstructor
public class AuthService {
  private final UserRepository userRepo;
  private final PasswordEncoder passEncoder;

  public void register(RegisterRequest request){
    if(userRepo.existsByEmail(request.email())){
      throw new RuntimeException("User already exists");
    }

    User user = new User();

    user.setName(request.name());
    user.setEmail(request.email());
    user.setPassword(passEncoder.encode(request.password()));
    user.setRole(User.Role.USER);

    userRepo.save(user);
  }
}
