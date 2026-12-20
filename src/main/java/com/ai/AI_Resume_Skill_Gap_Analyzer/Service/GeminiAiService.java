package com.ai.AI_Resume_Skill_Gap_Analyzer.Service;



import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.ai.AI_Resume_Skill_Gap_Analyzer.dto.ResumeAnalysisResponse;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

@Service
public class GeminiAiService {

    private final ObjectMapper objectMapper;
    private final RestClient restClient;

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    public GeminiAiService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
        this.restClient = RestClient.create();
    }

    public ResumeAnalysisResponse analyzeResume(
            String resumeText,
            String jobDescription) {

        if (apiKey == null || apiKey.isBlank()) {
            throw new IllegalStateException(
                    "Gemini API key is missing");
        }

        String prompt = """
                You are an expert AI recruitment system.

                Analyze this resume against the job description.

                RESUME:
                %s

                JOB DESCRIPTION:
                %s

                Return only valid JSON:

                {
                  "matchPercentage": 0,
                  "atsScore": 0,
                  "experienceAnalysis": "",
                  "matchedSkills": [],
                  "missingSkills": [],
                  "additionalSkills": [],
                  "recommendations": [],
                  "learningRoadmap": []
                }

                Rules:
                - Scores must be between 0 and 100.
                - Identify technical and soft skills.
                - Do not invent qualifications.
                - Give practical learning recommendations.
                - Return JSON only.
                """.formatted(resumeText, jobDescription);

        Map<String, Object> request = Map.of(
                "contents", List.of(
                        Map.of("parts", List.of(
                                Map.of("text", prompt)
                        ))
                ),
                "generationConfig", Map.of(
                        "responseMimeType", "application/json",
                        "temperature", 0.2
                )
        );

        try {
            JsonNode result = restClient.post()
                    .uri(apiUrl + "?key={key}", apiKey)
                    .body(request)
                    .retrieve()
                    .body(JsonNode.class);

            if (result == null ||
                    !result.path("candidates").isArray() ||
                    result.path("candidates").isEmpty()) {
                throw new IllegalStateException(
                        "Empty Gemini response");
            }

            String aiText = result.path("candidates")
                    .get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text")
                    .asText();

            if (aiText.isBlank()) {
                throw new IllegalStateException(
                        "Gemini returned empty text");
            }

            return objectMapper.readValue(
                    aiText, ResumeAnalysisResponse.class);

        } catch (Exception e) {
            throw new RuntimeException(
                    "AI resume analysis failed: "
                            + e.getMessage(), e);
        }
    }
}
