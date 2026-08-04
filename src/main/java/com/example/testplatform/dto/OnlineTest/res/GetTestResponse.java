package com.example.testplatform.dto.OnlineTest.res;

import com.example.testplatform.entities.User;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;


@Data
@AllArgsConstructor
public class GetTestResponse {
    private UUID otId;
    private String otTitle;
    private String otDescription;
    private int otTotalQuestions;
    private int otDurationMinutes;
    private UUID createdBy;
    private LocalDateTime otCreatedAt;
}
