package com.example.testplatform.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Data
@Entity
@Table(name = "test_attempt_details")
public class TestAttemptDetails {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID tadId;             // → tad_id ✓

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tad_attempt_id")
  private TestAttempt attempt;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tad_question_id")
  private Question question;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "tad_selected_option_id")
  private QuestionOption selectedOption;  // nullable — student can skip
}