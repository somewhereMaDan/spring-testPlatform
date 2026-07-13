package com.example.testplatform.projection;

import java.util.UUID;

public interface StartTestProjection {
  UUID getOtId();

  String getOtTitle();

  int getOtTotalQues();

  int getOtDuration();

  UUID getQbId();

  String getQbTitle();

  UUID getQoId();

  String getQoText();
}
