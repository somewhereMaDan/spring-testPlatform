package com.example.testplatform.entities;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.ToString;

@Data
@Entity
@Table(name = "test_attempt")
public class TestAttempt {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID taId;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "ta_user_id")
  private User user;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "ta_test_id")
  private OnlineTest onlineTest;

  private int taAttemptNumber;

  @Enumerated(EnumType.STRING)
  private AttemptStatus taStatus;

  private int taTotalQuestions;
  private int taCorrectAnswers;
  private int taScore;
  private boolean taPassed;

  @ToString.Exclude   // not fetched by this query — would lazy-load and blow up if printed
  @OneToMany(mappedBy = "attempt", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<TestAttemptDetails> details;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime taCreatedAt;

  public enum AttemptStatus {
    NOT_STARTED, IN_PROGRESS, SUBMITTED, AUTO_SUBMITTED, EXPIRED
  }
}