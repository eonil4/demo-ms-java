# Demo Microservice - Cost Tracker API

A Spring Boot microservice application with expense tracking REST API, Swagger documentation, and health endpoints.

## Features

- **Spring Boot 3.2.0** with Java 17
- **Expense Tracking REST API** with full CRUD operations
- **H2 Database** for data persistence (development)
- **JPA/Hibernate** for data access
- **Swagger/OpenAPI 3** documentation
- **Health endpoints** for monitoring
- **Actuator** for application metrics and monitoring
- **CORS support** for frontend integration
- **RESTful API** design

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## Getting Started

### 1. Clone and Navigate to Project

```bash
cd C:\DEV\workspace\demo-ms-java
```

### 2. Build the Application

```bash
mvn clean compile
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Expense Management Endpoints

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/v1/expenses` | GET | Get all expenses |
| `/api/v1/expenses/{id}` | GET | Get expense by ID |
| `/api/v1/expenses` | POST | Create new expense |
| `/api/v1/expenses/{id}` | PUT | Update expense |
| `/api/v1/expenses/{id}` | DELETE | Delete expense |
| `/api/v1/expenses/user/{user}` | GET | Get expenses by user |
| `/api/v1/expenses/client/{clientName}` | GET | Get expenses by client |
| `/api/v1/expenses/project/{projectName}` | GET | Get expenses by project |
| `/api/v1/expenses/billable` | GET | Get billable expenses |
| `/api/v1/expenses/non-billable` | GET | Get non-billable expenses |
| `/api/v1/expenses/date-range` | GET | Get expenses by date range |
| `/api/v1/expenses/search` | GET | Search expenses |
| `/api/v1/expenses/tag/{tag}` | GET | Get expenses by tag |
| `/api/v1/expenses/user/{user}/stats` | GET | Get user expense statistics |

### Health Endpoints

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/v1/health` | GET | Basic health check |
| `/api/v1/health/ready` | GET | Readiness check |
| `/api/v1/health/live` | GET | Liveness check |

### Actuator Endpoints

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/actuator/health` | GET | Spring Boot actuator health |
| `/actuator/info` | GET | Application information |
| `/actuator/metrics` | GET | Application metrics |

### Documentation

| Endpoint | Description |
|----------|-------------|
| `/swagger-ui.html` | Swagger UI interface |
| `/api-docs` | OpenAPI JSON specification |
| `/h2-console` | H2 Database Console (JDBC URL: jdbc:h2:mem:expensedb) |

## Example API Calls

### Health Check

```bash
curl -X GET http://localhost:8080/api/v1/health
```

Response:
```json
{
  "status": "UP",
  "timestamp": "2024-01-15T10:30:00",
  "service": "demo-microservice",
  "version": "1.0.0"
}
```

### Create New Expense

```bash
curl -X POST http://localhost:8080/api/v1/expenses \
  -H "Content-Type: application/json" \
  -d '{
    "user": "john.doe",
    "clientName": "Acme Corp",
    "projectName": "Website Redesign",
    "name": "Domain Registration",
    "price": 15.99,
    "quantity": 1,
    "billable": true,
    "payType": "Credit Card",
    "details": "Annual domain registration",
    "tags": "domain,hosting",
    "date": "2024-01-15"
  }'
```

### Get All Expenses

```bash
curl -X GET http://localhost:8080/api/v1/expenses
```

### Get Expenses by User

```bash
curl -X GET http://localhost:8080/api/v1/expenses/user/john.doe
```

### Search Expenses

```bash
curl -X GET "http://localhost:8080/api/v1/expenses/search?q=domain"
```

### Get User Statistics

```bash
curl -X GET http://localhost:8080/api/v1/expenses/user/john.doe/stats
```

Response:
```json
{
  "user": "john.doe",
  "totalExpenses": 5,
  "billableExpenses": 4,
  "nonBillableExpenses": 1,
  "totalAmount": 125.47,
  "billableAmount": 112.97,
  "nonBillableAmount": 12.50
}
```

## Project Structure

```
demo-ms-java/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── demo/
│   │   │           └── microservice/
│   │   │               ├── DemoMicroserviceApplication.java
│   │   │               ├── config/
│   │   │               │   ├── CorsConfig.java
│   │   │               │   └── DataInitializer.java
│   │   │               ├── controller/
│   │   │               │   ├── HealthController.java
│   │   │               │   └── ExpenseController.java
│   │   │               ├── model/
│   │   │               │   └── Expense.java
│   │   │               ├── repository/
│   │   │               │   └── ExpenseRepository.java
│   │   │               └── service/
│   │   │                   └── ExpenseService.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/
│               └── demo/
│                   └── microservice/
├── pom.xml
├── README.md
└── FRONTEND_INTEGRATION.md
```

## Configuration

The application configuration is located in `src/main/resources/application.properties`:

- **Server Port**: 8080
- **Database**: H2 in-memory database (jdbc:h2:mem:expensedb)
- **H2 Console**: Available at `/h2-console`
- **Swagger UI**: Available at `/swagger-ui.html`
- **Actuator**: Health, info, and metrics endpoints enabled
- **CORS**: Enabled for all origins
- **Logging**: Configured for INFO level

## Development

### Running Tests

```bash
mvn test
```

### Building JAR

```bash
mvn clean package
```

### Running JAR

```bash
java -jar target/demo-microservice-1.0.0.jar
```

## Docker Support (Optional)

To containerize the application, create a `Dockerfile`:

```dockerfile
FROM openjdk:17-jdk-slim
COPY target/demo-microservice-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

Build and run:
```bash
docker build -t demo-microservice .
docker run -p 8080:8080 demo-microservice
```

## Monitoring

The application includes Spring Boot Actuator for monitoring:

- **Health**: `/actuator/health`
- **Info**: `/actuator/info`
- **Metrics**: `/actuator/metrics`

## License

This project is licensed under the MIT License.
