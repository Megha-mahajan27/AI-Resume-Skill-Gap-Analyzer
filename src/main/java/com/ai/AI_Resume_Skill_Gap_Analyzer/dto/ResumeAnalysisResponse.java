package com.ai.AI_Resume_Skill_Gap_Analyzer.dto;



import java.util.List;

public class ResumeAnalysisResponse {

    private double matchPercentage;
    private double atsScore;
    private String experienceAnalysis;
    private List<String> matchedSkills;
    private List<String> missingSkills;
    private List<String> additionalSkills;
    private List<String> recommendations;
    private List<String> learningRoadmap;

    public double getMatchPercentage() {
        return matchPercentage;
    }

    public void setMatchPercentage(double matchPercentage) {
        this.matchPercentage = matchPercentage;
    }

    public double getAtsScore() {
        return atsScore;
    }

    public void setAtsScore(double atsScore) {
        this.atsScore = atsScore;
    }

    public String getExperienceAnalysis() {
        return experienceAnalysis;
    }

    public void setExperienceAnalysis(String experienceAnalysis) {
        this.experienceAnalysis = experienceAnalysis;
    }

    public List<String> getMatchedSkills() {
        return matchedSkills;
    }

    public void setMatchedSkills(List<String> matchedSkills) {
        this.matchedSkills = matchedSkills;
    }

    public List<String> getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(List<String> missingSkills) {
        this.missingSkills = missingSkills;
    }

    public List<String> getAdditionalSkills() {
        return additionalSkills;
    }

    public void setAdditionalSkills(List<String> additionalSkills) {
        this.additionalSkills = additionalSkills;
    }

    public List<String> getRecommendations() {
        return recommendations;
    }

    public void setRecommendations(List<String> recommendations) {
        this.recommendations = recommendations;
    }

    public List<String> getLearningRoadmap() {
        return learningRoadmap;
    }

    public void setLearningRoadmap(List<String> learningRoadmap) {
        this.learningRoadmap = learningRoadmap;
    }
}
