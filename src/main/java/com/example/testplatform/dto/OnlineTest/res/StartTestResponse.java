package com.example.testplatform.dto.OnlineTest.res;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
public class StartTestResponse {
  private UUID ot_id;
  private String ot_title;
  private int ot_total_questions;
  private int ot_duration_minutes;
  private List<QuestionResponse> questions = new ArrayList<>();
}

//  {
//    "testId": "123",
//      "testTitle": "AWS Basics",
//      "questions": [
//    {
//      "questionId": "q1",
//        "questionTitle": "Which AWS service hosts virtual servers?",
//        "options": [
//      {
//        "optionId": "o1",
//          "optionText": "EC2"
//      },
//      {
//        "optionId": "o2",
//          "optionText": "S3"
//      }
//      ]
//    }
//  ]
//  }

