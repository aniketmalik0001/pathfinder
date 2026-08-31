package com.pathfinder.model;

import java.util.ArrayList;
import java.util.List;

public class LearnerProfile {
    private String name = "Aniket";
    private String goal = "Become a job-ready Java backend developer";
    private String level = "Intermediate";
    private List<String> interests = new ArrayList<>(List.of("Java", "Spring Boot", "SQL"));
    private List<String> completedCourses = new ArrayList<>(List.of("Java Basics"));
    private int weeklyHours = 8;
    private int progress = 35;

    public LearnerProfile() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGoal() { return goal; }
    public void setGoal(String goal) { this.goal = goal; }
    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }
    public List<String> getInterests() { return interests; }
    public void setInterests(List<String> interests) { this.interests = interests; }
    public List<String> getCompletedCourses() { return completedCourses; }
    public void setCompletedCourses(List<String> completedCourses) { this.completedCourses = completedCourses; }
    public int getWeeklyHours() { return weeklyHours; }
    public void setWeeklyHours(int weeklyHours) { this.weeklyHours = weeklyHours; }
    public int getProgress() { return progress; }
    public void setProgress(int progress) { this.progress = progress; }
}
