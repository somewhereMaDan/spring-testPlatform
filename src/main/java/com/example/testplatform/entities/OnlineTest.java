package com.example.testplatform.entities;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "online_test")
public class OnlineTest {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long otId;              // → ot_id ✓

  private String otTitle;         // → ot_title ✓
  private String otDescription;   // → ot_description ✓
  private int otTotalQuestions;   // → ot_total_questions ✓
  private int otDurationMinutes;  // → ot_duration_minutes ✓

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "ot_created_by")
  private User createdBy;

  @OneToMany(mappedBy = "onlineTest", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Question> questions;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime otCreatedAt;  // → ot_created_at ✓
}
