# SpotMeetup — Group Meetup Optimizer

A Spring Boot application that collects participants' availability, location, and preferences, runs a recommendation engine, and lets the group vote on optimised meetup options.

## Tech Stack

| Layer | Tech |
|---|---|
| Backend | Java 21, Spring Boot 3.3, Spring MVC, Spring Data JPA, Hibernate, Flyway |
| Database | PostgreSQL |
| Frontend | Thymeleaf, HTMX, Alpine.js, Bootstrap 5 |
| Build | Maven |

## Quick Start (Local)

### 1. Prerequisites

- Java 21+
- Maven 3.9+
- PostgreSQL running locally

### 2. Create the database

```bash
createdb spotmeetup
# or via psql:
psql -U postgres -c "CREATE DATABASE spotmeetup;"
```

### 3. Configure credentials

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/spotmeetup
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD_HERE
```

### 4. Build & run

```bash
mvn clean package -DskipTests
java -jar target/meetup-optimizer-0.0.1-SNAPSHOT.jar
```

App starts at **http://localhost:8080**

Flyway automatically creates all tables on first run.

## Usage Flow

1. **Create a Room** — organiser picks days, activity types, expiry
2. **Share the link** — participants join with their name
3. **Fill preferences** — 4-step wizard (availability → location → travel → preferences)
4. **Live dashboard** — recommendations update every 5 s as participants submit
5. **Finalize** — organiser locks preferences and opens voting
6. **Vote** — participants rank recommendations; Borda count determines the winner

## Architecture

```
Browser → Thymeleaf → HTMX → Controllers → Services
       → RecommendationEngine (pure Java, no Spring)
       → Repository interfaces → JPA implementations → PostgreSQL
       → PlaceProvider (StaticJsonPlaceProvider, Bangalore data)
       → TravelProvider (DummyTravelProvider, Haversine + mode speed)
```

The `RecommendationEngine` has zero Spring/JPA dependencies and can be unit-tested independently.

## Switching to Supabase

Update `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://db.xxxx.supabase.co:5432/postgres
spring.datasource.username=postgres
spring.datasource.password=YOUR_SUPABASE_PASSWORD
```

## Future: Google Places / Maps

Create `GooglePlacesProvider implements PlaceProvider` and `GoogleMapsProvider implements TravelProvider`, then swap the `@Primary` beans in `ProviderConfig`.
