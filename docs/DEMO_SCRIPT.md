# 3–5 Minute Demo Script

## 0:00–0:30 — Introduction
"PathFinder is an AI-powered personalized learning path recommender. Instead of giving a learner a generic list of courses, it builds an ordered roadmap from their goals, interests, experience level and learning history."

## 0:30–1:10 — Overview
Open the dashboard.
Point out:
- overall progress
- weekly commitment
- path confidence
- recommendation cards

Say: "Each recommendation has a match score and an explanation, so the learner can understand why it was selected."

## 1:10–2:00 — Learner Profile
Open Learner Profile.
Change:
- goal to "Become a job-ready Java backend developer"
- level to Intermediate
- interests to Java, Spring Boot, SQL
- weekly hours to 8

Click "Generate personalized path".

Say: "The path is regenerated from the updated profile."

## 2:00–2:50 — Roadmap
Open My Roadmap.
Show sequence, prerequisites and milestones.

Say: "The roadmap is more than a ranked list: every step has a milestone and prerequisite context."

## 2:50–3:40 — AI Assistant
Open AI Assistant.
Ask:
"Why did you recommend Spring Boot?"
Then:
"How should I use my weekly hours?"

Say: "The assistant makes the recommendation process explainable and gives actionable study planning guidance."

## 3:40–4:10 — Architecture
Show the architecture slide:
Browser → Spring Boot API → Recommendation Service → Profile + Resource Catalog.

Say: "The prototype uses an explainable content-based scoring engine. In production, embeddings, vector search and an LLM can be added behind the same API."

## 4:10–4:30 — Close
"PathFinder demonstrates personalized recommendations, structured sequencing, explainability and adaptation to learner feedback in one workflow."
