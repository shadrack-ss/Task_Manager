
# Task Manager REST API

A Spring Boot REST API for managing tasks, with PostgreSQL persistence.

## Technologies

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Jakarta Bean Validation

## Features

- Create, retrieve, update and delete tasks.
- Manage task status: PENDING, IN_PROGRESS, COMPLETED.
- Manage task priority: LOW, MEDIUM, HIGH.
- Assign due dates to tasks.
- Search tasks by title.
- Filter tasks by status and priority.
- Paginate and sort task results.
- Validate incoming requests.
- Handle application exceptions.
- Automatically track creation and update timestamps.
- Configure application properties.
- Log application events.

## Database Configuration

Create a PostgreSQL database named:

`task_manager`

Configure the following environment variables:

- `DB_USERNAME`
- `DB_PASSWORD`

Database configuration is maintained in the application configuration files.

## Running the Application

Clone the repository:

```bash
git clone <repository-url>
cd task-manager
```

Run the application:

```bash
./mvnw spring-boot:run
```

The API will be available at:

`http://localhost:8080`

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tasks` | Create a task |
| GET | `/api/tasks` | Retrieve all tasks |
| GET | `/api/tasks/{id}` | Retrieve one task |
| PUT | `/api/tasks/{id}` | Update a task |
| PATCH | `/api/tasks/{id}` | Partially update a task |
| PATCH | `/api/tasks/{id}/status` | Update task status |
| DELETE | `/api/tasks/{id}` | Delete a task |
| GET | `/api/tasks/status?status=PENDING` | Filter by status |
| GET | `/api/tasks/priority?priority=HIGH` | Filter by priority |
| GET | `/api/tasks/search?title=spring` | Search by title |
| GET | `/api/tasks/page?page=0&size=10` | Paginated results |

## Example Task JSON

```json
{
  "title": "Learn Spring Boot",
  "description": "Build a REST API",
  "status": "PENDING",
  "priority": "HIGH",
  "dueDate": "2026-12-20"
}
```

## Testing

API endpoints can be tested using Postman.

## License

To be determined.
