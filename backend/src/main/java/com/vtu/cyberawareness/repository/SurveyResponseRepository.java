package com.vtu.cyberawareness.repository;

import com.vtu.cyberawareness.model.SurveyResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface SurveyResponseRepository extends JpaRepository<SurveyResponse, Long> {

    @Query("SELECT COUNT(DISTINCT r.submissionBatchId) FROM SurveyResponse r WHERE r.surveyPhase = :phase")
    long countDistinctBatchesByPhase(String phase);

    List<SurveyResponse> findBySurveyPhase(String surveyPhase);

    @Query("SELECT r.question.questionId, r.surveyPhase, r.answerCode, COUNT(r) " +
           "FROM SurveyResponse r GROUP BY r.question.questionId, r.surveyPhase, r.answerCode")
    List<Object[]> aggregateCountsByQuestionPhaseAndAnswer();
}
