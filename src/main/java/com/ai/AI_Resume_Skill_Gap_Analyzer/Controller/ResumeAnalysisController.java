package com.ai.AI_Resume_Skill_Gap_Analyzer.Controller;





import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.ai.AI_Resume_Skill_Gap_Analyzer.Service.GeminiAiService;
import com.ai.AI_Resume_Skill_Gap_Analyzer.Service.PdfTextExtractorService;
import com.ai.AI_Resume_Skill_Gap_Analyzer.dto.ResumeAnalysisRequest;
import com.ai.AI_Resume_Skill_Gap_Analyzer.dto.ResumeAnalysisResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/resume")
public class ResumeAnalysisController {

    private final GeminiAiService geminiAiService;
    private final PdfTextExtractorService pdfTextExtractorService;

    public ResumeAnalysisController(
            GeminiAiService geminiAiService,
            PdfTextExtractorService pdfTextExtractorService) {

        this.geminiAiService = geminiAiService;
        this.pdfTextExtractorService = pdfTextExtractorService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<ResumeAnalysisResponse> analyzeResume(
            @Valid @RequestBody ResumeAnalysisRequest request) {

        ResumeAnalysisResponse response =
                geminiAiService.analyzeResume(
                        request.getResumeText(),
                        request.getJobDescription()
                );

        return ResponseEntity.ok(response);
    }

    @PostMapping(
            value = "/analyze-pdf",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ResumeAnalysisResponse> analyzePdfResume(
            @RequestPart("file") MultipartFile file,
            @RequestParam("jobDescription") String jobDescription) {

        String extractedResumeText =
                pdfTextExtractorService.extractText(file);

        ResumeAnalysisResponse response =
                geminiAiService.analyzeResume(
                        extractedResumeText,
                        jobDescription
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {

        return ResponseEntity.ok(
                "AI Resume Skill Gap Analyzer is running successfully"
        );
    }
}


