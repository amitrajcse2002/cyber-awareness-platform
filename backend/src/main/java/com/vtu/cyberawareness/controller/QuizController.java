package com.vtu.cyberawareness.controller;

import com.vtu.cyberawareness.dto.QuizQuestionDto;
import com.vtu.cyberawareness.dto.QuizSubmitRequest;
import com.vtu.cyberawareness.dto.QuizSubmitResponse;
import com.vtu.cyberawareness.service.QuizService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @GetMapping
    public List<QuizQuestionDto> getQuizQuestions() {
        return quizService.getActiveQuestions();
    }

    @PostMapping("/submit")
    public QuizSubmitResponse submitQuiz(@Valid @RequestBody QuizSubmitRequest request) {
        return quizService.submitQuiz(request);
    }
}
