package com.vtu.cyberawareness.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AnalyzeUrlRequest(
        @NotBlank(message = "Please enter a URL to inspect.")
        @Size(max = 2048, message = "URL text must not exceed 2048 characters.")
        String url
) {}
