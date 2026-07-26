package com.example.testplatform.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.testplatform.dto.OnlineTest.req.StartTestReq;
import com.example.testplatform.dto.OnlineTest.req.SubmitTestReq;
import com.example.testplatform.dto.OnlineTest.res.StartTestResponse;
import com.example.testplatform.dto.OnlineTest.res.SubmitTestResponse;
import com.example.testplatform.service.UserService;
import com.fasterxml.jackson.core.JsonProcessingException;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/user")
public class UserController {

  private final UserService userService;

  @PostMapping("/start-test")
  public ResponseEntity<StartTestResponse> startTest(@RequestBody StartTestReq req) throws JsonProcessingException {
    StartTestResponse response = userService.startTest(req);
    return ResponseEntity.ok(response);
  }

  @PostMapping("/submit-test")
  public ResponseEntity<SubmitTestResponse> submitTest(@RequestBody SubmitTestReq req) throws JsonProcessingException {
    SubmitTestResponse response = userService.submitTest(req);
    return ResponseEntity.ok(response);
  }
}
