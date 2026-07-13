package com.example.testplatform.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Entity
@Table(name = "test_attempt")
public class TestAttempt {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID taId;              // → ta_id ✓

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "ta_user_id")
  private User user;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "ta_test_id")
  private OnlineTest onlineTest;

  private int taAttemptNumber;    // → ta_attempt_number ✓

  @Enumerated(EnumType.STRING)
  private AttemptStatus taStatus; // → ta_status ✓

  private int taTotalQuestions;   // → ta_total_questions ✓
  private int taCorrectAnswers;   // → ta_correct_answers ✓
  private int taScore;            // → ta_score ✓
  private boolean taPassed;       // → ta_passed ✓

  @OneToMany(mappedBy = "attempt", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<TestAttemptDetails> details;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime taCreatedAt;  // → ta_created_at ✓

  public enum AttemptStatus {
    NOT_STARTED, IN_PROGRESS, SUBMITTED, AUTO_SUBMITTED, EXPIRED
  }
}

