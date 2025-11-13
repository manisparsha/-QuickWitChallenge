# Stupid Fast Game

A fun game where players must answer questions **wrong** as fast as possible!

## Game Rules

1. Players must answer each question wrong
2. Each question has a timer (e.g., 5 seconds)
3. Points are awarded for fast/wrong answers; penalty for correct answers or slow responses
4. Supports both multiplayer and solo play

## Tech Stack

- Backend: Java Spring Boot
- Frontend: React/JavaScript/HTML/CSS
- Deployment: Backend on Heroku/Railway/AWS, Frontend on Vercel/Netlify

## Endpoints

- `GET /api/question`: Return a random question
- `POST /api/answer`: User submits answer, timer, and optionally username
- `GET /api/score/{playerId}`: Returns current player score/history
- `POST /api/start`: Start/restart game; optional multiplayer room setup

## Core Logic

- Store question bank (simple JSON, DB, or array)
- Track correct answers for comparison
- If submitted answer matches correct answer, mark as incorrect (penalty)
- If submitted answer is not correct, award point for the round
- Bonus point for answering quickly (within timer)
- Maintain session/user scores

## Setup Instructions

### Backend

1. Navigate to the root directory
2. Run `mvn spring-boot:run` to start the backend server

### Frontend

1. Navigate to the `frontend/stupid-fast-client` directory
2. Run `npm install` to install dependencies
3. Run `npm start` to start the development server

## Game Flow

1. User clicks "Start Game" or joins room
2. Game fetches random question and displays timer
3. User types answer, submits before timer ends
4. Backend checks if answer is wrong and on time
5. Client shows feedback and score update
6. Next question after a short pause

## Extra Features

- Question packs by category (math, colors, geography)
- Multiplayer rooms (using session IDs)
- Sound effects for fast/wrong/correct responses
- Leaderboards and "funniest answer" highlights
- Option to review answers after game ends