# Parking API

A RESTful API for parking management, built with Java, Spring Boot, and PostgreSQL.

The project focuses on backend development, relational database modeling, business rule implementation, and automated testing.

## Features

- Automatic vehicle registration.
- Automatic parking spot allocation based on vehicle category.
- Parking session management.
- Configurable parking rates.
- Parking fee calculation.
- Exit authorization and payment management.
- Outstanding debt management.
- Parking spot availability control.
- Revenue and occupancy reports.
- Request validation and centralized exception handling.

## Business Rules

- Initial capacity of 60 parking spots:
  - 20 motorcycles.
  - 30 cars.
  - 10 pickup trucks.
- Vehicles cannot have multiple active parking sessions.
- Vehicles with outstanding debts cannot enter.
- Parking fees are calculated based on the first hour and additional started hours.
- Parking rates are preserved for each session.
- Payments must be made in full.
- Authorized outstanding debts are due within seven days.
- Parking spots are released only after the vehicle exits.

## Tech Stack

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Flyway
- Lombok
- Bean Validation
- Maven
- Springdoc OpenAPI
- JUnit 5
- Mockito
- Testcontainers

## Architecture

The project follows a layered architecture, separating HTTP communication, business logic, and data persistence.

```text
Controller
    |
 Service
    |
Repository
    |
PostgreSQL
```

## Project Structure

```text
com.parking.api
├── config
├── controller
├── dto
│   ├── request
│   └── response
├── entity
├── enums
├── exception
├── mapper
├── repository
├── service
└── specification
```

## Domain Model

| Entity | Responsibility |
|---|---|
| Vehicle | Vehicle registration and identification |
| ParkingSpot | Parking spot management |
| ParkingRate | Pricing configuration |
| ParkingSession | Vehicle entry and exit management |
| Payment | Payment and outstanding debt management |

## API Resources

All endpoints use the `/api/v1` prefix.

| Resource | Base Path |
|---|---|
| Vehicles | `/vehicles` |
| Parking Spots | `/parking-spots` |
| Parking Rates | `/parking-rates` |
| Parking Sessions | `/parking-sessions` |
| Payments | `/payments` |
| Reports | `/reports` |

## Testing Strategy

- Unit tests for business rules using JUnit and Mockito.
- Integration tests using PostgreSQL and Testcontainers.
- HTTP endpoint testing.
- Database constraint and transaction validation.

## Project Objectives

- Strengthen Java and Spring Boot development skills.
- Apply REST API design principles.
- Practice relational database modeling.
- Implement transactional business operations.
- Improve software testing and code quality.

## Project Status

🚧 Under development.

This project is intended for educational and portfolio purposes.