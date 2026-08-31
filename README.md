# PathFinder — AI-Powered Personalized Learning Path Recommender

PathFinder is a runnable Spring Boot prototype that converts a learner profile into an explainable learning roadmap.

## Features
- Conversational AI-assistant style interface
- Learner profiling: goal, interests, level, completed courses and weekly hours
- Transparent recommendation scoring
- Prerequisites and milestones
- Progress dashboard
- Explainable recommendation reasons
- Interactive chat for "why", "what next", and study-time questions
- Responsive UI
- No database or API key required for the demo

## Architecture
Browser (HTML/CSS/JS)
→ Spring MVC / REST API
→ RecommendationService
→ In-memory learner profile + learning-resource catalog

The recommendation engine is intentionally deterministic for the prototype: profile signals are converted into scores using content/tag matching, goal overlap, level fit and prerequisite logic. This makes the demo explainable and reproducible. An LLM provider can be plugged into `RecommendationService` later without changing the UI contract.

## Requirements
- Java 17+
- Maven 3.9+

## Run locally
```bash
mvn spring-boot:run
```
Open: http://localhost:8080

Or:
```bash
mvn clean package
java -jar target/pathfinder-1.0.0.jar
```

## Demo flow
1. Open Overview.
2. Show progress, weekly commitment and recommendations.
3. Open Learner Profile and change goal/interests/level.
4. Click "Generate personalized path".
5. Open My Roadmap and explain prerequisites + milestones.
6. Open AI Assistant and ask "Why did you recommend Spring Boot?"
7. Ask "How should I use my weekly hours?"
8. Return to Overview to show the updated profile and recommendations.

## Project structure
- `src/main/java/com/pathfinder/model` — profile and recommendation models
- `src/main/java/com/pathfinder/service` — recommendation + assistant logic
- `src/main/java/com/pathfinder/controller` — page and REST controllers
- `src/main/resources/templates` — UI
- `src/main/resources/static` — CSS and JavaScript
- `docs` — solution documentation and presentation outline

## Limitations / future improvements
- Replace in-memory profile storage with PostgreSQL/MySQL.
- Add authentication and per-user persistence.
- Add embeddings/vector search over a real course catalog.
- Add an LLM adapter for natural-language profile extraction and richer explanations.
- Add event tracking for course completion and adaptive re-ranking.
- Deploy to a cloud platform and add CI/CD.
