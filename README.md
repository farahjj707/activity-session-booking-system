# Activity Session Booking System

## Overview

A JavaFX-based desktop application designed to manage and organize activities, allowing customers to browse and book sessions while coaches and administrators manage activities through dedicated interfaces.

## Features

### Customer

- Account registration and authentication.
- Browse educational, artistic, sports, and outdoor activities.
- Search available sessions.
- Book and cancel sessions.
- Submit feedback and comments.
- Manage personal profile information.

### Coach

- View assigned sessions.
- Add and update activity sessions.
- Manage session information.
- Manage personal profile information.

### Administrator

- Manage coaches.
- Add, update, and delete sessions.
- Search and manage activity records.
- Access a dedicated administration interface.

## Technologies

- Java
- JavaFX
- FXML
- CSS
- PostgreSQL
- JDBC
- Maven
- Object-Oriented Programming

## Software Design

- DAO (Data Access Object) pattern.
- Separation of models, controllers, and database access.
- Role-based access.
- CRUD operations.
- Exception handling.
- Relational database integration.

## Requirements

- JDK 23
- JavaFX 21
- Maven
- PostgreSQL

Database credentials must be configured locally. A complete database initialization script is not included in the current project archive.

## Project Purpose

This project demonstrates desktop application development, database management, object-oriented programming, and the implementation of a multi-role activity booking system.

## Architecture

![Application layers](docs/architecture.svg)

## Configuration and tests

Provide `DB_URL`, `DB_USER` and `DB_PASSWORD` in the local environment, not in source code. The original complete application database schema must be supplied locally. Run `mvn -B verify` using JDK 23. To run the desktop UI, use `mvn javafx:run`. Set `RUN_DB_TESTS=1` only against an expendable test database. CI starts its own isolated PostgreSQL service; it does not connect to a personal database. The integration test schema is limited to booking behavior, not a complete application schema.

Rotate any previously exposed database passwords. Booking now prevents over-capacity and duplicate reservations; cancellation only decrements occupancy when a booking was actually removed. The original authentication approach requires a password-hashing migration before production use.
