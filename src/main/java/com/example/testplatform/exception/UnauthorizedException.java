package com.example.testplatform.exception;

public class UnauthorizedException
    extends RuntimeException {

  public UnauthorizedException(String message) {
    super(message);
  }
}