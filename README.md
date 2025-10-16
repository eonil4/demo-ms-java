# Demo Microservice

A simple Spring Boot microservice application with Swagger documentation and health endpoints.

## Features

- **Spring Boot 3.2.0** with Java 17
- **Swagger/OpenAPI 3** documentation
- **Health endpoints** for monitoring
- **Actuator** for application metrics and monitoring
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

### Readiness Check

```bash
curl -X GET http://localhost:8080/api/v1/health/ready
```

### Liveness Check

```bash
curl -X GET http://localhost:8080/api/v1/health/live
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
│   │   │               └── controller/
│   │   │                   └── HealthController.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/
│               └── demo/
│                   └── microservice/
├── pom.xml
└── README.md
```

## Configuration

The application configuration is located in `src/main/resources/application.properties`:

- **Server Port**: 8080
- **Swagger UI**: Available at `/swagger-ui.html`
- **Actuator**: Health, info, and metrics endpoints enabled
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
