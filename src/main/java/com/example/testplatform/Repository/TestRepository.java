package com.example.testplatform.Repository;

import com.example.testplatform.entities.OnlineTest;
import com.example.testplatform.projection.StartTestProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

//public interface TestRepository extends JpaRepository<OnlineTest, UUID> {
//  @Query("""
//          select distinct t
//          from OnlineTest t
//          join fetch t.questions
//          where t.otId = :testId
//      """)
//  Optional<OnlineTest> findTestWithQuestions(
//      @Param("testId") UUID testId
//  );
//
//  @Query("""
//          select o
//          from QuestionOption o
//          where o.question.qbId in :questionIds
//      """)
//  List<QuestionOption> findByQuestionIds(
//      @Param("questionIds")
//      List<UUID> questionIds
//  );

public interface TestRepository extends JpaRepository<OnlineTest, UUID> {
  @Query(value = """ 
          SELECT 
            ot.ot_id AS otId, 
            ot.ot_title AS otTitle,
            ot.ot_total_questions AS otTotalQues,
            ot.ot_duration_minutes AS otDuration,
            qb.qb_id AS qbId, qb.qb_title AS qbTitle, 
            qo.qo_id AS qoId, qo.qo_text AS qoText 
                FROM online_test ot 
            JOIN question_bank qb 
            ON qb.qb_test_id = ot.ot_id 
            JOIN question_options qo 
            ON qo.qo_question_id = qb.qb_id 
            WHERE ot.ot_id = :testId 
            ORDER BY qb.qb_created_at, qo.qo_created_at """,
      nativeQuery = true)
  List<StartTestProjection> findTestData(@Param("testId") UUID testId);


}

//  T1 | AWS Basics | Q1 | EC2 is?      | O1 | Compute Service
//  T1 | AWS Basics | Q1 | EC2 is?      | O2 | Database
//  T1 | AWS Basics | Q2 | Route53 is?  | O3 | DNS Service
//  T1 | AWS Basics | Q2 | Route53 is?  | O4 | Queue Service

//  select *
//  from online_test t
//  join question_bank q
//  on q.qb_test_id = t.ot_id
//  join question_options o
//  on o.qo_question_id = q.qb_id
//  where t.ot_id = ?