package com.vtu.cyberawareness.dto;

import java.util.Map;

public record QuizQuestionDto(
        Long questionId,
        String category,
        String questionText,
        Map<String, String> options
) {}
