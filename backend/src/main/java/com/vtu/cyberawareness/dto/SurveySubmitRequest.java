package com.vtu.cyberawareness.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.Map;

public record SurveySubmitRequest(
        @NotEmpty(message = "Please answer the survey questions before submitting.")
        Map<Long, String> answers,
        String surveyPhase
) {}
