package com.example.testplatform.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.testplatform.Repository.UserRepository;
import com.example.testplatform.dto.UserPrincipal;
import com.example.testplatform.entities.User;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/me")
public class me {
    private final UserRepository UserModal;

    public User getUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserPrincipal user = (UserPrincipal) auth.getPrincipal();
        return UserModal.findByEmail(user.email()).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @GetMapping("/check")
    public ResponseEntity<?> check(){
        return ResponseEntity.ok(Map.of("message", "Spring boot server is running...!"));
    }

    @GetMapping
    public ResponseEntity<?> fetchUser() {
        var user = getUser();
        return ResponseEntity.ok(Map.of(
                "message", "User Details Fetched",
                "email", user.getEmail(),
                "userId", user.getId(),
                "role", user.getRole()
        ));
    }
}
