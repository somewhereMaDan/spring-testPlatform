package com.example.testplatform.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.testplatform.dto.OnlineTest.req.GetTestReq;
import com.example.testplatform.dto.OnlineTest.req.StartTestReq;
import com.example.testplatform.dto.OnlineTest.req.SubmitTestReq;
import com.example.testplatform.dto.OnlineTest.res.GetTestResponse;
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

  @GetMapping("/get-test")
  public ResponseEntity<GetTestResponse> GetTest(@RequestParam("ot_id") UUID otId) throws JsonProcessingException {
    GetTestReq req = new GetTestReq();
    req.setOtId(otId);
    GetTestResponse response = userService.getTest(req);
    return ResponseEntity.ok(response);
  }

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
