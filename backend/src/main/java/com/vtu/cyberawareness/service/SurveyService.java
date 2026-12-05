package com.vtu.cyberawareness.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vtu.cyberawareness.dto.SurveyQuestionDto;
import com.vtu.cyberawareness.dto.SurveySubmitRequest;
import com.vtu.cyberawareness.dto.SurveySubmitResponse;
import com.vtu.cyberawareness.model.SurveyQuestion;
import com.vtu.cyberawareness.model.SurveyResponse;
import com.vtu.cyberawareness.repository.SurveyQuestionRepository;
import com.vtu.cyberawareness.repository.SurveyResponseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class SurveyService {

    private final SurveyQuestionRepository questionRepository;
    private final SurveyResponseRepository responseRepository;
    private final ObjectMapper objectMapper;

    public SurveyService(
            SurveyQuestionRepository questionRepository,
            SurveyResponseRepository responseRepository,
            ObjectMapper objectMapper
    ) {
        this.questionRepository = questionRepository;
        this.responseRepository = responseRepository;
        this.objectMapper = objectMapper;
    }

    public List<SurveyQuestionDto> getActiveSurveyQuestions() {
        return questionRepository.findByActiveTrueOrderByDisplayOrderAsc().stream()
                .map(q -> new SurveyQuestionDto(
                        q.getQuestionId(),
                        q.getQuestionText(),
                        q.getQuestionType(),
                        parseOptions(q.getOptionsJson()),
                        q.getDisplayOrder()
                ))
                .toList();
    }

    @Transactional
    public SurveySubmitResponse submitSurvey(SurveySubmitRequest request) {
        String phase = normalizePhase(request.surveyPhase());
        String batchId = UUID.randomUUID().toString();
        Map<Long, SurveyQuestion> questionMap = new java.util.HashMap<>();
        for (SurveyQuestion q : questionRepository.findByActiveTrueOrderByDisplayOrderAsc()) {
            questionMap.put(q.getQuestionId(), q);
        }

        List<SurveyResponse> toSave = new ArrayList<>();
        for (Map.Entry<Long, String> entry : request.answers().entrySet()) {
            SurveyQuestion question = questionMap.get(entry.getKey());
            String answer = entry.getValue() == null ? "" : entry.getValue().trim();
            if (question != null && !answer.isEmpty()) {
                SurveyResponse sr = new SurveyResponse();
                sr.setQuestion(question);
                sr.setAnswerCode(answer.length() > 100 ? answer.substring(0, 100) : answer);
                sr.setSurveyPhase(phase);
                sr.setSubmissionBatchId(batchId);
                toSave.add(sr);
            }
        }

        if (toSave.isEmpty()) {
            throw new IllegalArgumentException("No valid survey answers were provided.");
        }

        responseRepository.saveAll(toSave);
        return new SurveySubmitResponse(
                "Anonymous survey response recorded. Thank you for participating.",
                phase,
                toSave.size()
        );
    }

    private String normalizePhase(String rawPhase) {
        if (rawPhase != null && "POST_SESSION".equalsIgnoreCase(rawPhase.trim())) {
            return "POST_SESSION";
        }
        return "BASELINE";
    }

    private List<String> parseOptions(String json) {
        try {
            return objectMapper.readValue(json, new TypeReference<>() {});
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }
}
