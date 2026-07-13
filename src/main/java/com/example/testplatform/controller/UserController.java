package com.example.testplatform.controller;

import com.example.testplatform.dto.OnlineTest.req.StartTestReq;
import com.example.testplatform.dto.OnlineTest.req.SubmitTestReq;
import com.example.testplatform.dto.OnlineTest.res.StartTestResponse;
import com.example.testplatform.service.UserService;
import com.fasterxml.jackson.core.JsonProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/user")
public class UserController {

  private final UserService userService;

  @PostMapping("/start-test")
  public ResponseEntity<?> startTest(@RequestBody StartTestReq req) throws JsonProcessingException {
    StartTestResponse startTestResponse = userService.startTest(req);
    return ResponseEntity.ok(Map.of("message", "test details fetched", "start_test", startTestResponse));
  }

  @PostMapping("/submit-test")
  public ResponseEntity<?> submitTest(@RequestBody SubmitTestReq req) throws JsonProcessingException {
    userService.submitTest(req);
    return ResponseEntity.ok(Map.of("message", "test submitted"));
  }
}
