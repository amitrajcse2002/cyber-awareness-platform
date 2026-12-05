package com.vtu.cyberawareness.dto;

import java.util.List;
import java.util.Map;

public record AdminStatisticsResponse(
        long baselineSurveyRespondents,
        long postSessionSurveyRespondents,
        long totalQuizAttempts,
        double baselineAverageQuizPercent,
        double postSessionAverageQuizPercent,
        long totalUrlChecks,
        long totalMessageChecks,
        Map<String, Long> scanCountsByRiskLevel,
        List<QuestionBreakdown> surveyBreakdowns
) {
    public record QuestionBreakdown(
            Long questionId,
            String questionText,
            Map<String, Long> baselineCounts,
            Map<String, Long> postSessionCounts
    ) {}
}
