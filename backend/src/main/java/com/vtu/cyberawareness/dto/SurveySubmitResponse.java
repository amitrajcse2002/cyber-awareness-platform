package com.vtu.cyberawareness.dto;

public record SurveySubmitResponse(
        String message,
        String surveyPhase,
        int answersRecorded
) {}
