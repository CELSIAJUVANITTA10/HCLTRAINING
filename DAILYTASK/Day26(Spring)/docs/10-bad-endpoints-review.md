# Review: 10 Badly Designed Endpoints and RESTful Fixes

The examples below are intentionally poor designs. The corrected endpoints use resource-oriented URLs and HTTP methods that communicate the operation.

| # | Bad endpoint | What's wrong? | Correct design |
|---|---|---|---|
| 1 | `GET /deleteBook?id=5` | GET must be safe and must not delete data. Verb-based URL. | `DELETE /api/v1/books/5` |
| 2 | `GET /getAllBooks` | Uses an action in the URL; GET already means retrieve. | `GET /api/v1/books` |
| 3 | `POST /createBook` | Verb-based URL; resource name should identify what is created. | `POST /api/v1/books` |
| 4 | `GET /updateBook?id=5&title=Java` | GET changes state; update data in query string; unsafe for caching/logging. | `PATCH /api/v1/books/5` with JSON body |
| 5 | `POST /books/5/delete` | Delete is already represented by the HTTP method. | `DELETE /api/v1/books/5` |
| 6 | `POST /borrowBook?studentId=101&copyId=12` | Action name in path and important input placed in query parameters. | `POST /api/v1/loans` with `studentId` and `copyId` in JSON |
| 7 | `GET /returnBook?loanId=9001` | GET is being used for a state-changing return operation. | `POST /api/v1/loans/9001/return` |
| 8 | `POST /books/5/getCopies` | Action-style nested path; retrieval should be GET on a collection resource. | `GET /api/v1/books/5/copies` |
| 9 | `POST /students/101/books/5/reserveNow` | Verb suffix is unnecessary; reservation itself is a resource. | `POST /api/v1/reservations` with `studentId` and `bookId` |
| 10 | `GET /book?id=5` | Singular, generic endpoint with identifier hidden in query; less consistent resource addressing. | `GET /api/v1/books/5` |

## Detailed critique

### 1. `GET /deleteBook?id=5`
**Problem:** GET requests may be cached, prefetched, or repeated by clients. Deleting through GET can cause accidental data loss.

**Fix:** `DELETE /api/v1/books/5`

**Expected responses:** `204 No Content` when deleted; `404 Not Found` if the book does not exist; `409 Conflict` if active loans prevent deletion.

### 2. `GET /getAllBooks`
**Problem:** `get` is redundant because GET already expresses retrieval. “All” also becomes misleading when the catalogue grows.

**Fix:** `GET /api/v1/books?page=0&size=20`

**Expected response:** `200 OK` with a paginated list.

### 3. `POST /createBook`
**Problem:** The URL describes an action rather than the resource collection.

**Fix:** `POST /api/v1/books` with book details in the request body.

**Expected responses:** `201 Created` and a `Location` header; `400 Bad Request` for invalid fields; `409 Conflict` for a duplicate ISBN.

### 4. `GET /updateBook?id=5&title=Java`
**Problem:** GET must not update state. Query strings are also a poor place for larger or sensitive update payloads.

**Fix:** `PATCH /api/v1/books/5`

```json
{
  "title": "Java: The Complete Reference"
}
```

**Expected responses:** `200 OK`; `400 Bad Request` for invalid data; `404 Not Found` for an unknown book.

### 5. `POST /books/5/delete`
**Problem:** The action is encoded in the URL even though HTTP has a DELETE method.

**Fix:** `DELETE /api/v1/books/5`

**Expected responses:** `204 No Content`; `404 Not Found`; `409 Conflict` if deletion is not allowed.

### 6. `POST /borrowBook?studentId=101&copyId=12`
**Problem:** The action-oriented path is inconsistent, and the request's business data is encoded in the URL.

**Fix:** `POST /api/v1/loans`

```json
{
  "studentId": 101,
  "copyId": 12
}
```

**Expected responses:** `201 Created`; `404 Not Found` for unknown student/copy; `409 Conflict` if the copy is already borrowed or the student is not eligible.

### 7. `GET /returnBook?loanId=9001`
**Problem:** Returning a book changes loan and copy state. GET must not perform this mutation.

**Fix:** `POST /api/v1/loans/9001/return`

**Expected responses:** `200 OK`; `404 Not Found`; `409 Conflict` if the loan is already returned or cannot be returned.

### 8. `POST /books/5/getCopies`
**Problem:** This is a read operation, but POST is used and the path contains an action verb.

**Fix:** `GET /api/v1/books/5/copies`

**Expected responses:** `200 OK` with the copies; `404 Not Found` if the parent book does not exist.

### 9. `POST /students/101/books/5/reserveNow`
**Problem:** `reserveNow` is an unnecessary verb phrase. The reservation should be modelled as its own resource.

**Fix:** `POST /api/v1/reservations`

```json
{
  "studentId": 101,
  "bookId": 5
}
```

**Expected responses:** `201 Created`; `404 Not Found`; `409 Conflict` for a duplicate active reservation or a reservation rule conflict.

### 10. `GET /book?id=5`
**Problem:** A singular generic path and query-string identifier make the resource URL inconsistent with collection and item conventions.

**Fix:** `GET /api/v1/books/5`

**Expected responses:** `200 OK`; `404 Not Found`.

## Final principles to remember

1. Use plural nouns for resource collections: `/books`, `/students`, `/loans`.
2. Use the HTTP method to express the operation: GET, POST, PUT, PATCH, DELETE.
3. Never use GET for create, update, delete, borrow, return, or reserve operations.
4. Put an individual resource ID in the path: `/books/5`.
5. Put filtering, sorting, and pagination in query parameters.
6. Put create/update payloads in a JSON request body.
7. Return meaningful HTTP status codes and consistent error bodies.
8. Model important business transactions as resources (`/loans`, `/reservations`) or clearly named action subresources when appropriate (`/loans/{id}/return`).
