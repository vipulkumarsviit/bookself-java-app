# Bookself - AI Assistant Instructions

## Project Overview
This is a Spring Boot application that provides a RESTful API for managing a book collection using MongoDB as the database.

### Key Components
- **Model**: `Book.java` - MongoDB document model with `@Document` annotation
- **Repository**: `BookRepository.java` - MongoDB repository interface
- **Controller**: `BookController.java` - REST endpoint implementations
- **Application**: `BookselfApplication.java` - Spring Boot application entry point

## Architecture Patterns

### Data Model
- Books are stored in MongoDB using the collection name "books"
- Book model fields:
  - `id` (String): MongoDB document ID
  - `title` (String): Book title
  - `author` (String): Book author
  - `publicationYear` (int): Year of publication

### API Endpoints
The REST API is exposed under `/api/books` with standard CRUD operations:
```
GET /api/books           # List all books
GET /api/books/{id}      # Get book by ID
POST /api/books          # Create new book
PUT /api/books/{id}      # Update book
DELETE /api/books/{id}   # Delete book
DELETE /api/books        # Delete all books
```

### Response Patterns
- Success responses use appropriate HTTP status codes:
  - 200 OK: Successful GET/PUT
  - 201 Created: Successful POST
  - 204 No Content: Successful DELETE
- Error responses:
  - 404 Not Found: Book ID not found
  - 500 Internal Server Error: Database/server errors

## Development Setup

### Prerequisites
- Java 25 (see pom.xml)
- MongoDB running on localhost:27017
- Maven for dependency management

### Configuration
Key application properties (in `src/main/resources/application.properties`):
```properties
spring.application.name=bookself
server.port=8081
spring.data.mongodb.uri=mongodb://localhost:27017/bookself
```

### Build and Run
1. Start MongoDB locally
2. Build: `./mvnw clean package`
3. Run: `./mvnw spring-boot:run`

## Common Development Tasks

### Adding New Book Fields
1. Add field to `Book.java` model class
2. Add getters/setters
3. Update relevant controller methods in `BookController.java`

### Adding New API Endpoints
1. Add new method in `BookController.java` with appropriate `@*Mapping` annotation
2. Implement repository calls and error handling following existing patterns
3. Use `ResponseEntity<>` for consistent response formatting

### Testing
- Unit tests go in `src/test/java/.../bookself/`
- Use `@SpringBootTest` for integration tests
- Spring Boot Test starter is included for testing support