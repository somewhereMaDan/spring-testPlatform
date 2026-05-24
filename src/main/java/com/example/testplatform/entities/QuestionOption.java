package com.example.testplatform.entities;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "question_options")
public class QuestionOption {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long qoId;              // → qo_id ✓

  private String qoText;          // → qo_text ✓
  private boolean qoIsCorrect;    // → qo_is_correct ✓

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "qo_question_id")
  private Question question;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime qoCreatedAt;  // → qo_created_at ✓
}