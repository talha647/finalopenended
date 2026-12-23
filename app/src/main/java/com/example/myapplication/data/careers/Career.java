package com.example.myapplication.data.careers;

import java.io.Serializable;

public class Career implements Serializable {
    private String id;
    private String title;
    private String category;
    private boolean isComputer;
    private String imageUrl;
    private String emoji;
    private String shortDescription;
    private String detailedDescription;
    private String dailyResponsibilities;
    private String requiredEducation;
    private String requiredSkills;
    private String softSkills;
    private String experienceLevel;
    private String salaryRange;
    private String demand;
    private String futureGrowth;
    private String difficulty;
    private String advantages;
    private String challenges;
    private String careerPath;
    private String workEnvironment;
    private String learningRoadmap;
    private String relatedCareers;
    private boolean isFavorite;

    public Career(String id, String title, String category, boolean isComputer, String imageUrl, String emoji, String shortDescription, String detailedDescription, String dailyResponsibilities, String requiredEducation, String requiredSkills, String softSkills, String experienceLevel, String salaryRange, String demand, String futureGrowth, String difficulty, String advantages, String challenges, String careerPath, String workEnvironment, String learningRoadmap, String relatedCareers) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.isComputer = isComputer;
        this.imageUrl = imageUrl;
        this.emoji = emoji;
        this.shortDescription = shortDescription;
        this.detailedDescription = detailedDescription;
        this.dailyResponsibilities = dailyResponsibilities;
        this.requiredEducation = requiredEducation;
        this.requiredSkills = requiredSkills;
        this.softSkills = softSkills;
        this.experienceLevel = experienceLevel;
        this.salaryRange = salaryRange;
        this.demand = demand;
        this.futureGrowth = futureGrowth;
        this.difficulty = difficulty;
        this.advantages = advantages;
        this.challenges = challenges;
        this.careerPath = careerPath;
        this.workEnvironment = workEnvironment;
        this.learningRoadmap = learningRoadmap;
        this.relatedCareers = relatedCareers;
        this.isFavorite = false;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public boolean isComputer() { return isComputer; }
    public String getImageUrl() { return imageUrl; }
    public String getEmoji() { return emoji; }
    public String getShortDescription() { return shortDescription; }
    public String getDetailedDescription() { return detailedDescription; }
    public String getDailyResponsibilities() { return dailyResponsibilities; }
    public String getRequiredEducation() { return requiredEducation; }
    public String getRequiredSkills() { return requiredSkills; }
    public String getSoftSkills() { return softSkills; }
    public String getExperienceLevel() { return experienceLevel; }
    public String getSalaryRange() { return salaryRange; }
    public String getDemand() { return demand; }
    public String getFutureGrowth() { return futureGrowth; }
    public String getDifficulty() { return difficulty; }
    public String getAdvantages() { return advantages; }
    public String getChallenges() { return challenges; }
    public String getCareerPath() { return careerPath; }
    public String getWorkEnvironment() { return workEnvironment; }
    public String getLearningRoadmap() { return learningRoadmap; }
    public String getRelatedCareers() { return relatedCareers; }
    public boolean isFavorite() { return isFavorite; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}
