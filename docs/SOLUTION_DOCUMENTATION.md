# PathFinder — Solution Documentation

## 1. Problem Understanding
Online learning platforms contain thousands of resources, but a learner usually receives a list of courses rather than an ordered plan. The problem is to transform a learner's goal, interests, current level and learning history into an actionable roadmap.

## 2. Proposed Solution
PathFinder builds a learner profile and ranks learning resources using transparent matching signals. The highest-ranked resources become the learner's next steps. Each recommendation includes:
- match score
- explanation
- level
- duration
- prerequisites
- milestone

The interface also provides an assistant that explains recommendations and answers planning questions.

## 3. System Architecture
1. Browser UI (HTML/CSS/JavaScript)
2. Spring Boot REST controllers
3. Recommendation service
4. In-memory learner profile and resource catalog

### Request flow
Profile form → PUT `/api/profile` → RecommendationService → ranked resources → dashboard/roadmap.

Chat flow:
Question → POST `/api/chat` → intent-style keyword routing → explainable response.

## 4. AI / ML Techniques
The prototype uses an explainable recommendation approach:
- content/tag matching between learner interests and resource tags
- goal-text overlap
- experience-level compatibility
- prerequisite filtering
- completed-course filtering
- weighted ranking

This is an interpretable baseline recommender. It is suitable for a prototype because every score can be traced to a profile signal.

### Production AI upgrade
A production version can use:
- embeddings for semantic matching between goals and course descriptions
- vector database retrieval
- an LLM for goal extraction, explanation and conversational planning
- a hybrid ranker combining collaborative filtering + content-based signals
- feedback-based re-ranking using completion and rating data

## 5. Key Workflows
### A. Profile creation
Learner enters goal, level, interests, completed courses and weekly hours.

### B. Recommendation generation
The engine removes completed items, calculates a score for every remaining resource, sorts by score and returns the top six.

### C. Roadmap generation
The same ranked recommendations are displayed sequentially. Prerequisites and milestones make the order actionable.

### D. Adaptive feedback
When the profile changes, the recommendation list is regenerated. This demonstrates adaptation to learner feedback.

### E. AI assistant
The assistant explains why items were selected and provides next-step/time-planning guidance.

## 6. Example
Goal: Become a job-ready Java backend developer
Interests: Java, Spring Boot, SQL
Level: Intermediate
Weekly time: 8 hours

Expected high-ranking path:
1. Spring Boot REST API Mastery
2. MySQL for Backend Developers
3. Build a Food Donation REST Platform
4. Java Collections & Problem Solving
5. Backend Capstone Assessment
6. Spring Security & JWT

## 7. Evaluation Metrics
For a production system:
- Precision@K / Recall@K for recommendations
- completion rate
- milestone completion time
- learner satisfaction
- recommendation acceptance rate
- improvement in assessment score
- retention / weekly active learners

## 8. Challenges
- Making recommendations understandable rather than a black box
- Avoiding prerequisite violations
- Balancing goal relevance with skill progression
- Adapting to incomplete learner profiles
- Separating prototype logic from future LLM integration

## 9. Future Scope
- user authentication and database persistence
- real course APIs
- embeddings + vector search
- LLM-powered conversational profile extraction
- learning analytics
- notifications and reminders
- A/B testing of ranking strategies
- cloud deployment
