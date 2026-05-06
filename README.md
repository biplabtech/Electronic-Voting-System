# Electronic Voting System

This project is a Spring Boot microservices case study for an electronic voting platform. It demonstrates secure CRUD-based service design, service discovery, JWT security, H2 persistence, inter-service communication, centralized exception handling, logging, OpenAPI documentation, PMD quality checks, and JaCoCo coverage reporting.

## Modules

- `discovery-server`: Eureka registry for service discovery.
- `platform-common`: Shared API wrapper, JWT utilities, OpenAPI config, exception handling, and utility logging.
- `auth-service`: User registration and login with JWT token issuance.
- `voter-service`: CRUD APIs for voter management.
- `candidate-service`: CRUD APIs for candidate management.
- `voting-service`: Vote casting and vote query APIs with Feign-based communication to voter and candidate services.

## Technology Stack

- Java 21
- Spring Boot 3.3
- Spring Security with JWT
- Spring Data JPA with Hibernate
- H2 Database
- Spring Cloud Eureka
- OpenFeign
- Springdoc OpenAPI / Swagger UI
- SLF4J logging
- JUnit 5 and Mockito
- JaCoCo
- PMD

## How To Run

1. Start the service registry:
   - `mvn -pl discovery-server spring-boot:run`
2. Start the auth service:
   - `mvn -pl auth-service spring-boot:run`
3. Start the voter service:
   - `mvn -pl voter-service spring-boot:run`
4. Start the candidate service:
   - `mvn -pl candidate-service spring-boot:run`
5. Start the voting service:
   - `mvn -pl voting-service spring-boot:run`

## Default Auth User

- Username: `admin`
- Password: `Admin@123`

## Authentication Flow

1. Register or log in with `auth-service`.
2. Copy the returned JWT token.
3. Call protected APIs with `Authorization: Bearer <token>`.

## Swagger URLs

- Auth Service: `http://localhost:8081/swagger-ui/index.html`
- Voter Service: `http://localhost:8082/swagger-ui/index.html`
- Candidate Service: `http://localhost:8083/swagger-ui/index.html`
- Voting Service: `http://localhost:8084/swagger-ui/index.html`

## Quality Commands

- Run tests and reports:
  - `mvn clean verify`
- View JaCoCo reports:
  - `target/site/jacoco/index.html` inside each module
- View PMD reports:
  - `target/site/pmd.html` inside each module
