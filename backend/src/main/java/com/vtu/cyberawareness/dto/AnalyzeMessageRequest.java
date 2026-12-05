package com.vtu.cyberawareness.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AnalyzeMessageRequest(
        @NotBlank(message = "Please enter a sample message to inspect.")
        @Size(max = 4000, message = "Message text must not exceed 4000 characters.")
        String message
) {}
