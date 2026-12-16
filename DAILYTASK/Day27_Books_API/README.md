# Day 27 - Spring Boot Books API

A REST API using Spring Boot and in-memory storage (`ConcurrentHashMap`). Data is cleared when the application restarts.

## Requirements
- Java 17+
- Maven 3.6+
- Postman

## Run
From the project folder:
```bash
mvn spring-boot:run
```
Base URL: `http://localhost:8080`

## Book JSON
```json
{
  "title": "Clean Code",
  "author": "Robert C. Martin",
  "genre": "Technology",
  "price": 650.0
}
```

## Endpoints

| Method | Endpoint | Purpose | Success |
|---|---|---|---|
| POST | `/api/books` | Create | `201 Created` + `Location` header |
| GET | `/api/books` | List all | `200 OK` |
| GET | `/api/books/{id}` | Get one | `200 OK` |
| PUT | `/api/books/{id}` | Update | `200 OK` |
| DELETE | `/api/books/{id}` | Delete | `204 No Content` |
| GET | `/api/books/search?title=clean` | Search title | `200 OK` |
| GET | `/api/books/search?author=robert&genre=technology` | Search multiple fields | `200 OK` |

Search filters are optional, case-insensitive, and combined using AND logic. Missing IDs return `404 Not Found`.

## Postman testing
1. Start the app with `mvn spring-boot:run`.
2. Open Postman and choose **Import**.
3. Import `postman/Books-API.postman_collection.json`.
4. Run Create first, then Get all, Search, Get by ID, Update, and Delete.
5. The Create request saves the generated ID as the `bookId` collection variable and checks the `201` status and `Location` header. Delete checks `204`.

## Automated tests
```bash
mvn test
```

## Structure
```text
src/main/java/com/day27/booksapi/
├── BooksApiApplication.java
├── controller/BookController.java
├── model/Book.java
└── service/BookService.java
src/test/java/com/day27/booksapi/BookControllerTest.java
postman/Books-API.postman_collection.json
```
