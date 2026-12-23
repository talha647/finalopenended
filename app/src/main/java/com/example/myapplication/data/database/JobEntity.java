package com.example.myapplication.data.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "jobs")
public class JobEntity {
    @PrimaryKey(autoGenerate = true)
    private long id;

    private String title;
    private String company;
    private String location;
    private String type; // Remote, On-site, Hybrid
    private String experience;
    private String description;
    private String skills;
    private boolean isSaved;
    private boolean isApplied;

    public JobEntity(String title, String company, String location, String type, String experience, String description, String skills, boolean isSaved, boolean isApplied) {
        this.title = title;
        this.company = company;
        this.location = location;
        this.type = type;
        this.experience = experience;
        this.description = description;
        this.skills = skills;
        this.isSaved = isSaved;
        this.isApplied = isApplied;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public boolean isSaved() { return isSaved; }
    public void setSaved(boolean saved) { isSaved = saved; }

    public boolean isApplied() { return isApplied; }
    public void setApplied(boolean applied) { isApplied = applied; }
}
