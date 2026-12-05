package com.vtu.cyberawareness.dto;

import java.util.List;

public record AwarenessDto(
        Long contentId,
        String title,
        String category,
        String summary,
        String body,
        List<String> redFlags,
        List<String> preventionSteps,
        String sourceUrl
) {}
