# Task S4.02.N1 - Fruit API

## Description
REST API built with Spring Boot to manage fruits. The project follows best practices: DTOs for input/output, Bean Validation for request validation, and a GlobalExceptionHandler for centralized error handling. Development follows a TDD approach (tests before implementation).

Currently the createFruit endpoint is fully implemented. The architecture has been adapted to support multiple repository adapters (JPA and in-memory).

## Architecture (Port & Adapters)
- FruitRepository: domain interface (port) defining the persistence operations used by the service.
- JpaFruitRepositoryAdapter: adapter that delegates to the Spring Data repository (IFruitRepository extends JpaRepository).
- InMemoryFruitRepository (profile `inmemory`): in-memory adapter for local development and tests.

FruitService depends on FruitRepository (dependency inversion), so the persistence implementation can be swapped without changing business logic.

## Main Endpoints
- `POST /fruits` : create a fruit. Request body: CreateFruitRequest (name, weightInKilos). Returns 201 Created with Location header.
- `GET /fruits` : list all fruits.
- `GET /fruits/{id}` : get a fruit by id.
- `PUT /fruits/{id}` : update a fruit (request body: UpdateFruitRequest).
- `DELETE /fruits/{id}` : delete a fruit.

DTOs use Bean Validation annotations (@NotBlank, @NotNull, @Positive) and controllers validate requests with @Valid.

## Error handling
A GlobalExceptionHandler standardizes error responses using ErrorResponse with fields: timestamp, status, error, message, path, and fieldErrors. Status codes used:
- 400 Bad Request for validation errors
- 404 Not Found when a resource is missing
- 500 Internal Server Error for unexpected failures

## Tests
- Unit tests for services using Mockito.
- Controller tests using MockMvc and @WebMvcTest.
The project follows TDD: add tests before implementing new features.

## Docker (multi-stage)
The included Dockerfile uses a multi-stage build:
1) Build stage: use a JDK image to compile and package the application (`mvnw clean package`).
2) Final stage: use a small JRE image and copy only the produced JAR to run in production (`java -jar app.jar`).

This reduces the final image size and improves security for production deployments.

## Run locally
1. Run tests:
   - Unix: `./mvnw test`
   - Windows PowerShell: `./mvnw.cmd test`

2. Run the application:
   - Unix: `./mvnw spring-boot:run`
   - Windows PowerShell: `./mvnw.cmd spring-boot:run`

3. Use the in-memory repository (optional):
   - Start with the profile active: `-Dspring.profiles.active=inmemory` or set it in application properties for tests.

## Build and run Docker image
```bash
# Build image
docker build -t fruit-api:latest .
# Run container
docker run -p 8080:8080 fruit-api:latest
```

If you want, I can add a line-by-line explanation of the Dockerfile and an example docker-compose file for development.
