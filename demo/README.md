# Interview Management API

This is a small Spring Boot practice project for managing interview records.

The project is currently focused on learning basic backend layering in a Java web application:
Controller, Service, Mapper, Entity, DTO, and VO.

## Features

- List all interview records
- Get one interview record by ID
- Create a new interview record
- Use an in-memory list as temporary data storage
- Return REST API responses as JSON

## Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Maven
- JUnit / Spring Boot Test

## Project Structure

```text
src/main/java/com/example/demo
├── DemoApplication.java
├── controller
│   └── InterviewController.java
├── DTO
│   └── InterviewCreateResponse.java
├── entity
│   └── Interview.java
├── mapper
│   └── InterviewMapper.java
├── service
│   ├── InterviewService.java
│   └── impl
│       └── InterviewServiceImpl.java
└── vo
    └── InterviewResponse.java
```

## API Endpoints

### Get all interviews

```http
GET /interviews
```

Example response:

```json
[
  {
    "id": 1,
    "companyId": 1,
    "interviewRound": "First Round",
    "interviewDate": "2026-07-10 10:00",
    "interviewType": "Online",
    "result": "Pending",
    "note": "Review Java basics"
  }
]
```

### Get interview by ID

```http
GET /interviews/{id}
```

Example:

```http
GET /interviews/1
```

### Create interview

```http
POST /interviews
Content-Type: application/json
```

Example request:

```json
{
  "companyId": 4,
  "interviewRound": "First Round",
  "interviewDate": "2026-07-20 13:00",
  "interviewType": "Online",
  "note": "Review Spring Boot basics"
}
```

Example response:

```json
{
  "id": 4,
  "companyId": 4,
  "interviewRound": "First Round",
  "interviewDate": "2026-07-20 13:00",
  "interviewType": "Online",
  "result": "Pending",
  "note": "Review Spring Boot basics"
}
```

## How to Run

Run tests:

```bash
./mvnw test
```

Start the application:

```bash
./mvnw spring-boot:run
```

The application runs on:

```text
http://localhost:8080
```

## Example curl Commands

Get all interviews:

```bash
curl http://localhost:8080/interviews
```

Get one interview:

```bash
curl http://localhost:8080/interviews/1
```

Create an interview:

```bash
curl -X POST http://localhost:8080/interviews \
  -H "Content-Type: application/json" \
  -d '{
    "companyId": 4,
    "interviewRound": "First Round",
    "interviewDate": "2026-07-20 13:00",
    "interviewType": "Online",
    "note": "Review Spring Boot basics"
  }'
```

## Current Learning Points

- How to create REST APIs with `@RestController`
- How to map HTTP requests with `@GetMapping` and `@PostMapping`
- How to receive JSON request bodies with `@RequestBody`
- How to read path parameters with `@PathVariable`
- How to split responsibilities between Controller, Service, and Mapper
- How to use DTO and VO objects to separate request and response models

## Future Improvements

- Add update and delete APIs
- Replace in-memory storage with a real database
- Add request validation
- Add global exception handling
- Add Swagger / OpenAPI documentation
- Add more unit tests and API tests
- Improve naming, package structure, and error responses
