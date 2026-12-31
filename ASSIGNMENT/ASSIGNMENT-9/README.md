# Assignment 9 — Logging and Monitoring

## 1. SLF4J Log Levels
- **Startup (`INFO`)**: `Assignment9Application.onStartup()` logs `INFO` when the application is ready.
- **Validation Failure (`WARN`)**: `FeeController.calculate()` logs `WARN` when `amount <= 0` (client input issue, not a server crash).
- **Service Failure (`ERROR`)**: `FeeController.calculate()` logs `ERROR` when an unexpected/limit-exceeding server condition occurs.

## 2. Correlation Identifier
- `CorrelationIdFilter` (`OncePerRequestFilter`) reads `X-Correlation-Id` (or generates a UUID), stores it in SLF4J `MDC` (`correlationId`), and echoes it in the response header.
- `logback-spring.xml` includes `[%X{correlationId:-none}]` in every log line.

## 3. Sensitive Data Review
- Passwords, JWT tokens, and raw personal emails are never logged.
- `LogMasker.maskEmail(...)` masks email local parts (e.g., `parent@example.com` -> `p***@example.com`).

## 4. Production Monitoring Checklist
- **Availability**:
  - Poll `/actuator/health` (readiness/liveness probes) and alert on non-`200` or `DOWN` status.
  - Monitor database connectivity and external dependency health checks.
- **Latency**:
  - Track p50 / p95 / p99 HTTP request duration (`http.server.requests` via `/actuator/metrics`).
  - Alert when p95 latency exceeds SLA (e.g., > 500 ms).
- **Errors**:
  - Track 4xx (validation/auth) and 5xx (server error) rates.
  - Alert on spikes in `5xx` responses or `ERROR` log volume.
- **Resource Use**:
  - Monitor JVM heap/non-heap memory (`jvm.memory.used`), GC pause time, CPU usage (`system.cpu.usage`), HikariCP connection pool saturation, and disk space for rolling logs.
