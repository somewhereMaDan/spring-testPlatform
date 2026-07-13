package com.example.testplatform.Repository;

import com.example.testplatform.entities.TestAttemptDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TestAttemptDetailRepository extends JpaRepository<TestAttemptDetails, UUID> {
}
