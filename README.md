# personal-web-site-back

Backend for the agent landing pages (`/agents/*`): collects lead requests from the
"Reserve your founding spot" form and stores them in PostgreSQL.

Spring Boot 4.2 · Java 21 · Spring MVC · JPA/Hibernate · Flyway · PostgreSQL

## Run locally

```bash
docker compose up -d        # PostgreSQL on localhost:5432, db/user/password: landing
./mvnw spring-boot:run      # http://localhost:8080
```

Settings (environment variables, defaults in `application.yml`):

| Variable | Default |
|---|---|
| `DB_URL` | `jdbc:postgresql://localhost:5432/landing` |
| `DB_USER` / `DB_PASSWORD` | `landing` / `landing` |
| `PORT` | `8080` |
| `CORS_ORIGINS` | `http://localhost:5050,http://localhost:5174` |

## API

`POST /api/leads` → `201 {"id": "...", "createdAt": "..."}`

```json
{
  "name": "Sarah Mitchell",
  "email": "sarah@example.com",
  "market": "Miami, FL",
  "currentTool": "Zillow links",
  "variant": "keyfolio",
  "pagePath": "/agents",
  "referrer": "https://instagram.com/",
  "utmSource": "instagram",
  "utmMedium": "bio",
  "utmCampaign": "launch",
  "website": ""
}
```

`name`, `email`, `market`, `variant` are required. `website` is a hidden honeypot field:
when it is filled in, the request gets a normal `201` but nothing is saved.
Invalid input returns `400` as `application/problem+json`.

`GET /actuator/health` — health check.

## Code layout

```
controller/        public API interfaces (mappings live here)
controller/impl/   package-private @RestController classes, thin
service/           public service interfaces
service/impl/      package-private implementations, repositories and mappers
model/             JPA entities
dto/               request/response records
config/            Spring configuration
```

Only interfaces, entities and DTOs are public. Implementations are package-private,
so other packages can depend on `service.LeadService` but not on its implementation
or on the repository. Schema changes go through Flyway migrations in
`src/main/resources/db/migration`; Hibernate only validates the schema.
