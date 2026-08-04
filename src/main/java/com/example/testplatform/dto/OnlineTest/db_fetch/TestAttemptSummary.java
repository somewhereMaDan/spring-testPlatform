package com.example.testplatform.dto.OnlineTest.db_fetch;

import java.util.UUID;

public record TestAttemptSummary(
    UUID taId,
    String userName,
    String testTitle,
    int score,
    boolean passed
) {}