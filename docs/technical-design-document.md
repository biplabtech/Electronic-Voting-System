# Technical Design Document

## 1. Overview

The Electronic Voting System is implemented as a set of Spring Boot microservices. The architecture separates authentication, voter management, candidate management, and vote orchestration into dedicated services. Discovery is handled by Eureka, and JWT-based security protects the APIs.

## 2. Service Breakdown

### Discovery Server

- Hosts the Eureka service registry.
- Allows services to register and discover each other dynamically.

### Auth Service

- Manages user registration and login.
- Generates JWT tokens for authenticated users.
- Seeds a default admin user.

### Voter Service

- Provides CRUD operations for voter records.
- Stores voter data in H2 via JPA/Hibernate.

### Candidate Service

- Provides CRUD operations for candidate records.
- Stores candidate data in H2 via JPA/Hibernate.

### Voting Service

- Accepts vote-casting requests.
- Calls voter and candidate services using Feign clients.
- Applies business rules such as no duplicate votes per election.

## 3. Architecture Pattern

- Microservice architecture
- Shared common library for reusable concerns
- RESTful APIs
- Layered design:
  - Controller
  - Service
  - Repository
  - Entity / DTO

## 4. Security Design

- Spring Security is enabled in all business services.
- JWT tokens are issued by auth-service.
- Protected endpoints require a valid `Authorization: Bearer` token.
- Role-based access is enforced with `@PreAuthorize`.
- Roles supported:
  - `ADMIN`
  - `USER`

## 5. Data Design

### Auth Service

- `app_users`
  - `id`
  - `username`
  - `password`
  - `role`

### Voter Service

- `voters`
  - `id`
  - `name`
  - `email`
  - `phone`
  - `age`
  - `active`

### Candidate Service

- `candidates`
  - `id`
  - `name`
  - `party`
  - `constituency`
  - `manifesto`

### Voting Service

- `votes`
  - `id`
  - `voter_id`
  - `candidate_id`
  - `election_name`
  - `voted_at`
  - `status`

## 6. Inter-Service Communication

- `voting-service` calls:
  - `voter-service` to validate and fetch voter details
  - `candidate-service` to validate and fetch candidate details
- Communication is implemented using OpenFeign.
- Service endpoints are resolved by Eureka service discovery.

## 7. Exception and Response Strategy

- Custom exceptions:
  - `BusinessException`
  - `ResourceNotFoundException`
- `GlobalExceptionHandler` standardizes error handling.
- `ApiResponse<T>` wraps all successful responses with:
  - timestamp
  - status
  - message
  - data

## 8. Logging Strategy

- Controllers log incoming requests.
- Services log business operations.
- Utility class logs support operations.
- Logs are written to service-specific `.log` files under `logs/`.

## 9. Quality Strategy

- JUnit 5 and Mockito for unit testing
- JaCoCo for coverage reports
- PMD for code quality checks
- Validation annotations for input quality
- DTOs used to avoid leaking persistence entities directly

## 10. Future Enhancements

- Replace H2 with MySQL or PostgreSQL
- Add API Gateway
- Add refresh tokens
- Externalize config with Spring Cloud Config
- Add Docker and Kubernetes deployment support
