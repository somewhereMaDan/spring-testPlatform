package com.example.testplatform.dto.OnlineTest.res;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@AllArgsConstructor
@Data
public class OptionResponse {
  private UUID qo_id;
  private String qo_text;
}