package com.example.myapplication.data.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_profile")
public class UserProfileEntity {
    @PrimaryKey
    private int id = 1; // Single user profile

    private String name;
    private String education;
    private String degree;
    private String university;
    private String graduationYear;
    private String skills;
    private String experience;
    private String projects;
    private String certifications;
    private String preferredRole;
    private String preferredIndustry;
    private String location;
    private String experienceLevel;
    private String careerGoals;

    // Selected Primary Career fields
    private String selectedCareerTitle;
    private String selectedCareerCategory;
    private String selectedCareerDesc;

    public UserProfileEntity() {
        this.name = "John Doe";
        this.education = "Bachelor's";
        this.degree = "Computer Science";
        this.university = "Tech University";
        this.graduationYear = "2024";
        this.skills = "Java, Android, SQL, Git";
        this.experience = "1 Year Internship";
        this.projects = "E-Commerce App, Chat App";
        this.certifications = "Android Certified Developer";
        this.preferredRole = "Android Developer";
        this.preferredIndustry = "Software Development";
        this.location = "Remote";
        this.experienceLevel = "Junior";
        this.careerGoals = "Become a Senior Mobile Architect";
        this.selectedCareerTitle = "Software Developer";
        this.selectedCareerCategory = "Technology & IT";
        this.selectedCareerDesc = "Builds and maintains robust software applications and systems.";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }

    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }

    public String getUniversity() { return university; }
    public void setUniversity(String university) { this.university = university; }

    public String getGraduationYear() { return graduationYear; }
    public void setGraduationYear(String graduationYear) { this.graduationYear = graduationYear; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getProjects() { return projects; }
    public void setProjects(String projects) { this.projects = projects; }

    public String getCertifications() { return certifications; }
    public void setCertifications(String certifications) { this.certifications = certifications; }

    public String getPreferredRole() { return preferredRole; }
    public void setPreferredRole(String preferredRole) { this.preferredRole = preferredRole; }

    public String getPreferredIndustry() { return preferredIndustry; }
    public void setPreferredIndustry(String preferredIndustry) { this.preferredIndustry = preferredIndustry; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getExperienceLevel() { return experienceLevel; }
    public void setExperienceLevel(String experienceLevel) { this.experienceLevel = experienceLevel; }

    public String getCareerGoals() { return careerGoals; }
    public void setCareerGoals(String careerGoals) { this.careerGoals = careerGoals; }

    public String getSelectedCareerTitle() { return selectedCareerTitle; }
    public void setSelectedCareerTitle(String selectedCareerTitle) { this.selectedCareerTitle = selectedCareerTitle; }

    public String getSelectedCareerCategory() { return selectedCareerCategory; }
    public void setSelectedCareerCategory(String selectedCareerCategory) { this.selectedCareerCategory = selectedCareerCategory; }

    public String getSelectedCareerDesc() { return selectedCareerDesc; }
    public void setSelectedCareerDesc(String selectedCareerDesc) { this.selectedCareerDesc = selectedCareerDesc; }
}
