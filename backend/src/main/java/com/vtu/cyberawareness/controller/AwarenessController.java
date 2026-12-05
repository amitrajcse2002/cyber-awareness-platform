package com.vtu.cyberawareness.controller;

import com.vtu.cyberawareness.dto.AwarenessDto;
import com.vtu.cyberawareness.service.AwarenessService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/awareness")
public class AwarenessController {

    private final AwarenessService awarenessService;

    public AwarenessController(AwarenessService awarenessService) {
        this.awarenessService = awarenessService;
    }

    @GetMapping
    public List<AwarenessDto> getAwarenessContent(@RequestParam(required = false) String category) {
        return awarenessService.getAwarenessContent(category);
    }
}
