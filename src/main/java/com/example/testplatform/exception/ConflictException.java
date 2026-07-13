package com.example.testplatform.exception;

public class ConflictException
    extends RuntimeException {

  public ConflictException(String message) {
    super(message);
  }
}