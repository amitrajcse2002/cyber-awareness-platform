package com.vtu.cyberawareness;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void corsPreflightAllowsVercelOrigins() throws Exception {
        mockMvc.perform(options("/api/awareness")
                        .header("Origin", "https://cyber-awareness-platform-c8rw3rfro-college-project-00ba.vercel.app")
                        .header("Access-Control-Request-Method", "GET"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin",
                        "https://cyber-awareness-platform-c8rw3rfro-college-project-00ba.vercel.app"));
    }

    @Test
    void awarenessEndpointReturnsSeededResources() throws Exception {
        mockMvc.perform(get("/api/awareness"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(10))))
                .andExpect(jsonPath("$[0].title", not(emptyOrNullString())));
    }

    @Test
    void analyzeUrlValidatesEmptyAndScoresSuspiciousUrl() throws Exception {
        mockMvc.perform(post("/api/analyze/url")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"url\":\"\"}"))
                .andExpect(status().isBadRequest());

        mockMvc.perform(post("/api/analyze/url")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"url\":\"http://192.168.1.10/sbi-kyc-verify\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.riskLevel", is("HIGH")))
                .andExpect(jsonPath("$.score", greaterThanOrEqualTo(50)))
                .andExpect(jsonPath("$.matchedIndicators", not(empty())));
    }

    @Test
    void quizAndSurveyFlowWorksAndUpdatesAdminStatistics() throws Exception {
        MvcResult quizGet = mockMvc.perform(get("/api/quiz"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(10)))
                .andReturn();

        JsonNode quizArray = objectMapper.readTree(quizGet.getResponse().getContentAsString());
        Long q1Id = quizArray.get(0).get("questionId").asLong();

        mockMvc.perform(post("/api/quiz/submit")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"quizPhase\":\"BASELINE\",\"answers\":{\"" + q1Id + "\":\"B\"}}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalQuestions", is(10)))
                .andExpect(jsonPath("$.score", greaterThanOrEqualTo(1)));

        MvcResult surveyGet = mockMvc.perform(get("/api/survey/questions"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(12)))
                .andReturn();

        JsonNode surveyArray = objectMapper.readTree(surveyGet.getResponse().getContentAsString());
        Long s1Id = surveyArray.get(0).get("questionId").asLong();

        mockMvc.perform(post("/api/survey")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"surveyPhase\":\"BASELINE\",\"answers\":{\"" + s1Id + "\":\"18–25\"}}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.answersRecorded", is(1)));

        mockMvc.perform(get("/api/admin/statistics"))
                .andExpect(status().isUnauthorized());

        mockMvc.perform(get("/api/admin/statistics")
                        .with(SecurityMockMvcRequestPostProcessors.httpBasic("admin", "Admin@123")))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.baselineSurveyRespondents", greaterThanOrEqualTo(1)))
                .andExpect(jsonPath("$.totalQuizAttempts", greaterThanOrEqualTo(1)));
    }
}
