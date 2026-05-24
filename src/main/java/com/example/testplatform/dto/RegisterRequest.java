package com.example.testplatform.dto;

import com.example.testplatform.entities.User;

public record RegisterRequest(
    String name,
    String email,
    String password
){}
