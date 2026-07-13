package com.example.testplatform.dto.OnlineTest.req;

public record OnlineTestReq(
    String otTitle,
    String otDescription,
    int otTotalQuestions,
    int otDurationMinutes
)  {}
