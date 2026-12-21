# Day 31 — JWT Authentication (Spring Boot)

## Goal
Implement `/auth/login`, `/auth/refresh`, and `/auth/logout`, a JWT request filter, five-minute access-token expiry, refresh-token rotation, and tampered-token rejection.

## Requirements
- Java 17+
- Maven 3.9+
- No external database required: this exercise uses H2 in-memory database.

## Run
```powershell
.\mvnw.cmd spring-boot:run
```
If Maven Wrapper is not present in your IDE, use:
```powershell
mvn spring-boot:run
```

## Demo accounts
| Username | Password | Role |
|---|---|---|
| user | user123 | USER |
| admin | admin123 | ADMIN |

Passwords are stored using BCrypt, not as plain text.

## API flow

### 1. Login
`POST http://localhost:8080/auth/login`
```json
{"username":"user","password":"user123"}
```
Response contains `accessToken`, `refreshToken`, and `expiresIn: 300`.

### 2. Call a protected endpoint
`GET http://localhost:8080/api/me`
Header:
`Authorization: Bearer <accessToken>`

### 3. Refresh
`POST http://localhost:8080/auth/refresh`
```json
{"refreshToken":"<refreshToken from login>"}
```
A new access token and a new refresh token are returned. The old refresh token is revoked (rotation), so it cannot be reused.

### 4. Logout
`POST http://localhost:8080/auth/logout`
```json
{"refreshToken":"<current refreshToken>"}
```
The refresh token is revoked. A refresh attempt using it returns 401.

### 5. Role check
`GET /api/admin/ping` requires ADMIN. The `user` account receives 403; `admin` receives 200.

## Prove the requirements
Run:
```powershell
mvn test
```
`AuthFlowIntegrationTest` verifies:
1. Login returns tokens.
2. Refresh returns a different access token and rotates the refresh token.
3. The old refresh token is rejected.
4. A tampered access token receives HTTP 401.
5. Logout revokes the refresh token and prevents another refresh.

Access-token lifetime is configured as `300000` milliseconds (5 minutes) in `application.properties`. Refresh-token lifetime is 7 days.

## Security notes
- The JWT signature is verified before claims are trusted. Changing token contents/signature makes validation fail.
- JWT filter extends `OncePerRequestFilter` and sets the authenticated user in `SecurityContextHolder`.
- Access tokens are stateless and expire after five minutes. Logout revokes the refresh token; an already-issued access token remains valid until it expires. This is normal for a simple stateless JWT design.
- The development JWT secret in `application.properties` is only for local practice. Set a strong random `JWT_SECRET` environment variable in real deployments.
- H2 is used to keep the lab easy to run. For production, use a persistent database, HTTPS, secure client-side token storage, rate limiting, and hashed refresh-token storage.

## HTTP status expectations
| Scenario | Status |
|---|---:|
| Valid login | 200 |
| Wrong username/password | 401 |
| Valid refresh token | 200 |
| Expired/revoked/unknown refresh token | 401 |
| Missing or tampered access token on `/api/me` | 401 |
| USER calling `/api/admin/ping` | 403 |
