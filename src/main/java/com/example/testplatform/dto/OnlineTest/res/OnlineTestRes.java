package com.example.testplatform.dto.OnlineTest.res;

import java.util.UUID;

public record OnlineTestRes(
    String message,
    UUID otId,
    String otTitle,
    String otDescription,
    int otTotalQuestions,
    int otDurationMinutes
) {}
