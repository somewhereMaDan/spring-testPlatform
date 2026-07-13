package com.example.testplatform.dto.OnlineTest.res;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@Data
public class QuestionResponse {
  private UUID qb_id;
  private String qb_title;
  private List<OptionResponse> options = new ArrayList<>();
}