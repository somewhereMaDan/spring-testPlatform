package com.example.testplatform.entities;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@RequiredArgsConstructor
@Entity
@Table(name = "question_bank")
public class Question {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID qbId;              // → qb_id ✓

  private String qbTitle;         // → qb_title ✓

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "qb_test_id")
  private OnlineTest onlineTest;
//  question_bank.qb_test_id
//  ↓
//  online_test.ot_id

  @OneToMany(mappedBy = "question", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<QuestionOption> options;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime qbCreatedAt;  // → qb_created_at ✓
}
