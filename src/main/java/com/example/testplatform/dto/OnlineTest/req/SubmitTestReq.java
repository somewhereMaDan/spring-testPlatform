package com.example.testplatform.dto.OnlineTest.req;
import lombok.Data;
import java.util.Map;

@Data
public class SubmitTestReq {
    private String ot_id;
    private int time_taken;
    private Map<String, String> answers;
}