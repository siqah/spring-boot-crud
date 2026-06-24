# Software Engineer Management API

A simple Spring Boot REST API for managing software engineer profiles. This application is structured with a clean, minimal code footprint and connects to a PostgreSQL database running in a Docker container.

## Project Structure

The application is structured into just 5 Java files in the main package:

*   [Application.java](src/main/java/com/amigoscode/springboot/Application.java): The entry point of the Spring Boot application, containing database pre-population logic.
*   [SoftwareEngineer.java](src/main/java/com/amigoscode/springboot/SoftwareEngineer.java): The JPA entity representing a software engineer.
*   [SoftwareEngineerController.java](src/main/java/com/amigoscode/springboot/SoftwareEngineerController.java): The REST controller exposing CRUD HTTP endpoints.
*   [SoftwareEngineerService.java](src/main/java/com/amigoscode/springboot/SoftwareEngineerService.java): The service layer managing business logic.
*   [SoftwareEngineerRepository.java](src/main/java/com/amigoscode/springboot/SoftwareEngineerRepository.java): The data access layer using Spring Data JPA.

---

## Technology Stack

*   **Java**: Version 26
*   **Framework**: Spring Boot 4.1.0 (with Spring Data JPA)
*   **Database**: PostgreSQL (running in Docker)
*   **Build Tool**: Maven

---

## REST API Endpoints

### 1. Retrieve All Software Engineers
*   **Method**: `GET`
*   **Endpoint**: `/api/v1/software-engineers`
*   **Response**: `200 OK` (JSON Array)

### 2. Retrieve Software Engineer by ID
*   **Method**: `GET`
*   **Endpoint**: `/api/v1/software-engineers/{id}`
*   **Response**: `200 OK` (JSON Object) or `404 Not Found` (Error response if ID doesn't exist)

### 3. Register a New Software Engineer
*   **Method**: `POST`
*   **Endpoint**: `/api/v1/software-engineers`
*   **Request Body** (JSON):
    ```json
    {
      "name": "Alex",
      "techStack": "Python, Django"
    }
    ```
*   **Response**: `200 OK`

### 4. Update Software Engineer Details
*   **Method**: `PUT`
*   **Endpoint**: `/api/v1/software-engineers/{id}`
*   **Request Body** (JSON):
    ```json
    {
      "name": "Alex updated",
      "techStack": "Go, Kubernetes"
    }
    ```
*   **Response**: `200 OK` or `400 Bad Request` (No changes detected)

### 5. Delete a Software Engineer
*   **Method**: `DELETE`
*   **Endpoint**: `/api/v1/software-engineers/{id}`
*   **Response**: `200 OK` or `404 Not Found`

---

## Database Pre-population

On application startup, the `Application` class executes a `CommandLineRunner` that automatically populates the database with two default records if it is empty:
1. **James** (JS, react, Node)
2. **Jamila** (java, Spring, Spring-boot)

---

## How to Run the Application

### 1. Prerequisites
Ensure you have Docker and Java 26 installed.

### 2. Start the Database
Run the following command to start the PostgreSQL container:
```bash
docker compose up -d
```

### 3. Start the Application
Run the Spring Boot application:
```bash
./mvnw spring-boot:run
```

---

## How to Test
You can use the provided [requests.http](requests.http) file in your IDE to execute HTTP requests against the running application and verify its behaviors.
