# School Library REST API Design

## 1. Scope and assumptions

This API supports a school library where students can search the catalogue, borrow and return physical book copies, view their loans, and where librarians manage books and copies.

**Base URL:** `/api/v1`  
**Content type:** `application/json`  
**Identifiers:** Numeric or UUID identifiers are acceptable; examples use numeric IDs.

### Main resources

| Resource | Purpose | Example |
|---|---|---|
| Books | Bibliographic information about a title | `books/5` |
| Book copies | Physical copies of a title | `books/5/copies/12` |
| Students | Library members | `students/101` |
| Loans | A borrowing transaction | `loans/9001` |
| Reservations | A student's request to reserve a title | `reservations/7001` |
| Categories | Book classification | `categories/3` |

A **book** is the title/edition in the catalogue. A **book copy** is an individual physical item that can be borrowed. This distinction prevents the API from treating one catalogue title as a single physical book.

## 2. Endpoint catalogue

### Books / catalogue

| Method | URL | Purpose | Success status |
|---|---|---|---|
| GET | `/books` | List/search books; supports `?q=java&categoryId=3&page=0&size=20` | 200 OK |
| GET | `/books/{bookId}` | Get one book | 200 OK |
| POST | `/books` | Create a book record (librarian) | 201 Created |
| PUT | `/books/{bookId}` | Replace the book record (librarian) | 200 OK |
| PATCH | `/books/{bookId}` | Partially update book fields (librarian) | 200 OK |
| DELETE | `/books/{bookId}` | Delete a book if business rules allow | 204 No Content |

Example create request:

```http
POST /api/v1/books
Content-Type: application/json
```

```json
{
  "title": "Effective Java",
  "author": "Joshua Bloch",
  "isbn": "9780134685991",
  "categoryId": 3,
  "publicationYear": 2018
}
```

Example response:

```http
HTTP/1.1 201 Created
Location: /api/v1/books/5
```

```json
{
  "id": 5,
  "title": "Effective Java",
  "author": "Joshua Bloch",
  "isbn": "9780134685991",
  "categoryId": 3,
  "publicationYear": 2018
}
```

### Physical book copies

| Method | URL | Purpose | Success status |
|---|---|---|---|
| GET | `/books/{bookId}/copies` | List physical copies of a title | 200 OK |
| POST | `/books/{bookId}/copies` | Add a physical copy (librarian) | 201 Created |
| GET | `/books/{bookId}/copies/{copyId}` | Get one copy | 200 OK |
| PATCH | `/books/{bookId}/copies/{copyId}` | Update copy condition/status (librarian) | 200 OK |

Example copy response:

```json
{
  "id": 12,
  "bookId": 5,
  "barcode": "LIB-00012",
  "status": "AVAILABLE"
}
```

Possible copy states: `AVAILABLE`, `ON_LOAN`, `LOST`, `DAMAGED`, `WITHDRAWN`.

### Students

| Method | URL | Purpose | Success status |
|---|---|---|---|
| GET | `/students/{studentId}` | Get student library profile (authorized staff or that student) | 200 OK |
| GET | `/students/{studentId}/loans` | List a student's loans | 200 OK |
| GET | `/students/{studentId}/reservations` | List a student's reservations | 200 OK |

Student creation and identity management may belong to the school's central student information system rather than the library API.

### Loans (borrowing and returning)

| Method | URL | Purpose | Success status |
|---|---|---|---|
| POST | `/loans` | Borrow a copy for a student | 201 Created |
| GET | `/loans/{loanId}` | Get a loan | 200 OK |
| GET | `/loans` | Search/list loans (librarian; paginated) | 200 OK |
| POST | `/loans/{loanId}/return` | Record return of a loan | 200 OK |
| POST | `/loans/{loanId}/renewals` | Request a renewal | 201 Created |

Borrow request:

```http
POST /api/v1/loans
```

```json
{
  "studentId": 101,
  "copyId": 12
}
```

Successful response:

```http
HTTP/1.1 201 Created
Location: /api/v1/loans/9001
```

```json
{
  "id": 9001,
  "studentId": 101,
  "copyId": 12,
  "borrowedAt": "2026-12-16T10:00:00Z",
  "dueAt": "2026-12-30T10:00:00Z",
  "returnedAt": null,
  "status": "ACTIVE"
}
```

