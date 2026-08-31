package com.pathfinder.model;

import java.util.List;

public record Recommendation(
        String title,
        String type,
        String level,
        int match,
        String reason,
        int durationWeeks,
        List<String> prerequisites,
        String milestone
) {}
