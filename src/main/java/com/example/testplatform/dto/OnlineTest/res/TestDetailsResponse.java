package com.example.testplatform.dto.OnlineTest.res;

import java.time.LocalDateTime;
import java.util.UUID;

public class TestDetailsResponse {
  private UUID taId;
  private String taTestTitle;
  private int taAttemptNumber;
  private int ta_status;
  private int taTotalQuestions;
  private int taCorrectAnswers;
  private int taScore;  
  private boolean taPassed;  
  private LocalDateTime taCreatedAt;
}