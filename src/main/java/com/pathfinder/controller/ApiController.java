package com.pathfinder.controller;

import com.pathfinder.model.LearnerProfile;
import com.pathfinder.service.RecommendationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ApiController {
    private final RecommendationService service;
    private LearnerProfile profile = new LearnerProfile();

    public ApiController(RecommendationService service) {
        this.service = service;
    }

    @GetMapping("/profile")
    public LearnerProfile profile() { return profile; }

    @PutMapping("/profile")
    public LearnerProfile update(@Valid @RequestBody LearnerProfile updated) {
        profile = updated;
        return profile;
    }

    @GetMapping("/recommendations")
    public List<?> recommendations() { return service.recommend(profile); }

    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> body) {
        return Map.of("reply", service.chat(profile, body.getOrDefault("question", "")));
    }
}
