# Pakistan Cricket Team Data Analysis API

A full-featured **Spring Boot 3 / Java 17** REST API for managing Pakistan
cricket team data — players, matches, and per-match player performances —
with built-in statistical analysis (batting averages, strike rates, economy
rates, top run-scorers, top wicket-takers, and overall team summary).

Built as a clean, layered Spring Boot application: **Controller → Service →
Repository → Entity**, with DTO-based validation, centralized exception
handling, and an in-memory H2 database pre-loaded with sample data so it
runs immediately with zero setup.

---

## Tech Stack

- Java 17
- Spring Boot 3.2.5
  - Spring Web (REST API)
  - Spring Data JPA (Hibernate)
  - Spring Validation (Bean Validation / Jakarta Validation)
- H2 in-memory database
- Maven

---

## Project Structure

```
pcb-analytics/
├── pom.xml
└── src/main/
    ├── java/com/pcb/analytics/
    │   ├── PcbAnalyticsApplication.java
    │   ├── model/              # JPA entities & enums
    │   │   ├── Player.java
    │   │   ├── Match.java
    │   │   ├── Performance.java
    │   │   ├── PlayerRole.java
    │   │   ├── MatchFormat.java
    │   │   └── MatchResult.java
    │   ├── dto/                 # Request/response DTOs
    │   │   ├── PlayerRequest.java
    │   │   ├── MatchRequest.java
    │   │   ├── PerformanceRequest.java
    │   │   ├── PlayerStatsResponse.java
    │   │   └── TeamSummaryResponse.java
    │   ├── repository/          # Spring Data JPA repositories
    │   │   ├── PlayerRepository.java
    │   │   ├── MatchRepository.java
    │   │   └── PerformanceRepository.java
    │   ├── service/             # Business logic
    │   │   ├── PlayerService.java
    │   │   ├── MatchService.java
    │   │   └── PerformanceService.java
    │   ├── controller/          # REST controllers
    │   │   ├── PlayerController.java
    │   │   ├── MatchController.java
    │   │   └── PerformanceController.java
    │   └── exception/           # Global error handling
    │       ├── ApiError.java
    │       ├── ResourceNotFoundException.java
    │       ├── DuplicateResourceException.java
    │       └── GlobalExceptionHandler.java
    └── resources/
        ├── application.properties
        └── data.sql              # Seed data (8 players, 5 matches, 20 performances)
```

---

## How to Run

### Prerequisites
- JDK 17+
- Maven 3.8+ (or use the included `mvnw` wrapper if you generate one with `mvn -N wrapper:wrapper`)

### Steps

```bash
# 1. Navigate to the project folder
cd pcb-analytics

# 2. Run the application
mvn spring-boot:run

# OR build a jar and run it
mvn clean package
java -jar target/pcb-analytics-1.0.0.jar
```

The API will start at: **http://localhost:8080**

### H2 Database Console
A web console for the in-memory database is available at:
`http://localhost:8080/h2-console`

- JDBC URL: `jdbc:h2:mem:pcbdb`
- Username: `sa`
- Password: *(leave blank)*

---

## Data Model Overview

| Entity        | Description                                                                 |
|---------------|------------------------------------------------------------------------------|
| **Player**     | A squad member — name, role (BATSMAN/BOWLER/ALL_ROUNDER/WICKET_KEEPER), batting/bowling style, date of birth, jersey number, active status |
| **Match**      | An international match — opponent, venue, date, format (TEST/ODI/T20I), result (WIN/LOSS/DRAW/TIE/NO_RESULT), scores |
| **Performance**| A single player's stats in a single match — runs, balls faced, fours, sixes, dismissal, overs bowled, runs conceded, wickets, catches. Links Player ↔ Match (one record per player per match) |

---

## API Endpoints

### Players — `/api/v1/players`

| Method | Endpoint                              | Description                                  |
|--------|----------------------------------------|-----------------------------------------------|
| GET    | `/api/v1/players`                       | List all players |
| GET    | `/api/v1/players?role=BOWLER`           | Filter by role |
| GET    | `/api/v1/players?active=true`           | Filter active players |
| GET    | `/api/v1/players?name=babar`            | Search by name (partial, case-insensitive) |
| GET    | `/api/v1/players/{id}`                  | Get a single player |
| POST   | `/api/v1/players`                       | Create a player |
| PUT    | `/api/v1/players/{id}`                  | Update a player |
| DELETE | `/api/v1/players/{id}`                  | Delete a player |

**Create Player – sample request body**
```json
{
  "name": "Saud Shakeel",
  "role": "BATSMAN",
  "battingStyle": "Left-hand bat",
  "bowlingStyle": null,
  "dateOfBirth": "1998-08-22",
  "jerseyNumber": 22,
  "active": true
}
```

### Matches — `/api/v1/matches`

