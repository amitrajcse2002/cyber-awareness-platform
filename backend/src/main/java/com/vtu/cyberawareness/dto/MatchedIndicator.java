package com.vtu.cyberawareness.dto;

public record MatchedIndicator(
        String ruleId,
        String category,
        String title,
        int points,
        String explanation
) {}
