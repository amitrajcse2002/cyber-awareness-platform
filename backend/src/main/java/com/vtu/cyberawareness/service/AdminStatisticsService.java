package com.vtu.cyberawareness.service;

import com.vtu.cyberawareness.dto.AdminStatisticsResponse;
import com.vtu.cyberawareness.model.QuizResult;
import com.vtu.cyberawareness.model.SurveyQuestion;
import com.vtu.cyberawareness.repository.QuizResultRepository;
import com.vtu.cyberawareness.repository.ScanHistoryRepository;
import com.vtu.cyberawareness.repository.SurveyQuestionRepository;
import com.vtu.cyberawareness.repository.SurveyResponseRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class AdminStatisticsService {

    private final SurveyQuestionRepository surveyQuestionRepository;
    private final SurveyResponseRepository surveyResponseRepository;
    private final QuizResultRepository quizResultRepository;
    private final ScanHistoryRepository scanHistoryRepository;

    public AdminStatisticsService(
            SurveyQuestionRepository surveyQuestionRepository,
            SurveyResponseRepository surveyResponseRepository,
            QuizResultRepository quizResultRepository,
            ScanHistoryRepository scanHistoryRepository
    ) {
        this.surveyQuestionRepository = surveyQuestionRepository;
        this.surveyResponseRepository = surveyResponseRepository;
        this.quizResultRepository = quizResultRepository;
        this.scanHistoryRepository = scanHistoryRepository;
    }

    public AdminStatisticsResponse getStatistics() {
        long baselineRespondents = surveyResponseRepository.countDistinctBatchesByPhase("BASELINE");
        long postRespondents = surveyResponseRepository.countDistinctBatchesByPhase("POST_SESSION");

        List<QuizResult> baselineQuizzes = quizResultRepository.findByQuizPhase("BASELINE");
        List<QuizResult> postQuizzes = quizResultRepository.findByQuizPhase("POST_SESSION");
        long totalQuizAttempts = baselineQuizzes.size() + postQuizzes.size();

        double baselineAvg = averagePercentage(baselineQuizzes);
        double postAvg = averagePercentage(postQuizzes);

        long totalUrlChecks = 0;
        long totalMessageChecks = 0;
        Map<String, Long> riskCounts = new LinkedHashMap<>();
        riskCounts.put("LOW", 0L);
        riskCounts.put("MEDIUM", 0L);
        riskCounts.put("HIGH", 0L);

        for (Object[] row : scanHistoryRepository.countGroupedByTypeAndRisk()) {
            String type = String.valueOf(row[0]);
            String risk = String.valueOf(row[1]);
            long count = ((Number) row[2]).longValue();
            if ("URL".equalsIgnoreCase(type)) {
                totalUrlChecks += count;
            } else if ("MESSAGE".equalsIgnoreCase(type)) {
                totalMessageChecks += count;
            }
            riskCounts.merge(risk, count, Long::sum);
        }

        Map<Long, Map<String, Long>> baselineByQuestion = new LinkedHashMap<>();
        Map<Long, Map<String, Long>> postByQuestion = new LinkedHashMap<>();

        for (Object[] row : surveyResponseRepository.aggregateCountsByQuestionPhaseAndAnswer()) {
            Long qId = ((Number) row[0]).longValue();
            String phase = String.valueOf(row[1]);
            String answer = String.valueOf(row[2]);
            long count = ((Number) row[3]).longValue();

            Map<Long, Map<String, Long>> target = "POST_SESSION".equalsIgnoreCase(phase)
                    ? postByQuestion
                    : baselineByQuestion;
            target.computeIfAbsent(qId, k -> new LinkedHashMap<>()).put(answer, count);
        }

        List<AdminStatisticsResponse.QuestionBreakdown> breakdowns = new ArrayList<>();
        for (SurveyQuestion q : surveyQuestionRepository.findByActiveTrueOrderByDisplayOrderAsc()) {
            breakdowns.add(new AdminStatisticsResponse.QuestionBreakdown(
                    q.getQuestionId(),
                    q.getQuestionText(),
                    baselineByQuestion.getOrDefault(q.getQuestionId(), Map.of()),
                    postByQuestion.getOrDefault(q.getQuestionId(), Map.of())
            ));
        }

        return new AdminStatisticsResponse(
                baselineRespondents,
                postRespondents,
                totalQuizAttempts,
                baselineAvg,
                postAvg,
                totalUrlChecks,
                totalMessageChecks,
                riskCounts,
                breakdowns
        );
    }

    private double averagePercentage(List<QuizResult> results) {
        if (results.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        int valid = 0;
        for (QuizResult r : results) {
            if (r.getTotalQuestions() != null && r.getTotalQuestions() > 0) {
                sum += (r.getScore() * 100.0) / r.getTotalQuestions();
                valid++;
            }
        }
        return valid == 0 ? 0.0 : Math.round((sum / valid) * 10.0) / 10.0;
    }
}
