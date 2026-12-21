# Assignment 7 — Spring Security and JWT

## Question
1. Draw and explain the login-to-protected-request flow for a token-based application.
2. Configure one public endpoint and at least two protected endpoints.
3. Implement role-based authorization for two roles, such as `ADMIN` and `STUDENT`.
4. Explain token expiry, signature validation, and refresh-token risks.
5. Review a sample security configuration and list at least five possible weaknesses or missing controls.

---

## 1. Login-to-Protected-Request Flow
```mermaid
sequenceDiagram
    participant Client
    participant Auth as AuthController (/api/auth/login)
    participant AuthMgr as AuthenticationManager (BCrypt)
    participant JwtSvc as JwtService
    participant Filter as JwtAuthenticationFilter
    participant API as Protected Endpoint

    Client->>Auth: POST /api/auth/login (username, password)
    Auth->>AuthMgr: authenticate()
    AuthMgr-->>Auth: Valid UserDetails + Role
    Auth->>JwtSvc: generateToken(username, role)
    JwtSvc-->>Client: 200 OK { token, tokenType: "Bearer" }

    Client->>Filter: GET /api/admin/dashboard (Authorization: Bearer <token>)
    Filter->>JwtSvc: extractUsername & verify signature/expiry
    JwtSvc-->>Filter: Valid Claims
    Filter->>API: SecurityContext populated -> RBAC check (.hasRole("ADMIN"))
    API-->>Client: 200 OK (or 401 if invalid/missing, 403 if wrong role)
```

---

## 2. Endpoints & RBAC Implemented
- **Public:** `GET /api/public/health`, `POST /api/auth/login`
- **Protected (`STUDENT` or `ADMIN`):** `GET /api/student/profile`
- **Protected (`ADMIN` only):** `GET /api/admin/dashboard`

---

## 3. Token Expiry, Signature Validation & Refresh-Token Risks
- **Token Expiry (`exp` claim):** Short-lived access tokens (e.g., 15–60 minutes) limit the damage window if a token is leaked, because `JwtService` rejects any token whose `exp` timestamp is in the past.
- **Signature Validation:** The server signs `header.payload` with a secret key (`HMAC-SHA`). Any tampering with the payload (e.g., changing `role` from `STUDENT` to `ADMIN`) invalidates the signature and fails verification.
- **Refresh-Token Risks:** Refresh tokens have long lifetimes; if stolen (e.g., via XSS in `localStorage`), an attacker can mint new access tokens indefinitely. Mitigate with `HttpOnly; Secure; SameSite` cookies, refresh-token rotation, and server-side revocation lists.

---

## 4. Sample Security Configuration Review (5+ Weaknesses)
1. **Hardcoded JWT Secret:** Storing secrets in `application.properties` or Java code leaks signing keys in Git; use environment variables (`${JWT_SECRET}`).
2. **Plain-Text Passwords (`NoOpPasswordEncoder`):** Never store or compare raw passwords; always use `BCryptPasswordEncoder`.
3. **Missing `SessionCreationPolicy.STATELESS`:** Stateful sessions undermine token-based scaling and can re-introduce session fixation/CSRF risks.
4. **Overly Broad `permitAll()` or Missing `anyRequest().authenticated()`:** Leaving endpoints unguarded by default exposes internal APIs.
5. **Missing `401` / `403` Handlers:** Default error pages leak stack traces or return `302` login redirects instead of clean JSON `401`/`403` responses.
6. **Wildcard CORS (`*`) with Credentials:** Allowing arbitrary origins in production enables cross-origin token abuse.

---

## Run & Test
```powershell
mvn -f "Assignment7/pom.xml" clean test
```
