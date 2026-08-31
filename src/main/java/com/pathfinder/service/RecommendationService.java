package com.pathfinder.service;

import com.pathfinder.model.LearnerProfile;
import com.pathfinder.model.Recommendation;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    private record Resource(String title, String type, String level, Set<String> tags,
                            int duration, String milestone, String reason) {}

    private final List<Resource> catalog = List.of(
        new Resource("Java Collections & Problem Solving", "Course", "Intermediate",
            Set.of("java", "dsa", "problem solving"),
            2, "Solve 20 array, string and stack problems",
            "Builds core problem-solving depth after Java basics."),
        new Resource("Spring Boot REST API Mastery", "Course", "Intermediate",
            Set.of("java", "spring boot", "backend", "api"),
            3, "Build and document a production-style REST API",
            "Directly supports a backend developer goal and uses your Java base."),
        new Resource("MySQL for Backend Developers", "Course", "Beginner",
            Set.of("sql", "mysql", "database", "backend"),
            2, "Design a normalized schema and write 25 SQL queries",
            "Strengthens the database layer required in backend projects."),
        new Resource("Build a Food Donation REST Platform", "Project", "Intermediate",
            Set.of("java", "spring boot", "mysql", "backend", "project"),
            4, "Deploy a CRUD workflow with validation and role-based access",
            "A realistic project combines API, database and business logic skills."),
        new Resource("Git & GitHub Collaboration", "Course", "Beginner",
            Set.of("git", "github", "development"),
            1, "Create branches, pull requests and a clean project README",
            "Improves development workflow and makes project work reviewable."),
        new Resource("System Design Fundamentals", "Course", "Advanced",
            Set.of("backend", "system design", "architecture"),
            3, "Design a scalable notification or booking service",
            "A next-step skill once REST APIs and databases are comfortable."),
        new Resource("Spring Security & JWT", "Course", "Advanced",
            Set.of("java", "spring boot", "security", "jwt"),
            2, "Secure an API with login, roles and JWT",
            "Extends Spring Boot into production-ready authentication."),
        new Resource("Backend Capstone Assessment", "Assessment", "Intermediate",
            Set.of("java", "spring boot", "mysql", "api"),
            1, "Pass the API design and debugging assessment",
            "Validates whether the most important backend skills are ready.")
    );

    public List<Recommendation> recommend(LearnerProfile p) {
        String goal = safe(p.getGoal()).toLowerCase();
        Set<String> interests = p.getInterests() == null ? Set.of() :
                p.getInterests().stream().map(x -> x.toLowerCase().trim()).collect(Collectors.toSet());
        Set<String> completed = p.getCompletedCourses() == null ? Set.of() :
                p.getCompletedCourses().stream().map(x -> x.toLowerCase()).collect(Collectors.toSet());

        return catalog.stream()
            .filter(r -> !completed.contains(r.title().toLowerCase()))
            .map(r -> {
                int score = 30;
                for (String tag : r.tags()) {
                    if (interests.contains(tag)) score += 12;
                    if (goal.contains(tag)) score += 10;
                }
                if (goal.contains("backend") && r.tags().contains("backend")) score += 12;
                if (p.getLevel() != null && r.level().equalsIgnoreCase(p.getLevel())) score += 8;
                if (r.level().equals("Advanced") && !"Advanced".equalsIgnoreCase(p.getLevel())) score -= 12;
                score = Math.max(40, Math.min(98, score));
                String reason = r.reason() + " Recommendation score is " + score + "% based on goal, interests and level.";
                List<String> prereq = prerequisitesFor(r, p);
                return new Recommendation(r.title(), r.type(), r.level(), score, reason,
                        r.duration(), prereq, r.milestone());
            })
            .sorted(Comparator.comparingInt(Recommendation::match).reversed())
            .limit(6)
            .toList();
    }

    private List<String> prerequisitesFor(Resource r, LearnerProfile p) {
        List<String> result = new ArrayList<>();
        String t = r.title().toLowerCase();
        if (t.contains("spring") && p.getLevel().equalsIgnoreCase("Beginner"))
            result.add("Java fundamentals");
        if (t.contains("system design"))
            result.add("REST APIs");
        if (t.contains("security"))
            result.add("Spring Boot REST API");
        if (t.contains("assessment"))
            result.add("Spring Boot REST API");
        return result;
    }

    public String chat(LearnerProfile p, String question) {
        String q = safe(question).toLowerCase();
        if (q.contains("why") || q.contains("recommend")) {
            return "I prioritized Spring Boot REST API, MySQL and a backend project because they overlap strongly with your stated backend goal and interests. The scores are generated from transparent profile-to-resource matching, so you can understand and change the recommendations.";
        }
        if (q.contains("next") || q.contains("start")) {
            return "Start with the highest-match item, finish its milestone, then move to the next prerequisite. For your current profile, Spring Boot REST API is the best first step.";
        }
        if (q.contains("hours") || q.contains("time")) {
            return "With " + p.getWeeklyHours() + " hours/week, use 60% for the main course, 25% for hands-on practice, and 15% for review or an assessment.";
        }
        return "Ask me things like: “Why did you recommend Spring Boot?”, “What should I learn next?”, or “How should I use my weekly hours?”";
    }

    private String safe(String s) { return s == null ? "" : s; }
}
