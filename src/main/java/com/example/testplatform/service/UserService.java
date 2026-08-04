package com.example.testplatform.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.testplatform.Repository.QuestionOptionRepository;
import com.example.testplatform.Repository.QuestionRepository;
import com.example.testplatform.Repository.TestAttemptDetailRepository;
import com.example.testplatform.Repository.TestAttemptRepository;
import com.example.testplatform.Repository.TestRepository;
import com.example.testplatform.dto.OnlineTest.req.GetTestReq;
import com.example.testplatform.dto.OnlineTest.req.StartTestReq;
import com.example.testplatform.dto.OnlineTest.req.SubmitTestReq;
import com.example.testplatform.dto.OnlineTest.res.GetTestResponse;
import com.example.testplatform.dto.OnlineTest.res.OptionResponse;
import com.example.testplatform.dto.OnlineTest.res.QuestionResponse;
import com.example.testplatform.dto.OnlineTest.res.StartTestResponse;
import com.example.testplatform.dto.OnlineTest.res.SubmitTestResponse;
import com.example.testplatform.dto.UserPrincipal;
import com.example.testplatform.entities.OnlineTest;
import com.example.testplatform.entities.Question;
import com.example.testplatform.entities.QuestionOption;
import com.example.testplatform.entities.TestAttempt;
import static com.example.testplatform.entities.TestAttempt.AttemptStatus.SUBMITTED;
import com.example.testplatform.entities.TestAttemptDetails;
import com.example.testplatform.entities.User;
import com.example.testplatform.exception.BadRequestException;
import com.example.testplatform.exception.NotFoundException;
import com.example.testplatform.projection.StartTestProjection;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private final TestRepository TestModal;
    private final QuestionRepository QuestionModal;
    private final TestAttemptRepository TestAttemptModal;
    private final QuestionOptionRepository QuestionOpModal;
    private final TestAttemptDetailRepository TestAttemptDetailsModal;

    public StartTestResponse startTest(StartTestReq req) throws JsonProcessingException {
        if (req.otId() == null) {
            throw new BadRequestException("otId is not present");
        }
        List<StartTestProjection> rows = TestModal.findTestData(req.otId());
        // it returns
        // Row 1:
        // Question 1
        // Option 1
        //
        // Row 2:
        // Question 1
        // Option 2
        //
        // Row 3:
        // Question 2
        // Option 3
        //
        // Row 4:
        // Question 2
        // Option 4

        Map<UUID, QuestionResponse> questionMap = new LinkedHashMap<>();

        for (StartTestProjection row : rows) {
            if (!questionMap.containsKey(row.getQbId())) {
                questionMap.put(row.getQbId(), new QuestionResponse(
                        row.getQbId(),
                        row.getQbTitle(),
                        new ArrayList<>()));
            }

            questionMap.get(row.getQbId()).getOptions().add(
                    new OptionResponse(
                            row.getQoId(),
                            row.getQoText()));
        }

        // q1
        // ├─ option1
        // └─ option2
        //
        // q2
        // ├─ option3
        // └─ option4

        System.out.println("questionMap: " + questionMap);

        StartTestProjection first = rows.getFirst();
        return new StartTestResponse(
                "test details fetched",
                first.getOtId(),
                first.getOtTitle(),
                first.getOtTotalQues(),
                first.getOtDuration(),
                new ArrayList<>(questionMap.values()));

        // ObjectMapper mapper = new ObjectMapper();
        //
        // for (StartTestProjection row : rows) {
        // Map<String, Object> json = Map.of(
        // "otId", row.getOtId(),
        // "otTitle", row.getOtTitle(),
        // "qbId", row.getQbId(),
        // "qbTitle", row.getQbTitle(),
        // "qoId", row.getQoId(),
        // "qoText", row.getQoText()
        // );
        //
        // System.out.println(
        // mapper.writerWithDefaultPrettyPrinter()
        // .writeValueAsString(json)
        // );
        // }

        // OnlineTest test = TestModal.findTestWithQuestions(req.otId()).orElseThrow(()
        // -> new BadRequestException("test details not fetched"));
        // System.out.println("test" + test);

    }

    @Transactional
    public SubmitTestResponse submitTest(SubmitTestReq req) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.enable(SerializationFeature.INDENT_OUTPUT); // Pretty print
        System.out.println(mapper.writeValueAsString(req));

        OnlineTest test = TestModal.findById(UUID.fromString(req.getOt_id()))
                .orElseThrow(() -> new NotFoundException("Test not found"));

        TestAttempt new_ta = new TestAttempt();

        User user = new User();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        UserPrincipal userPrincipal = (UserPrincipal) auth.getPrincipal();
        user.setId(userPrincipal.userId());

        new_ta.setUser(user);
        new_ta.setOnlineTest(test);
        new_ta.setTaAttemptNumber(1);
        new_ta.setTaStatus(SUBMITTED);
        new_ta.setTaTotalQuestions(test.getOtTotalQuestions());
        new_ta.setTaScore(0);
        new_ta.setTaPassed(false);
        new_ta.setDetails(new ArrayList<>());

        TestAttempt ta = TestAttemptModal.save(new_ta);

        int score = 0;
        int total_score = test.getOtTotalQuestions();

        List<UUID> qb_ids = new ArrayList<>();
        List<UUID> qo_ids = new ArrayList<>();

        for (Map.Entry<String, String> entry : req.getAnswers().entrySet()) {
            qb_ids.add(UUID.fromString(entry.getKey()));
            qo_ids.add(UUID.fromString(entry.getValue()));
        }

        Map<UUID, Question> questionMap = QuestionModal.findAllById(qb_ids)
                .stream().collect(Collectors.toMap(Question::getQbId, q -> q));

        Map<UUID, QuestionOption> optionMap = QuestionOpModal.findAllById(qo_ids)
                .stream().collect(Collectors.toMap(QuestionOption::getQoId, o -> o));

        List<TestAttemptDetails> tad = new ArrayList<>();

        for (Map.Entry<String, String> entry : req.getAnswers().entrySet()) {
            TestAttemptDetails new_tad = new TestAttemptDetails();
            Question qb = questionMap.get(UUID.fromString(entry.getKey())); // key is the question_id

            if (qb == null)
                throw new NotFoundException("Question not found");
            QuestionOption qo = entry.getValue() != null ? optionMap.get(UUID.fromString(entry.getValue())) : null;

            new_tad.setAttempt(ta);
            new_tad.setQuestion(qb);
            new_tad.setSelectedOption(qo);

            tad.add(new_tad);

            if (qo != null && qo.isQoIsCorrect()) {
                score += 1;
            }
        }

        TestAttemptDetailsModal.saveAll(tad);

        ta.setTaCorrectAnswers(score);
        ta.setTaScore(score);
        if (total_score > 0 && ((double) score / total_score) * 100 >= 70) {
            new_ta.setTaPassed(true);
        }
        TestAttemptModal.save(ta);
        return new SubmitTestResponse("test details fetched");
    }

    public GetTestResponse getTest(GetTestReq req) throws JsonProcessingException {
        if (req.getOtId() == null) {
            throw new BadRequestException("ot_id is not present");
        }
        OnlineTest ot = TestModal.findById(req.getOtId()).orElseThrow(() -> new NotFoundException("Online Test not found"));
        return new GetTestResponse(
                ot.getOtId(),
                ot.getOtTitle(),
                ot.getOtDescription(),
                ot.getOtTotalQuestions(),
                ot.getOtDurationMinutes(),
                ot.getCreatedBy().getId(),
                ot.getOtCreatedAt()
        );
    }
}