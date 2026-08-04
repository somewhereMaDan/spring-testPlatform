package com.example.testplatform.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.testplatform.dto.OnlineTest.db_fetch.TestAttemptSummary;
import com.example.testplatform.dto.OnlineTest.req.CreateQuesReq;
import com.example.testplatform.dto.OnlineTest.req.OnlineTestReq;
import com.example.testplatform.dto.OnlineTest.res.CreateQuesResponse;
import com.example.testplatform.dto.OnlineTest.res.OnlineTestRes;
import com.example.testplatform.service.AdminService;
import com.fasterxml.jackson.core.JsonProcessingException;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/admin")
public class AdminController {
  private final AdminService adminService;

  @PostMapping("create-test")
  public ResponseEntity<OnlineTestRes> createTest(@RequestBody OnlineTestReq req) {
    // return ResponseEntity.ok(Map.of("message", "test created", "test",
    // adminService.createTest(req)));
    return ResponseEntity.ok(adminService.createTest(req));
  }

  @PostMapping("create-ques")
  public ResponseEntity<CreateQuesResponse> createQues(@RequestBody CreateQuesReq req) {
    CreateQuesResponse response = adminService.createQuestion(req);
    return ResponseEntity.ok(response);
  }

  // @GetMapping("/test-attempt-details")
  // public ResponseEntity<?> testAttempt() throws JsonProcessingException {
  // adminService.getAllTestDetails();
  // return ResponseEntity.ok("ok");
  // }
  @GetMapping("/test-attempts")
  public ResponseEntity<List<TestAttemptSummary>> testAttempt()
      throws JsonProcessingException {

    List<TestAttemptSummary> response = adminService.getAllTestDetails();
    return ResponseEntity.ok(response);
  }
}
