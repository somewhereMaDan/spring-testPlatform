package com.example.testplatform.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@Entity
@Table(name = "online_test")
public class OnlineTest {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID otId;              // → ot_id ✓

  private String otTitle;         // → ot_title ✓
  private String otDescription;   // → ot_description ✓
  private int otTotalQuestions;   // → ot_total_questions ✓
  private int otDurationMinutes;  // → ot_duration_minutes ✓

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "ot_created_by")
  private User createdBy;
  // target entity primary key so user_id

  @OneToMany(mappedBy = "onlineTest", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Question> questions;

  @CreationTimestamp
  @Column(updatable = false)
  private LocalDateTime otCreatedAt;  // → ot_created_at ✓
}
