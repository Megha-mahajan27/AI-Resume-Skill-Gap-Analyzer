package com.ai.AI_Resume_Skill_Gap_Analyzer.dto;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ResumeAnalysisRequest {

    @NotBlank(message = "Resume text is required")
    @Size(min = 50, max = 15000,
          message = "Resume text must contain 50 to 15000 characters")
    private String resumeText;

    @NotBlank(message = "Job description is required")
    @Size(min = 30, max = 10000,
          message = "Job description must contain 30 to 10000 characters")
    private String jobDescription;

    public String getResumeText() {
        return resumeText;
    }

    public void setResumeText(String resumeText) {
        this.resumeText = resumeText;
    }

    public String getJobDescription() {
        return jobDescription;
    }

    public void setJobDescription(String jobDescription) {
        this.jobDescription = jobDescription;
    }
}