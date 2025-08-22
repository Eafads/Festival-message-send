# Traditional Festival Greeting Assistant - Backend

This is the backend service for the Traditional Festival Greeting Assistant application.

## Project Structure

```
backend/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/festival/greeting/
│   │   │   ├── Application.java
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   ├── security/
│   │   │   ├── service/
│   │   │   └── util/
│   │   └── resources/
│   │       ├── application.yml
│   │       └── ...
│   └── test/
│       └── java/com/festival/greeting/
└── target/
```

## Tech Stack

- Java 17
- Spring Boot 3.1.0
- Spring Security with JWT
- Spring Data JPA
- MySQL 8.0
- Maven

## Getting Started

### Prerequisites

- Java 17
- Maven 3.8+
- MySQL 8.0

### Installation

1. Clone the repository
2. Navigate to the backend directory
3. Configure the database in `src/main/resources/application.yml`
4. Run the application:

```bash
mvn spring-boot:run
```

### Building the Project

```bash
mvn clean package
```

### Running Tests

```bash
mvn test
```

## API Endpoints

### Authentication

- `POST /v1/api/auth/signup` - User registration
- `POST /v1/api/auth/signin` - User login

## Configuration

The application can be configured through `src/main/resources/application.yml`:

- Database connection
- JWT settings
- Server port
- Mail settings

## Security

- JWT-based authentication
- BCrypt password encoding
- Role-based authorization

## Testing

The project includes unit tests and integration tests:

- Entity tests
- Service tests
- Controller tests
- Security tests