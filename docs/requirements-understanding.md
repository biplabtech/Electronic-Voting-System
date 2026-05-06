# Requirement Understanding

## Problem Statement

Build a secure electronic voting system using Spring Boot microservices. The solution must support CRUD operations for key domain entities, secured service access, inter-service communication, logging, exception handling, testing, code quality checks, and technical documentation suitable for a case study presentation.

## Functional Requirements

- Manage voter records.
- Manage candidate records.
- Cast votes through a dedicated voting service.
- Prevent duplicate voting for the same election.
- Validate voter and candidate existence during vote casting.
- Support authentication and authorization using JWT.

## Non-Functional Requirements

- Use microservice architecture with service discovery.
- Persist data using JPA, Hibernate, and H2.
- Return consistent API responses with HTTP status codes.
- Expose API documentation through Swagger/OpenAPI.
- Record logs in service-specific `.log` files.
- Use custom exceptions and global exception handling.
- Maintain code quality with PMD.
- Maintain test coverage with JUnit 5, Mockito, and JaCoCo.

## Assumptions

- H2 is acceptable for development and demonstration.
- JWT is the preferred security option over Okta for this case study.
- Eureka is used for service discovery.
- OpenFeign is used for service-to-service communication.
