package com.vtu.cyberawareness.dto;

import java.util.List;

public record AnalysisResponse(
        String inputType,
        int score,
        String riskLevel,
        String riskLabel,
        String interpretation,
        List<MatchedIndicator> matchedIndicators,
        List<String> safetyAdvice,
        String disclaimer
) {}
