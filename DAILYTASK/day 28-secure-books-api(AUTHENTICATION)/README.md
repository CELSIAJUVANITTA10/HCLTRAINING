# Day 30 — Secure Books API

Java 17 + Spring Boot + Spring Security + Spring Data JPA + H2.

## What is implemented

- Database-backed users in the `app_users` table.
- Passwords are encoded with BCrypt; plaintext passwords are never stored.
- Two roles: `USER` and `ADMIN`.
- HTTP Basic authentication for this training exercise.
- URL authorization rules in `ApiSecurityConfig`.
- Method-level authorization using `@PreAuthorize` and `@EnableMethodSecurity`.
- Custom JSON responses for HTTP 401 (unauthenticated) and 403 (authenticated but forbidden).
- Existing Books CRUD/search API retained. Books are held in memory; user accounts are stored in the H2 file database.

## Demo accounts

| Username | Password | Role |
|---|---|---|
| user | User@123 | USER |
| admin | Admin@123 | ADMIN |

These are local training credentials only. Change/remove them before deploying anywhere.

## Run

```bash
mvn clean test
mvn spring-boot:run
```

Application: `http://localhost:8080`

H2 console: `http://localhost:8080/h2-console`

JDBC URL: `jdbc:h2:file:./data/booksdb`  
Username: `sa`  
Password: (empty)

## API access matrix

| API | USER | ADMIN | Anonymous |
|---|---:|---:|---:|
| `GET /api/books` and `GET /api/books/{id}` | 200 | 200 | 401 |
| `GET /api/books/search?keyword=java` | 200 | 200 | 401 |
| `POST /api/books` | 403 | 201 | 401 |
| `PUT/PATCH/DELETE /api/books/{id}` | 403 | permitted | 401 |
| `GET /api/user/profile` | 200 | 200 | 401 |
| `GET /api/admin/dashboard` | 403 | 200 | 401 |

## Test with curl

Read books as USER:

```bash
curl -u user:User@123 http://localhost:8080/api/books
```

Create a book as ADMIN:

```bash
curl -u admin:Admin@123 -H "Content-Type: application/json" -d "{\"title\":\"Spring Security\",\"author\":\"Demo Author\",\"genre\":\"Programming\"}" http://localhost:8080/api/books
```

Try creating as USER (expect 403 JSON):

```bash
curl -i -u user:User@123 -H "Content-Type: application/json" -d "{\"title\":\"Blocked\",\"author\":\"Demo\",\"genre\":\"Programming\"}" http://localhost:8080/api/books
```

Try without credentials (expect 401 JSON):

```bash
curl -i http://localhost:8080/api/books
```

## Important design notes

- `hasRole("ADMIN")` checks for the authority `ROLE_ADMIN`; Spring adds this prefix convention.
- URL rules protect requests at the HTTP boundary. `@PreAuthorize` protects selected methods as a second layer.
- A 401 means the caller has not authenticated. A 403 means authentication succeeded but the role is insufficient.
- CSRF is disabled because this demo uses stateless-style HTTP Basic API calls rather than browser form sessions. For cookie/session-based browser applications, reassess CSRF protection.
- The H2 database is file-backed so seeded accounts survive restarts. The books remain in-memory, matching the earlier Books API exercise.
