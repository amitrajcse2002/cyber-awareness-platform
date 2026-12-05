package com.vtu.cyberawareness.controller;

import com.vtu.cyberawareness.dto.SurveyQuestionDto;
import com.vtu.cyberawareness.dto.SurveySubmitRequest;
import com.vtu.cyberawareness.dto.SurveySubmitResponse;
import com.vtu.cyberawareness.service.SurveyService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/survey")
public class SurveyController {

    private final SurveyService surveyService;

    public SurveyController(SurveyService surveyService) {
        this.surveyService = surveyService;
    }

    @GetMapping("/questions")
    public List<SurveyQuestionDto> getSurveyQuestions() {
        return surveyService.getActiveSurveyQuestions();
    }

    @PostMapping
    public SurveySubmitResponse submitSurvey(@Valid @RequestBody SurveySubmitRequest request) {
        return surveyService.submitSurvey(request);
    }
}
