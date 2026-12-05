package com.vtu.cyberawareness.controller;

import com.vtu.cyberawareness.dto.AdminStatisticsResponse;
import com.vtu.cyberawareness.service.AdminStatisticsService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminStatisticsService statisticsService;

    public AdminController(AdminStatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }

    @GetMapping("/statistics")
    public AdminStatisticsResponse getStatistics() {
        return statisticsService.getStatistics();
    }

    @GetMapping("/me")
    public Map<String, String> verifyAdmin(Authentication authentication) {
        return Map.of("username", authentication.getName(), "status", "AUTHENTICATED");
    }
}
