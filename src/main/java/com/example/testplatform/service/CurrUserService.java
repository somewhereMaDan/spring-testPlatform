package com.example.testplatform.service;

import com.example.testplatform.Repository.UserRepository;
import com.example.testplatform.dto.UserPrincipal;
import com.example.testplatform.entities.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CurrUserService {
  private final UserRepository UserModal;
  public User getCurrUser() {
    Authentication auth = SecurityContextHolder.getContext().getAuthentication();
    UserPrincipal user = (UserPrincipal) auth.getPrincipal();
    return UserModal.findByEmail(user.email()).orElseThrow(() -> new RuntimeException("User not found"));
  }

  public UserPrincipal getPrincipal(){
    return (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
  }
}
