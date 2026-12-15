# System Design

## Overview

A REST-based event ticket booking backend built with Java 21,
Spring Boot and PostgreSQL. The system supports event discovery,
seat reservations, simulated payment confirmation, cancellation
and automatic reservation expiry.

## Architecture

The application follows a layered architecture:

Client -> Controller -> Service -> Repository -> PostgreSQL

- Controllers handle HTTP requests and responses.
- Services enforce business rules and transaction boundaries.
- Repositories manage database access.
- Domain entities represent persistent business data.
- DTOs define request and response contracts.

## Domain Model

| Entity | Responsibility |
|--------|----------------|
| Customer | Customer identity and contact information |
| Venue | Physical seating layout |
| Event | Scheduled performance and ticket price |
| EventSeat | Event-specific seat inventory and ownership |
| Booking | Reservation details, status and history |

## Entity Relationships

- A venue can host multiple events.
- An event contains multiple event seats.
- A customer can create multiple bookings.
- An event can have multiple bookings.
- A booking can own multiple event seats.
- An event seat can have at most one current booking owner.

## Seat Lifecycle

| Current State | Operation | Next State |
|---------------|-----------|------------|
| AVAILABLE | Reserve | RESERVED |
| RESERVED | Confirm | BOOKED |
| RESERVED | Cancel | AVAILABLE |
| RESERVED | Expire | AVAILABLE |
| RESERVED | Payment failure | AVAILABLE |
| BOOKED | Eligible cancellation | AVAILABLE |

## Booking Lifecycle

| Current State | Operation | Next State |
|---------------|-----------|------------|
| RESERVED | Successful payment | CONFIRMED |
| RESERVED | Failed payment | PAYMENT_FAILED |
| RESERVED | Cancellation | CANCELLED |
| RESERVED | Hold timeout | EXPIRED |
| CONFIRMED | Cancellation before event start | CANCELLED |

CANCELLED, EXPIRED and PAYMENT_FAILED are terminal states.

## Business Invariants

1. Seat labels must be unique within each event.
2. Available seats must not have a booking owner.
3. Reserved and booked seats must have a valid booking owner.
4. A reservation must allocate all requested seats or none.
5. A reservation must contain between one and eight distinct seats.
6. Booking customer and event identities must remain unchanged.
7. Reservation expiry must not exceed the event start time.
8. Historical booking details must survive seat release.
9. Only the owning booking can confirm or release its seats.
10. Booking and seat state changes must be transactionally consistent.

## Design Decisions

- PostgreSQL provides persistent storage and database constraints.
- Database transactions and locking will prevent double booking.
- BigDecimal provides exact monetary calculations.
- Instant represents timestamps in UTC.
- An injectable Clock enables deterministic time-based tests.
- Client-generated request UUIDs support idempotent reservations.
- Reservation holds default to 300 seconds.

## Project Scope

The system is designed for trusted local clients.

Authentication, real payment integration, frontend development,
dynamic pricing, venue scheduling conflicts, event editing and
microservices are outside the current scope.