| Method | Endpoint                                            | Description                          |
|--------|------------------------------------------------------|-----------------------------------------|
| GET    | `/api/v1/matches`                                     | List all matches |
| GET    | `/api/v1/matches?format=ODI`                          | Filter by format (TEST/ODI/T20I) |
| GET    | `/api/v1/matches?result=WIN`                          | Filter by result |
| GET    | `/api/v1/matches?opponent=india`                      | Search by opponent name |
| GET    | `/api/v1/matches?startDate=2024-01-01&endDate=2024-12-31` | Filter by date range |
| GET    | `/api/v1/matches/{id}`                                | Get a single match |
| POST   | `/api/v1/matches`                                     | Create a match |
| PUT    | `/api/v1/matches/{id}`                                | Update a match |
| DELETE | `/api/v1/matches/{id}`                                | Delete a match |
| GET    | `/api/v1/matches/summary`                             | Overall team statistics |

**Create Match – sample request body**
```json
{
  "opponent": "Bangladesh",
  "venue": "Sher-e-Bangla National Stadium, Dhaka",
  "matchDate": "2024-09-01",
  "format": "ODI",
  "result": "WIN",
  "pakistanScore": 270,
  "opponentScore": 250
}
```

**Team summary – sample response**
```json
{
  "totalMatches": 5,
  "wins": 3,
  "losses": 1,
  "draws": 1,
  "ties": 0,
  "noResults": 0,
  "winPercentage": 60.0,
  "matchesByFormat": {
    "TEST": 1,
    "ODI": 2,
    "T20I": 2
  }
}
```

### Performances — `/api/v1/performances`

| Method | Endpoint                                              | Description                                |
|--------|----------------------------------------------------------|-----------------------------------------------|
| GET    | `/api/v1/performances`                                    | List all performance records |
| GET    | `/api/v1/performances?playerId=1`                         | All performances for a player |
| GET    | `/api/v1/performances?matchId=2`                          | All performances in a match |
| GET    | `/api/v1/performances/{id}`                               | Get a single performance record |
| POST   | `/api/v1/performances`                                    | Create a performance record |
| PUT    | `/api/v1/performances/{id}`                               | Update a performance record |
| DELETE | `/api/v1/performances/{id}`                               | Delete a performance record |
| GET    | `/api/v1/performances/stats/player/{playerId}`            | Career stats for a player |
| GET    | `/api/v1/performances/stats/top-run-scorers?limit=5`      | Top run-scorers |
| GET    | `/api/v1/performances/stats/top-wicket-takers?limit=5`    | Top wicket-takers |

**Create Performance – sample request body**
```json
{
  "playerId": 1,
  "matchId": 1,
  "runsScored": 80,
  "ballsFaced": 90,
  "fours": 8,
  "sixes": 1,
  "wasOut": false,
  "oversBowled": 0.0,
  "runsConceded": 0,
  "wicketsTaken": 0,
  "catches": 1
}
```

**Player stats – sample response**
```json
{
  "playerId": 1,
  "playerName": "Babar Azam",
  "innings": 3,
  "totalRuns": 311,
  "totalWickets": 0,
  "timesOut": 2,
  "battingAverage": 155.5
}
```

Each `Performance` record also exposes computed fields:
- `strikeRate` = (runsScored / ballsFaced) × 100
- `economyRate` = runsConceded / oversBowled

---

## Validation & Error Handling

All input DTOs use Jakarta Bean Validation (`@NotNull`, `@NotBlank`, `@Min`,
`@Max`, `@Past`, etc.). Invalid requests return **HTTP 400** with field-level
details:

```json
{
  "timestamp": "2026-06-13T10:15:30",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed for one or more fields",
  "path": "/api/v1/players",
  "validationErrors": {
    "jerseyNumber": "Jersey number is required",
    "name": "Player name is required"
  }
}
```

Other handled cases:
- **404 Not Found** – requested Player/Match/Performance doesn't exist
- **409 Conflict** – duplicate jersey number, or duplicate performance
  (same player + same match)
- **400 Bad Request** – invalid enum values, type mismatches, or business
  rule violations (e.g. runs scored without balls faced)
- **500 Internal Server Error** – fallback for unexpected errors

---

## Seed Data

`data.sql` pre-loads:
- **8 players** (Babar Azam, Mohammad Rizwan, Shaheen Afridi, Shadab Khan,
  Fakhar Zaman, Naseem Shah, Imam-ul-Haq, Haris Rauf)
- **5 matches** (vs India, New Zealand, Australia, England, Sri Lanka across
  ODI, T20I and TEST formats)
- **20 performance records** linking the players to those matches

This means you can immediately call any endpoint (e.g.
`GET /api/v1/performances/stats/top-run-scorers`) and see meaningful results
without manually creating data first.

---

## Possible Extensions (Good Talking Points for Interviews)

- Add Spring Security (JWT-based auth) for admin-only write operations
- Add pagination & sorting (`Pageable`) to list endpoints
- Add Swagger/OpenAPI documentation (springdoc-openapi)
- Switch H2 to PostgreSQL/MySQL for persistence
- Add caching (Spring Cache) for the analysis endpoints
- Add unit tests (JUnit 5 + Mockito) and integration tests (`@SpringBootTest` + `MockMvc`)
- Containerize with Docker / docker-compose
