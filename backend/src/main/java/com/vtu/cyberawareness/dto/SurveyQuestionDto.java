package com.vtu.cyberawareness.dto;

import java.util.List;

public record SurveyQuestionDto(
        Long questionId,
        String questionText,
        String questionType,
        List<String> options,
        Integer displayOrder
) {}
