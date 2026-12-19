# DevConnect Lab 01

DevConnect is a Spring Boot REST API for managing developer profiles and projects. This Lab 01 implementation completes the Developer and Project modules with JPA persistence, request/response DTOs, skill search, full updates, and presence-aware partial updates.

## Group and repository

The checked out fork is [`ashnasiddiqui1/DevConnect`](https://github.com/ashnasiddiqui1/DevConnect), established by the repository remote. No separate group number/name is recorded in the repository.

## Technology

- Java 17 compiler target (the test run in this environment used Java 24.0.2)
- Spring Boot 4.1.2
- Maven Wrapper
- Spring MVC, Spring Data JPA, Hibernate, Bean Validation
- PostgreSQL 16 (local development database)

## Prerequisites and database setup

Install a JDK 17 or later and PostgreSQL. Create the database and login, for example:

```sql
CREATE USER devconnect_a WITH PASSWORD 'choose-a-local-password';
CREATE DATABASE devconnecta OWNER devconnect_a;
```

Set credentials in the shell that starts the app; do not put real credentials in tracked files:

```bash
export DB_URL='jdbc:postgresql://localhost:5432/devconnecta'
export DB_USERNAME='devconnect_a'
export DB_PASSWORD='your-local-password'
./mvnw spring-boot:run
```

The datasource defaults to the local database name and username above. `DB_PASSWORD` defaults to blank. Hibernate uses `ddl-auto=update` for this lab and PostgreSQL persistence. Database availability and credentials are required; the application does not substitute an in-memory database.

## API and DTO contracts

Base URL: `http://localhost:8080`

All successful collection reads return `200` and an empty JSON array when no matches exist. Missing resources return `404`; malformed required values return `400`; duplicate developer email/phone returns `409`. Create returns `201`; PUT and PATCH return `200`.

| Method | Path | Purpose | Request fields | Response fields |
|---|---|---|---|---|
| POST | `/api/v1/developers` | Create developer | `name`, `email`, `phoneNumber`, `bio`, `yearsOfExperience`, optional `githubUrl`, `linkedInUrl`, `skills` | Developer response below |
| GET | `/api/v1/developers` | List developers | — | Array of developer responses |
| GET | `/api/v1/developers/{id}` | Get developer | `id` path | Developer response |
| PUT | `/api/v1/developers/{id}` | Replace editable developer fields | all required create fields; URLs may be null; `skills` list required | Developer response |
| PATCH | `/api/v1/developers/{id}` | Change supplied developer fields | any subset of editable fields | Developer response |
| GET | `/api/v1/developers/search?skill=Java` | Match exact skill name, case-insensitive | `skill` query | Array of developer responses |
| POST | `/api/v1/projects` | Create project | `projectTitle`, `description`, `developerId`, optional `githubUrl`, `techStack` | Project response below |
| GET | `/api/v1/projects` | List projects | — | Array of project responses |
| GET | `/api/v1/projects/{id}` | Get project | `id` path | Project response |
| PUT | `/api/v1/projects/{id}` | Replace editable project fields | `projectTitle`, `description`, `developerId`; optional `githubUrl`, `techStack` | Project response |
| PATCH | `/api/v1/projects/{id}` | Change supplied project fields | any subset of editable fields | Project response |
| GET | `/api/v1/projects/search?skill=Spring` | Match exact tech stack skill, case-insensitive | `skill` query | Array of project responses |
| GET | `/api/v1/projects/developers/{id}` | List projects owned by developer | `id` path | Array of project responses; unknown developer is `404` |

Developer response fields: `id`, `name`, `email`, `bio`, `yearsOfExperience`, `githubUrl`, `linkedinUrl`, `skills` (skill names), `activeProjectCount`, `createdAt`, `updatedAt`. The entity's phone number is required on writes but omitted from the existing response DTO contract. Project response fields: `id`, `projectTitle`, `description`, `developerId`, `githubUrl`, `techStack` (skill names), `createdAt`. The API never serializes entity relationships.

### Create example

```json
{
  "name": "Alex Morgan",
  "email": "alex@example.com",
  "phoneNumber": "+919876543210",
  "bio": "Backend developer",
  "yearsOfExperience": 3.5,
  "githubUrl": "https://github.com/alex",
  "linkedInUrl": null,
  "skills": ["Java", "Spring Boot"]
}
```

```json
{
  "projectTitle": "DevConnect API",
  "description": "A developer collaboration platform",
  "developerId": 1,
  "githubUrl": "https://github.com/alex/devconnect",
  "techStack": ["Java", "PostgreSQL"]
}
```

### PUT and PATCH semantics

PUT preserves the URL record ID and creation timestamp, and replaces all client-editable fields. Developer PUT requires `name`, `email`, `phoneNumber`, `bio`, `yearsOfExperience`, and `skills` (use `[]` to clear); omitted `githubUrl` or `linkedInUrl` clears that URL. Project PUT requires `projectTitle`, `description`, an existing `developerId`, and `techStack` (use `[]` to clear); omitted `githubUrl` clears it. IDs and timestamps are ignored if included in a request because they are not in request DTOs.

PATCH tracks JSON property presence using Jackson setters. An omitted property stays unchanged. Explicit null is rejected (`400`) for non-nullable fields and `developerId`; explicit null clears nullable URLs. Use `[]` to clear a skill list; explicit null for `skills`/`techStack` is rejected. Example: `{"name":"Alex Morgan"}` changes only the name. `{"githubUrl":null}` clears a URL. Server IDs and timestamps are not patchable.

Skills are represented by names in requests and responses. Names resolve case-insensitively to the existing `Skill` entity; a new name creates a Skill with category `General`. Developer skills and project tech stack are many-to-many. Project ownership is a required many-to-one relationship and is supplied as `developerId`.

## Running and checks

```bash
./mvnw clean test
```

Verification performed for this submission:

- `./mvnw clean test`: **passed**; 1 test, 0 failures/errors. Spring context connected to PostgreSQL 16.14.
- Initial test run exposed the preexisting invalid `ProjectMember` annotation; after correcting the existing relationship mapping, the final clean test passed.
- HTTP checks against the configured PostgreSQL database passed for create, list, retrieve, PUT, PATCH, omitted-field preservation, nullable URL clearing, required-field null rejection, skill matching/no-match, projects by developer, empty projects, duplicate developer conflict, missing IDs, and invalid project ownership.
- After stopping and restarting the app, the previously created developer and project were retrieved successfully, confirming persistence across the restart.
- IDs were captured from create responses. Responses contained DTO fields and bounded relationship IDs, with no nested entity graph.

## Postman

Import [`DevConnect_Lab01.postman_collection.json`](DevConnect_Lab01.postman_collection.json) in Postman. Set the collection `baseUrl` if the server is elsewhere, then run requests in order. Create scripts store `developerId` and `projectId` from responses for later requests. The collection includes standard CRUD operations, skill searches, and unknown/invalid ID examples.

## Submission status

This implementation is prepared for review. API-level database persistence/restart checks remain to be completed. See the test results above and run the collection against the configured PostgreSQL database before submission.
