package com.example.testplatform.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.testplatform.Repository.QuestionOptionRepository;
import com.example.testplatform.Repository.QuestionRepository;
import com.example.testplatform.Repository.TestAttemptRepository;
import com.example.testplatform.Repository.TestRepository;
import com.example.testplatform.dto.OnlineTest.db_fetch.TestAttemptSummary;
import com.example.testplatform.dto.OnlineTest.req.CreateQuesReq;
import com.example.testplatform.dto.OnlineTest.req.OnlineTestReq;
import com.example.testplatform.dto.OnlineTest.res.CreateQuesResponse;
import com.example.testplatform.dto.OnlineTest.res.OnlineTestRes;
import com.example.testplatform.entities.OnlineTest;
import com.example.testplatform.entities.Question;
import com.example.testplatform.entities.QuestionOption;
import com.example.testplatform.entities.User;
import com.example.testplatform.exception.BadRequestException;
import com.example.testplatform.exception.NotFoundException;
import com.fasterxml.jackson.core.JsonProcessingException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminService {
  private final CurrUserService currUser;
  private final TestRepository TestModal;
  private final QuestionRepository QuestionModal;
  private final QuestionOptionRepository QuestionOptionModal;
  private final TestAttemptRepository TestAttemptModal;

  public OnlineTestRes createTest(OnlineTestReq req) {

    if (req.otTitle() == null ||
        req.otDescription() == null ||
        req.otTotalQuestions() == 0 ||
        req.otDurationMinutes() == 0) {
      throw new BadRequestException("All fields are required");
    }

    User user = currUser.getCurrUser();

    OnlineTest test = new OnlineTest();
    test.setOtTitle(req.otTitle());
    test.setOtDescription(req.otDescription());
    test.setOtTotalQuestions(req.otTotalQuestions());
    test.setOtDurationMinutes(req.otDurationMinutes());
    test.setCreatedBy(user);

    OnlineTest newTest = TestModal.save(test);

    return new OnlineTestRes(
        "test created",
        newTest.getOtId(),
        newTest.getOtTitle(),
        newTest.getOtDescription(),
        newTest.getOtTotalQuestions(),
        newTest.getOtDurationMinutes());
  }

  // {
  // "otId": "5c8e9c0d-7d57-4d73-a8cb-d9f57c1f42aa",
  // "questions": [
  // {
  // "qbTitle": "Capital of India?",
  // "options": [
  // {
  // "qoText": "Mumbai",
  // "qoIsCorrect": false
  // },
  // {
  // "qoText": "Delhi",
  // "qoIsCorrect": true
  // },
  // {
  // "qoText": "Pune",
  // "qoIsCorrect": false
  // },
  // {
  // "qoText": "Chennai",
  // "qoIsCorrect": false
  // }
  // ]
  // }
  // ]
  // }

  @Transactional
  public CreateQuesResponse createQuestion(CreateQuesReq req) {
    OnlineTest test = TestModal.findById(req.otId()).orElseThrow(() -> new NotFoundException("Test not found"));

    var Questions = req.questions();

    for (CreateQuesReq.QuesReq ques : Questions) {
      if (ques.options().size() <= 1)
        throw new BadRequestException("Options should be more than 1");

      Question newQues = new Question();
      newQues.setQbTitle(ques.qbTitle());
      newQues.setOnlineTest(test); // JPA reads test.getotId()

      newQues = QuestionModal.save(newQues);

      System.out.println(newQues.getQbId());

      var options = ques.options();

      boolean hasCorrectOption = false;

      for (CreateQuesReq.QuesOptionReq option : options) {
        QuestionOption newOption = new QuestionOption();
        newOption.setQoText(option.qoText());

        if (option.qoIsCorrect())
          hasCorrectOption = true;
        newOption.setQoIsCorrect(option.qoIsCorrect());
        newOption.setQuestion(newQues); // JPA reads newQues.getQbId(), qo_question_id = question.qb_id

        newOption = QuestionOptionModal.save(newOption);
      }

      if (!hasCorrectOption) {
        throw new BadRequestException("Question must have at least 1 option correct");
      }
    }
    return new CreateQuesResponse("questions inserted");
  }

  public List<TestAttemptSummary> getAllTestDetails() throws JsonProcessingException {
    return TestAttemptModal.findAllSummaries();
    // testAttempts.forEach(System.out::println);
  }
}
