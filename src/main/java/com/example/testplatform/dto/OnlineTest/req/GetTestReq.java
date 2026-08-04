package com.example.testplatform.dto.OnlineTest.req;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.UUID;

@Data
@AllArgsConstructor
public class GetTestReq {
    private UUID otId;

    public GetTestReq() {

    }
}
