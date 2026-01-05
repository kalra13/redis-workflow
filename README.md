# Redis Workflow Demo (Spring Boot + Redis Cache)

This project demonstrates how to integrate Redis with Spring Boot using Spring's caching abstraction. It exposes a small REST API to fetch and update a list of integer "legs" for a given `wellGuid`, showcasing cache hits, cache updates, and TTL expiration.

Reference documentation for Spring Data Redis cache:
- https://docs.spring.io/spring-data/redis/reference/redis/redis-cache.html

## What this demo includes
- Spring Boot application with Redis-backed cache (`@Cacheable`, `@CachePut`).
- Redis cache configuration with TTL and JSON serialization.
- MySQL database for persistence (auto-created schema for demo).
- Multi-stage Dockerfile and `docker-compose.yaml` to run the entire stack with a single command.

## Prerequisites
- Docker and Docker Compose
- Optionally: JDK 21 and Gradle (if running locally without Docker)

## Quick start (recommended)
Run the whole stack (app + Redis + MySQL) using Docker Compose:


```bash
docker compose up --build
```

This will:
- Build the Spring Boot app JAR via the multi-stage Dockerfile
- Start MySQL (port 3306), Redis (port 6379), and the app (port 8080)

Environment variables (in `docker-compose.yaml`) are already wired to the app:
- `REDIS_HOST=redis`
- `REDIS_PORT=6379`
- `DB_URL=jdbc:mysql://mysql:3306/db`
- `DB_USER=root`
- `DB_PASSWORD=root`

## API endpoints

- `GET /get?a={wellGuid}`
  - Returns the list of legs for the given well GUID
  - First call loads from DB and caches the result in Redis; subsequent calls are served from cache until TTL expires

- `GET /update?a={wellGuid}`
  - Simulates updating the legs list for the given well GUID
  - Persists to DB and refreshes the Redis cache entry

### Try it out

In a separate terminal after `docker compose up` is running:

```bash
# First read (DB hit, then cached)
curl "http://localhost:8080/get?a=well-1"

# Read again (should be served from Redis cache)
curl "http://localhost:8080/get?a=well-1"

# Update (persists in DB and refreshes cache)
curl "http://localhost:8080/update?a=well-1"

# Read again (returns updated list from cache)
curl "http://localhost:8080/get?a=well-1"
```

Look at the application logs; you should see a DB access log on the first `get`, and then cache hits after that. The TTL is configured in the cache config; when it expires, the next `get` will hit the DB again and refresh the cache.

## Run locally without Docker (optional)

1) Start Redis and MySQL yourself (or use local Docker containers) and ensure they are reachable with these defaults (or set environment variables accordingly):

- `REDIS_HOST=localhost`
- `REDIS_PORT=6379`
- `DB_URL=jdbc:mysql://localhost:3306/db?createDatabaseIfNotExist=true`
- `DB_USER=root`
- `DB_PASSWORD=root` (or `DB_PW`)

2) Build and run the app:

```bash
./gradlew bootRun
```

## Generate Javadocs

```bash
./gradlew javadoc
open build/docs/javadoc/index.html
```

## Project layout highlights
- `RedisCacheConfig` – configures Spring Cache with Redis (TTL, serialization, cache names)
- `RedisConfig` – creates the `RedisConnectionFactory` using Lettuce
- `LegService` – business layer demonstrating `@Cacheable` and `@CachePut`
- `LegController` – simple REST endpoints to exercise the cache
- `DatabaseConfiguration` – MySQL datasource and demo schema settings

## Troubleshooting
- If the app fails to connect to Redis/MySQL, verify the environment variables and container health.
- If ports are already in use, change the published ports in `docker-compose.yaml`.
- Clear Redis cache during development by restarting the Redis container.

## References
- Spring Data Redis Cache: https://docs.spring.io/spring-data/redis/reference/redis/redis-cache.html
