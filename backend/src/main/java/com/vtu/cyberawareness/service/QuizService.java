package com.vtu.cyberawareness.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vtu.cyberawareness.dto.QuizQuestionDto;
import com.vtu.cyberawareness.dto.QuizSubmitRequest;
import com.vtu.cyberawareness.dto.QuizSubmitResponse;
import com.vtu.cyberawareness.model.QuizQuestion;
import com.vtu.cyberawareness.model.QuizResult;
import com.vtu.cyberawareness.repository.QuizQuestionRepository;
import com.vtu.cyberawareness.repository.QuizResultRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
public class QuizService {

    private final QuizQuestionRepository questionRepository;
    private final QuizResultRepository resultRepository;
    private final ObjectMapper objectMapper;

    public QuizService(
            QuizQuestionRepository questionRepository,
            QuizResultRepository resultRepository,
            ObjectMapper objectMapper
    ) {
        this.questionRepository = questionRepository;
        this.resultRepository = resultRepository;
        this.objectMapper = objectMapper;
    }

    public List<QuizQuestionDto> getActiveQuestions() {
        return questionRepository.findByActiveTrueOrderByDisplayOrderAsc().stream()
                .map(q -> new QuizQuestionDto(
                        q.getQuestionId(),
                        q.getCategory(),
                        q.getQuestionText(),
                        parseOptions(q.getOptionsJson())
                ))
                .toList();
    }

    @Transactional
    public QuizSubmitResponse submitQuiz(QuizSubmitRequest request) {
        List<QuizQuestion> questions = questionRepository.findByActiveTrueOrderByDisplayOrderAsc();
        Map<Long, String> submitted = request.answers() != null ? request.answers() : Collections.emptyMap();

        int score = 0;
        List<QuizSubmitResponse.QuestionFeedback> feedback = new ArrayList<>();

        for (QuizQuestion q : questions) {
            String selected = submitted.getOrDefault(q.getQuestionId(), "").trim().toUpperCase();
            boolean isCorrect = q.getCorrectOption().equalsIgnoreCase(selected);
            if (isCorrect) {
                score++;
            }
            feedback.add(new QuizSubmitResponse.QuestionFeedback(
                    q.getQuestionId(),
                    q.getQuestionText(),
                    selected.isEmpty() ? "NOT_ANSWERED" : selected,
                    q.getCorrectOption(),
                    isCorrect,
                    q.getExplanation()
            ));
        }

        int total = questions.size();
        String phase = normalizePhase(request.quizPhase());

        QuizResult result = new QuizResult();
        result.setScore(score);
        result.setTotalQuestions(total);
        result.setQuizPhase(phase);
        resultRepository.save(result);

        double pct = total == 0 ? 0.0 : Math.round((score * 1000.0) / total) / 10.0;
        return new QuizSubmitResponse(score, total, pct, phase, feedback);
    }

    private String normalizePhase(String rawPhase) {
        if (rawPhase != null && "POST_SESSION".equalsIgnoreCase(rawPhase.trim())) {
            return "POST_SESSION";
        }
        return "BASELINE";
    }

    private Map<String, String> parseOptions(String json) {
        try {
            return objectMapper.readValue(json, new TypeReference<>() {});
        } catch (Exception e) {
            return Collections.emptyMap();
        }
    }
}
