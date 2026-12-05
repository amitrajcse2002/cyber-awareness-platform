package com.vtu.cyberawareness.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "survey_responses")
public class SurveyResponse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "response_id")
    private Long responseId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "question_id", nullable = false)
    private SurveyQuestion question;

    @Column(name = "answer_code", nullable = false, length = 100)
    private String answerCode;

    @Column(name = "survey_phase", nullable = false, length = 30)
    private String surveyPhase = "BASELINE";

    @Column(name = "submission_batch_id", length = 64)
    private String submissionBatchId;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getResponseId() { return responseId; }
    public void setResponseId(Long responseId) { this.responseId = responseId; }
    public SurveyQuestion getQuestion() { return question; }
    public void setQuestion(SurveyQuestion question) { this.question = question; }
    public String getAnswerCode() { return answerCode; }
    public void setAnswerCode(String answerCode) { this.answerCode = answerCode; }
    public String getSurveyPhase() { return surveyPhase; }
    public void setSurveyPhase(String surveyPhase) { this.surveyPhase = surveyPhase; }
    public String getSubmissionBatchId() { return submissionBatchId; }
    public void setSubmissionBatchId(String submissionBatchId) { this.submissionBatchId = submissionBatchId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
