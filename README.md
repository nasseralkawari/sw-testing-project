# Campus Library & Study Center

A deliberately buggy Spring Boot 3 web application created for a Software Testing course.

## Overview

This application simulates a campus library and study center management system with modules for:
- Library (Books, Members, Loans)
- Reservations / Waiting Lists
- Study Room Booking
- Penalties & Account Status
- Admin Configuration
- Simple Dashboard / Reports

**Important**: This application is intentionally buggy and contains known defects. It is designed for students to practice software testing, bug detection, and debugging.

## Technical Stack

- **Java**: 17
- **Framework**: Spring Boot 3.2.0
- **Build Tool**: Maven (with Maven Wrapper)
- **Templating**: Thymeleaf
- **Testing**: JUnit 5, AssertJ
- **Storage**: In-memory only (no database)

## Prerequisites

- Java 17 or higher
- No global Maven installation required (Maven Wrapper included)

## Getting Started

### Running the Application

1. Clone or download this repository
2. Navigate to the project directory
3. Run the application:

```bash
./mvnw spring-boot:run
```

On Windows:
```bash
mvnw.cmd spring-boot:run
```

4. Open your browser and navigate to: `http://localhost:8080`

### Running Tests

```bash
./mvnw test
```

On Windows:
```bash
mvnw.cmd test
```

## Application Features

### Books Management
- List, create, edit, and delete books
- Track total copies and available copies

### Members Management
- List, create, edit, and delete members
- Support for different membership types (STUDENT, STAFF, EXTERNAL)
- Track outstanding fines and account status

### Loans
- Create new loans
- Return loans (with late fee calculation)
- View active loans
- View overdue loans

### Reservations
- Create reservations for books
- Cancel reservations
- Queue management for book reservations

### Study Room Bookings
- Create room bookings
- Cancel bookings
- Mark bookings as no-show
- Overlap detection and daily limits

### Settings
- Configure loan limits per membership type
- Set loan duration
- Configure late fees
- Set room booking limits
- Configure fine thresholds

### Dashboard
- Overview of system statistics
- Counts of books, members, loans, etc.

## Data Storage

**Important**: This application uses **in-memory storage only**. All data is lost when the application is restarted. No database is required or used.

On startup, the application automatically seeds sample data including:
- Several books
- Multiple members (including blocked members)
- Active and overdue loans
- Reservations
- Study rooms
- Room bookings

## Project Structure

```
src/
├── main/
│   ├── java/com/example/campus/
│   │   ├── domain/          # Domain models and enums
│   │   ├── repository/      # In-memory repositories
│   │   ├── service/         # Business logic services
│   │   ├── controller/      # Spring MVC controllers
│   │   └── config/          # Configuration (DataSeeder)
│   └── resources/
│       └── templates/       # Thymeleaf views
└── test/
    └── java/com/example/campus/
        ├── service/         # Service unit tests
        └── controller/      # Controller integration tests
```

## Learning Objectives

This project is designed to help students:
1. Practice writing comprehensive test cases
2. Identify and document bugs
3. Learn to use testing frameworks (JUnit 5, AssertJ, MockMvc)
4. Understand business rule validation
5. Learn about boundary testing and edge cases

## Notes for Students

- The application is functional enough to run and explore
- Bugs are intentionally subtle in some cases
- Not all bugs are obvious from the UI
- Some bugs require understanding the business rules
- Some tests have weak assertions or missing boundary cases

## License

This project is created for educational purposes as part of a Software Testing course.

