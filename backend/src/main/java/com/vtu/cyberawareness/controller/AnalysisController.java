package com.vtu.cyberawareness.controller;

import com.vtu.cyberawareness.dto.AnalysisResponse;
import com.vtu.cyberawareness.dto.AnalyzeMessageRequest;
import com.vtu.cyberawareness.dto.AnalyzeUrlRequest;
import com.vtu.cyberawareness.service.AnalysisService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analyze")
public class AnalysisController {

    private final AnalysisService analysisService;

    public AnalysisController(AnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    @PostMapping("/url")
    public AnalysisResponse analyzeUrl(@Valid @RequestBody AnalyzeUrlRequest request) {
        return analysisService.analyzeUrl(request.url());
    }

    @PostMapping("/message")
    public AnalysisResponse analyzeMessage(@Valid @RequestBody AnalyzeMessageRequest request) {
        return analysisService.analyzeMessage(request.message());
    }
}
