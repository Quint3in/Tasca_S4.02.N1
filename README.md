# Task S4.02 - Fruit API & Provider API

## Project Overview
This project is a comprehensive RESTful API built with **Spring Boot** designed to manage a supply chain ecosystem consisting of **Fruits** and their **Providers**.

The development follows professional standards:
- **Clean Architecture**: Separation of concerns using DTOs and Service layers.
- **Robust Validation**: Bean Validation for all incoming requests.
- **Global Exception Handling**: Centralized error management for consistent API responses.
- **TDD Approach**: Unit and integration testing to ensure reliability.

---

## 1. Architecture (Ports & Adapters)
The project implements a decoupled architecture to allow flexibility in persistence:
- **Domain Interfaces (Ports)**: Interfaces like `FruitRepository` and `ProviderRepository` define the operations needed by the business logic.
- **Adapters**:
   - `JpaFruitRepositoryAdapter` / `JpaProviderRepositoryAdapter`: Implementation using Spring Data JPA.
   - `InMemoryFruitRepository`: Fast, in-memory storage for testing or local development.
- **Dependency Inversion**: Services depend on interfaces, not implementations, allowing easy swapping of the persistence layer (e.g., switching from H2 to MySQL).

---

## 2. API Endpoints

### 🍎 Fruit API
Manages the fruit inventory. Each fruit is linked to a specific provider.
- `POST /fruits`: Create a new fruit.
- `GET /fruits`: List all registered fruits.
- `GET /fruits/{id}`: Retrieve details of a specific fruit.
- `PUT /fruits/{id}`: Update fruit information.
- `DELETE /fruits/{id}`: Remove a fruit from inventory.

### 🏢 Provider API
Manages the suppliers who provide the fruits.
- `POST /providers`: Register a new provider.
- `GET /providers`: List all active providers.
- `GET /providers/{id}`: Get provider details by ID.
- `PUT /providers/{id}`: Update provider contact or location data.
- `DELETE /providers/{id}`: Deactivate/Delete a provider.

---

## 3. Technologies & Features
- **Java 21** & **Spring Boot 3.4.x**.
- **Lombok**: To reduce boilerplate code.
- **Jakarta Validation**: Using `@NotBlank`, `@NotNull`, and `@Positive` to ensure data integrity.
- **H2 Database**: In-memory database for rapid development.
- **MySQL Support**: Pre-configured for production environments via profiles.
- **Docker**: Multi-stage build process for optimized and secure containerization.

---

## 4. Error Handling
Consistent error responses are provided via a `GlobalExceptionHandler`.
Responses include:
- `timestamp`: When the error occurred.
- `status`: HTTP status code (400, 404, 500).
- `message`: User-friendly error description.
- `fieldErrors`: Detailed validation failures for `400 Bad Request`.

---

## 5. Testing Suite
The project maintains high code quality through:
- **Service Layer Tests**: Pure unit tests using **JUnit 5** and **Mockito** to verify business rules.
- **Controller Layer Tests**: Unit tests focusing on request/response mapping and HTTP status codes.

---

## 6. Getting Started

### Local Execution
1. **Run Tests**:
   - Unix/macOS: `./mvnw test`
   - Windows: `mvnw.cmd test`

2. **Run Application**:
   - Unix/macOS: `./mvnw spring-boot:run`
   - Windows: `mvnw.cmd spring-boot:run`

### Docker Deployment
The project includes a multi-stage `Dockerfile` to compile and run the application in an isolated environment.

```bash
# Build the image
docker build -t fruit-provider-api:latest .

# Run the container
docker run -p 8080:8080 fruit-provider-api:latest