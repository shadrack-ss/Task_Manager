
# Task Manager REST API

A RESTful task management application built with Spring Boot and PostgreSQL. The API supports task creation, retrieval, updates, deletion, status and priority management, searching, filtering, and pagination.

## Technologies

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate ORM
- PostgreSQL
- Maven
- Jakarta Bean Validation
- SLF4J / Logback
- Postman

## Features

### Task Management
- Create new tasks.
- Retrieve all tasks or individual tasks.
- Update existing tasks.
- Partially update task information.
- Delete tasks (subject to application configuration).

### Task Attributes
- **Status:** PENDING, IN_PROGRESS, COMPLETED.
- **Priority:** LOW, MEDIUM, HIGH.
- **Due date:** Optional task deadline.
- **Timestamps:** Automatically maintained creation and update timestamps.

### Search and Filtering
- Search tasks by title.
- Filter tasks by status.
- Filter tasks by priority.
- Retrieve tasks using multiple search conditions.

### Data Management
- PostgreSQL persistence.
- Spring Data JPA repositories.
- Pagination and sorting.
- JPQL queries and derived query methods.

### Application Configuration
- Request validation.
- Centralized exception handling.
- Environment-based database credentials.
- Configurable task properties.
- Application logging.

## Project Structure

```text
src/
├── main/
│   ├── java/com/shadrack/taskmanager/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── dto/
│   │   │   ├── request/
│   │   │   └── response/
│   │   ├── entity/
│   │   ├── exception/
│   │   ├── mapper/
│   │   ├── repository/
│   │   ├── service/
│   │   └── TaskManagerApplication.java
│   └── resources/
│       ├── application.yml
│       ├── application-dev.properties
│       └── application-prod.properties
└── test/
```

## Prerequisites

Ensure you have installed:

- Java 21 or later.
- PostgreSQL.
- Git.

Maven Wrapper is included, so a separate Maven installation is not required.

## Database Setup

Create a PostgreSQL database:

```sql
CREATE DATABASE task_manager;
```

Configure the following environment variables:

```bash
export DB_USERNAME=your_database_username
export DB_PASSWORD=your_database_password
```

The application uses these variables to connect to PostgreSQL.

Database configuration is maintained in the application configuration files.

## Installation and Setup

Clone the repository:

```bash
git clone https://github.com/shadrack-ss/Task_Manager.git
```

Navigate into the project:

```bash
cd Task_Manager
```

Run the application:

```bash
./mvnw spring-boot:run
```

The API will be available at:

```text
http://localhost:8080
```

## API Endpoints

Base URL: `/api/tasks`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tasks` | Create a task |
| GET | `/api/tasks` | Retrieve all tasks |
| GET | `/api/tasks/{id}` | Retrieve a task by ID |
| PUT | `/api/tasks/{id}` | Fully update a task |
| PATCH | `/api/tasks/{id}` | Partially update a task |
| PATCH | `/api/tasks/{id}/status` | Update task status |
| DELETE | `/api/tasks/{id}` | Delete a task |
| GET | `/api/tasks/status?status=PENDING` | Filter tasks by status |
| GET | `/api/tasks/priority?priority=HIGH` | Filter tasks by priority |
| GET | `/api/tasks/search?title=spring` | Search tasks by title |
| GET | `/api/tasks/page?page=0&size=10` | Retrieve paginated tasks |

## Example Requests

### Create a Task

`POST /api/tasks`

```json
{
  "title": "Learn Spring Boot",
  "description": "Build a REST API",
  "status": "PENDING",
  "priority": "HIGH",
  "dueDate": "2026-12-20"
}
```

### Update Task Status

`PATCH /api/tasks/1/status`

```json
{
  "status": "IN_PROGRESS"
}
```

### Partially Update a Task

`PATCH /api/tasks/1`

```json
{
  "priority": "HIGH",
  "status": "IN_PROGRESS"
}
```

### Filter Tasks by Priority

`GET /api/tasks/priority?priority=HIGH`

### Search Tasks by Title

`GET /api/tasks/search?title=spring`

### Paginate Tasks

`GET /api/tasks/page?page=0&size=10`

## Testing

Postman can be used to test the API endpoints.

Testing should cover:

- Task CRUD operations.
- Status and priority updates.
- Search and filtering.
- Pagination and sorting.
- Request validation.
- Exception handling.
- PostgreSQL persistence.

## Logging

The application uses SLF4J with Spring Boot's logging infrastructure.

Logging levels and Hibernate SQL logging can be configured through the application properties.

## Repository

GitHub: https://github.com/shadrack-ss/Task_Manager

## License

No license has been specified yet.
