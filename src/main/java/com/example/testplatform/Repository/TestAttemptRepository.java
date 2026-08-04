package com.example.testplatform.Repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.testplatform.dto.OnlineTest.db_fetch.TestAttemptSummary;
import com.example.testplatform.entities.TestAttempt;

public interface TestAttemptRepository extends JpaRepository<TestAttempt, UUID> {
    @Query("SELECT new com.example.testplatform.dto.OnlineTest.db_fetch.TestAttemptSummary(" +
           "ta.taId, u.name, ot.otTitle, ta.taScore, ta.taPassed) " +
           "FROM TestAttempt ta " +
           "JOIN ta.user u " +
           "JOIN ta.onlineTest ot")
    List<TestAttemptSummary> findAllSummaries();
}
