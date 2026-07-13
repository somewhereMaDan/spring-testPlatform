package com.example.testplatform.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@RequiredArgsConstructor
@Entity
@Table(name = "question_options")
public class QuestionOption {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID qoId;              // → qo_id ✓

  private String qoText;          // → qo_text ✓
  private boolean qoIsCorrect;    // → qo_is_correct ✓

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "qo_question_id")
  private Question question;
//  question_options.qo_question_id
//  ↓
//  question_bank.qb_id

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime qoCreatedAt;  // → qo_created_at ✓
}