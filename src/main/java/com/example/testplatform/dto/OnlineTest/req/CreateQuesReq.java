package com.example.testplatform.dto.OnlineTest.req;

import java.util.List;
import java.util.UUID;

public record CreateQuesReq(
    UUID otId,
    List<QuesReq> questions
) {

  public record QuesReq(
      String qbTitle,
      List<QuesOptionReq> options
  ) {}

  public record QuesOptionReq(
      String qoText,
      boolean qoIsCorrect
  ) {}
}