# Event Attendance System

This repository contains the complete backend service for a high-performance event check-in system. It is designed to solve the problem of handling a massive, sudden burst of check-in requests (a "thundering herd" problem), such as 1000 attendees arriving in a 10-minute window.

The core of this project is a thread-safe, atomic check-in process that guarantees each QR code ticket can only be used once, even under high-concurrency loads.

## Core Features

* **Ticket Generation**: A REST API endpoint to batch-create unique tickets with UUIDs.

* **QR Code Production**: Generates a unique QR code PNG image for every ticket.

* **Atomic Check-in**: A high-performance endpoint (`/api/checkin`) that uses an atomic database update to prevent duplicate scans.

* **Thread-Safe**: Guarantees that a ticket cannot be used twice, even if two scanners make a request at the exact same millisecond.

* **Clear Responses**: Returns simple JSON messages for all check-in scenarios (Success, Already Used, Invalid).

## Technology Stack

* **Language**: Java 17+

* **Framework**: Spring Boot 3

* **Database**: MySQL 8

* **Data Access**: Spring Data JPA (Hibernate)

* **QR Code Library**: ZXing ("Zebra Crossing")

* **Build Tool**: Maven

## How to Run This Project

1. **Prerequisites**:

   * Java 17 (or newer)

   * Apache Maven

   * A running MySQL server

2. **Database Setup**:

   * Log in to your MySQL server as `root`.

   * Create the database and a dedicated user:

     ```
     CREATE DATABASE event_db;
     CREATE USER 'event_user'@'localhost' IDENTIFIED BY 'Password123!';
     GRANT ALL PRIVILEGES ON event_db.* TO 'event_user'@'localhost';
     FLUSH PRIVILEGES;
     
     ```

3. **Configure the Application**:

   * Open `src/main/resources/application.properties`.

   * Verify that the `spring.datasource.username` and `spring.datasource.password` match the user you just created.

4. **Build and Run**:

   * Navigate to the project's root directory.

   * Run the application using Maven:

     ```
     mvn spring-boot:run
     
     ```

   * The service will start on `http://localhost:8080`.

## API Endpoints

### 1. Create a New Ticket and Get QR Code

* **Endpoint**: `POST /api/tickets`

* **Response**: A `image/png` file of the new ticket's QR code.

### 2. Get All Tickets

* **Endpoint**: `GET /api/tickets`

* **Response**: A JSON array of all ticket objects in the database.