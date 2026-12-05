package com.vtu.cyberawareness.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.Map;

public record QuizSubmitRequest(
        @NotEmpty(message = "Please answer at least one quiz question.")
        Map<Long, String> answers,
        String quizPhase
) {}
