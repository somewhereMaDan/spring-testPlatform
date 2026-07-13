package com.example.testplatform.controller;

import com.example.testplatform.dto.OnlineTest.req.CreateQuesReq;
import com.example.testplatform.dto.OnlineTest.req.OnlineTestReq;
import com.example.testplatform.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RequiredArgsConstructor
@RestController
@RequestMapping("/admin")
public class AdminController {
  private final AdminService adminService;

  @PostMapping("create-test")
  public ResponseEntity<?> createTest(@RequestBody OnlineTestReq req) {
    return ResponseEntity.ok(Map.of("message", "test created", "test", adminService.createTest(req)));
  }

  @PostMapping("create-ques")
  public ResponseEntity<?> createQues(@RequestBody CreateQuesReq req){
    adminService.createQuestion(req);
    return ResponseEntity.ok(Map.of("message", "questions inserted"));
  }
}
