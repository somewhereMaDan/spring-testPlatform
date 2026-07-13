package com.example.testplatform.Repository;

import com.example.testplatform.entities.TestAttempt;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TestAttemptRepository extends JpaRepository<TestAttempt, UUID> {

}
