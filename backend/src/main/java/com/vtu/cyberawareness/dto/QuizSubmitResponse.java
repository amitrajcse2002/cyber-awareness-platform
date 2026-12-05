package com.vtu.cyberawareness.dto;

import java.util.List;

public record QuizSubmitResponse(
        int score,
        int totalQuestions,
        double percentage,
        String quizPhase,
        List<QuestionFeedback> feedback
) {
    public record QuestionFeedback(
            Long questionId,
            String questionText,
            String selectedOption,
            String correctOption,
            boolean correct,
            String explanation
    ) {}
}
