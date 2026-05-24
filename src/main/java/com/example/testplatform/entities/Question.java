package com.example.testplatform.entities;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "question_bank")
public class Question {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long qbId;              // → qb_id ✓

  private String qbTitle;         // → qb_title ✓

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "qb_test_id")
  private OnlineTest onlineTest;

  @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<QuestionOption> options;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime qbCreatedAt;  // → qb_created_at ✓
}