Return request:

```http
POST /api/v1/loans/9001/return
```

The return operation is a state-changing business action, so `POST` to a clearly named action subresource is appropriate. The server records the return timestamp and changes the copy back to `AVAILABLE` when appropriate.

### Reservations

| Method | URL | Purpose | Success status |
|---|---|---|---|
| POST | `/reservations` | Reserve a book title | 201 Created |
| GET | `/reservations/{reservationId}` | Get reservation details | 200 OK |
| GET | `/students/{studentId}/reservations` | List student's reservations | 200 OK |
| DELETE | `/reservations/{reservationId}` | Cancel a pending reservation | 204 No Content |

Example reservation request:

```json
{
  "studentId": 101,
  "bookId": 5
}
```

## 3. HTTP methods – meaning

- **GET** – retrieve a resource; must not change server state.
- **POST** – create a resource or execute a non-idempotent business action.
- **PUT** – replace the complete representation of an existing resource; repeating the same request should have the same final effect.
- **PATCH** – partially update a resource.
- **DELETE** – remove a resource; repeating a successful delete should not create additional effects.

Use nouns in resource paths (`/books`, `/loans`) rather than verbs (`/getBooks`, `/deleteBook`). The HTTP method expresses the operation.

## 4. Status codes

| Status | Meaning | Library example |
|---|---|---|
| 200 OK | Request succeeded | Book details retrieved; loan returned |
| 201 Created | New resource created | Book, copy, loan, reservation created |
| 204 No Content | Successful operation with no response body | Reservation cancelled; book deleted |
| 400 Bad Request | Invalid syntax or validation failure | Missing `copyId`, invalid ISBN format |
| 401 Unauthorized | Authentication is missing or invalid | No valid login token |
| 403 Forbidden | Authenticated user lacks permission | Student tries to create a book |
| 404 Not Found | Resource does not exist | Unknown book or loan ID |
| 409 Conflict | Request conflicts with current state | Copy already on loan; duplicate ISBN |
| 422 Unprocessable Content | Optional choice for semantically invalid input | Renewal violates a business rule |
| 500 Internal Server Error | Unexpected server failure | Unhandled application error |

Use one consistent convention for business-rule failures. This design uses `409 Conflict` for state conflicts such as an unavailable copy, and `400 Bad Request` for malformed or invalid fields.

## 5. Error response format

Return a predictable error body:

```json
{
  "timestamp": "2026-12-16T10:15:30Z",
  "status": 409,
  "error": "Conflict",
  "message": "The selected book copy is already on loan.",
  "path": "/api/v1/loans"
}
```

Do not expose stack traces, SQL statements, passwords, tokens, or internal implementation details.

## 6. Query parameters, pagination, and filtering

For collection endpoints, use query parameters:

```http
GET /api/v1/books?q=java&categoryId=3&page=0&size=20&sort=title,asc
```

Recommended rules:
- Default page: `0`.
- Default page size: `20`.
- Maximum page size: `100`.
- Validate page and size; reject negative values.
- Return pagination metadata, for example `content`, `page`, `size`, `totalElements`, and `totalPages`.

## 7. Important design and reliability checks

1. **Authentication:** protect student-specific and librarian operations.
2. **Authorization:** students can access only their own loans/reservations; librarians have management permissions.
3. **Validation:** validate required fields, ISBN, IDs, and allowed state transitions.
4. **Concurrency:** borrowing must be atomic. Two students must not successfully borrow the same physical copy at the same time. Use a database transaction and suitable locking/conditional update.
5. **Duplicate requests:** consider an idempotency key for loan creation if clients may retry after a timeout.
6. **Data integrity:** do not delete a book that has active loans; archive/withdraw it instead.
7. **Performance:** paginate list endpoints and index common search/filter columns.
8. **Auditability:** retain who borrowed/returned a copy and when.

## 8. Quick review checklist

- Are URLs resource nouns?
- Does the HTTP method match the action?
- Does GET avoid changing data?
- Are request bodies used for create/update data rather than putting sensitive or complex data in URLs?
- Are status codes meaningful?
- Are validation and authorization considered?
- Are collections paginated?
- Are concurrent borrow attempts safe?
