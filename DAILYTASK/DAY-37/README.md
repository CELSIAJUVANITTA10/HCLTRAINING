# Day 37 — Structured Logging (Books API)

A runnable Spring Boot 3 / Java 17 Books REST API demonstrating structured JSON logs, correlation IDs, rolling log files, email masking, and Actuator health/metrics.

## Requirements
- Java 17+
- Maven 3.6+
- Internet access on the first build so Maven can download dependencies

## Run the application

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## REST API

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/books` | List all books |
| GET | `/api/books/{id}` | Get one book |
| POST | `/api/books` | Create a book |
| PUT | `/api/books/{id}` | Update a book |
| DELETE | `/api/books/{id}` | Delete a book |

Example request:

```bash
curl -i -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -H "X-Correlation-ID: demo-trace-001" \
  -d '{"title":"Spring in Action","author":"Craig Walls","ownerEmail":"alex.jordan@example.com"}'
```

The response includes the `X-Correlation-ID` response header. If a safe ID is supplied in the request, it is reused. Otherwise, the filter creates a UUID. The ID is stored in SLF4J MDC for the duration of the request and removed in a `finally` block to prevent thread reuse leakage.

## Structured logging

- `src/main/resources/logback-spring.xml` registers the custom `jsonLog` converter.
- Each log event is emitted as a JSON object with timestamp, level, logger, thread, correlation ID, and message.
- The `EmailMasker` masks email addresses in every formatted log message before JSON serialization.
- Logs are written to the console and `logs/books-api.json`.
- The rolling file appender rolls by date and size (10 MB), retains 14 days, and caps archived logs at 200 MB.

Example JSON log line (email masked):

```json
{"timestamp":"2026-12-31T05:30:00Z","level":"INFO","logger":"com.example.books.controller.BookController","thread":"http-nio-8080-exec-1","correlationId":"demo-trace-001","message":"Creating book title='Spring in Action' ownerEmail=a********@example.com"}
```

## Actuator endpoints

| Endpoint | Purpose |
|---|---|
| `/actuator/health` | Overall health and component details |
| `/actuator/health/booksCatalog` | Custom Books Catalog health indicator |
| `/actuator/metrics` | Available Micrometer metrics |
| `/actuator/metrics/books.api.requests` | Request counter, grouped by operation |
| `/actuator/prometheus` | Prometheus scrape format |
| `/actuator/info` | Application metadata |

The custom `BooksCatalogHealthIndicator` reports `UP`, storage type, and current book count. The sample uses in-memory storage, so data resets when the app restarts.

## Tests

```bash
mvn test
```

Tests cover email masking and correlation-ID filter behavior.

## Notes
- This is a learning/demo project, not production-ready storage or identity management.
- The API intentionally returns the owner email as part of the book response for demonstration. It is masked in logs, not in API response data.
- Do not log raw request bodies or credentials. Extend masking rules if additional personal data is introduced.
- If you deploy behind a reverse proxy, configure trusted-proxy behavior before accepting externally supplied correlation IDs.
