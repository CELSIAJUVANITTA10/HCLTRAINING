# Assignment 6 — Spring Core, Spring Boot, and REST

A layered Spring Boot REST API for managing student records.

## Requirements
- Java 17+
- Maven 3.6+
- Internet access on the first run so Maven can download dependencies

## Run the project
From this folder, run:

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## API documentation
- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs
- H2 database console: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:studentdb`
  - Username: `sa`
  - Password: leave blank

## Endpoints

Base URL: `/api/students`

| Method | Endpoint | Purpose | Success |
|---|---|---|---|
| GET | `/api/students` | List all students | 200 OK |
| GET | `/api/students/{id}` | Get one student | 200 OK |
| POST | `/api/students` | Create a student | 201 Created + Location |
| PUT | `/api/students/{id}` | Replace all editable fields | 200 OK |
| PATCH | `/api/students/{id}` | Update supplied fields only | 200 OK |
| DELETE | `/api/students/{id}` | Delete a student | 204 No Content |

### Create / PUT request body
```json
{
  "name": "Arun Kumar",
  "email": "arun@example.com",
  "department": "CSE",
  "age": 21
}
```

### PATCH request body
Send only the fields to change:
```json
{
  "department": "IT"
}
```

### Example response
```json
{
  "id": 1,
  "name": "Arun Kumar",
  "email": "arun@example.com",
  "department": "CSE",
  "age": 21
}
```

## Validation rules
- `name`: required, maximum 100 characters
- `email`: required, valid email format, maximum 150 characters
- `department`: required, maximum 60 characters
- `age`: required, between 16 and 100
- PATCH validates only supplied values; omitted values remain unchanged.
- Email addresses must be unique.

## Centralized error response
Invalid input returns HTTP 400. Example:
```json
{
  "timestamp": "2026-12-17T10:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "details": {
    "email": "Email must be valid"
  }
}
```
Other handled statuses: 404 for missing students and 409 for duplicate email.

## Architecture explanation

```text
HTTP Client / Postman / Swagger
             |
             v
       Controller
             |
             v
         Service
             |
             v
        Repository
             |
             v
       H2 Database

DTOs carry request/response data.
Entity represents the database table.
@RestControllerAdvice handles errors centrally.
```

- **Controller:** Defines REST routes, accepts HTTP requests, applies `@Valid`, and returns HTTP responses.
- **Service:** Contains business logic, checks duplicate email, and performs create/read/update/delete operations.
- **Repository:** Uses Spring Data JPA to communicate with the database.
- **Entity:** Maps the `Student` Java class to the `students` database table.
- **DTO:** Separates API payloads from the persistence entity. `StudentRequest` is used for create/PUT, `StudentPatchRequest` for partial updates, and `StudentResponse` for output.
- **Exception handler:** `@RestControllerAdvice` produces consistent error responses for the whole API.
- **OpenAPI:** Springdoc generates endpoint documentation and Swagger UI.

## Endpoint testing evidence

1. Run the application.
2. Open Swagger UI at `http://localhost:8080/swagger-ui.html`.
3. Execute POST with the sample request. Confirm status `201` and the `Location` response header.
4. Execute GET all and GET by ID. Confirm the created record is returned.
5. Execute PUT with all fields and PATCH with only one field. Confirm the record changes as expected.
6. Execute DELETE. Confirm status `204`.
7. Repeat GET by the deleted ID. Confirm status `404`.
8. Try an invalid email or age below 16. Confirm status `400` and field-level validation details.
9. Try creating two students with the same email. Confirm status `409`.

A Postman collection is included in `postman/Student-API.postman_collection.json`. Import it into Postman and use `baseUrl = http://localhost:8080`.

**Evidence note:** This project includes a Postman collection and repeatable test steps. Capture your own screenshots from Swagger UI/Postman after running the application; screenshots are environment-specific and are not fabricated in this submission.

## Run tests
```bash
mvn test
```
