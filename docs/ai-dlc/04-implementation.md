# 04 Implementation - John

## Java Implementation Summary

John implemented a Spring Boot API with:

- `ItemsApiApplication` as the application entry point.
- `HealthController` for `GET /health`.
- `ItemController` for `GET /api/items` and `POST /api/items`.
- `ItemService` for in-memory storage.
- Java records for request, response, and error payloads.
- Bean Validation for create-item input.
- `ApiExceptionHandler` for structured error responses.

## Source Layout

```text
src/main/java/com/example/itemsapi
├── ItemsApiApplication.java
├── controller
├── exception
├── model
└── service
```

## Implementation Choices

- In-memory storage keeps the sample focused on API and deployment flow.
- Java records keep DTOs compact and immutable.
- Validation messages are explicit and testable.
- Error responses avoid stack traces and include field-level validation details.

## Container Assets

The `Containerfile` packages the Spring Boot jar into a lightweight Java runtime image and runs as a non-root user.
