# Timezone Day API

A Spring Boot REST API that returns the current day of the week for any given timezone using Java's built-in timezone/date-time libraries.

## Features

- ✅ **RESTful API**: GET `/api/day` endpoint
- ✅ **Timezone Support**: Uses IANA timezone database (e.g., "America/New_York", "Europe/London")
- ✅ **Java Time API**: Uses `java.time` package for timezone handling
- ✅ **Error Handling**: Comprehensive validation and error responses
- ✅ **Input Validation**: Validates timezone parameters and handles invalid inputs gracefully
- ✅ **JSON Response**: Clean JSON responses with timezone, day, and timestamp information
- ✅ **Testing**: Comprehensive unit, integration, and controller tests

## Requirements

- Java 17 or higher
- Maven 3.6+

## Quick Start

### Build the Application

```bash
mvn clean package
```

### Run the Application

```bash
mvn spring-boot:run
```

Or run the JAR file:

```bash
java -jar target/timezone-day-api-1.0.0.jar
```

The application will start on `http://localhost:8080`

## API Documentation

### Get Day of Week

Returns the current day of the week for the specified timezone.

**Endpoint**: `GET /api/day`

**Query Parameters**:
- `timezone` (required, string): IANA timezone ID (e.g., "America/New_York", "Europe/London")

**Success Response (200 OK)**:
```json
{
    "timezone": "America/New_York",
    "day": "Monday",
    "date_time": "2024-01-15 14:30:00 EST"
}
```

**Error Response (400 Bad Request)**:
```json
{
    "error": "Invalid timezone",
    "message": "Invalid timezone: Invalid/Timezone. Please use a valid IANA timezone ID (e.g., 'America/New_York', 'Europe/London').",
    "timestamp": "2024-01-15T14:30:00.123Z"
}
```

**Error Response (400 Bad Request - Missing Parameter)**:
```json
{
    "error": "Missing parameter",
    "message": "Required parameter 'timezone' is missing",
    "timestamp": "2024-01-15T14:30:00.123Z"
}
```

## Example Usage

### Valid Timezone Request

```bash
curl "http://localhost:8080/api/day?timezone=America/New_York"
```

Response:
```json
{
    "timezone": "America/New_York",
    "day": "Monday",
    "date_time": "2024-01-15 14:30:00 EST"
}
```

### Invalid Timezone Request

```bash
curl "http://localhost:8080/api/day?timezone=Invalid/Timezone"
```

Response:
```json
{
    "error": "Invalid timezone",
    "message": "Invalid timezone: Invalid/Timezone. Please use a valid IANA timezone ID (e.g., 'America/New_York', 'Europe/London').",
    "timestamp": "2024-01-15T14:30:00.123Z"
}
```

### Missing Parameter Request

```bash
curl "http://localhost:8080/api/day"
```

Response:
```json
{
    "error": "Missing parameter",
    "message": "Required parameter 'timezone' is missing",
    "timestamp": "2024-01-15T14:30:00.123Z"
}
```

## Supported Timezones

The API uses Java's built-in timezone support and accepts any valid IANA timezone ID. Common examples include:

### Americas
- `America/New_York` - Eastern Time
- `America/Chicago` - Central Time
- `America/Denver` - Mountain Time
- `America/Los_Angeles` - Pacific Time
- `America/Toronto` - Eastern Time (Canada)
- `America/Sao_Paulo` - Brazil

### Europe
- `Europe/London` - Greenwich Mean Time
- `Europe/Paris` - Central European Time
- `Europe/Berlin` - Central European Time
- `Europe/Moscow` - Moscow Time
- `Europe/Rome` - Central European Time

### Asia
- `Asia/Tokyo` - Japan Standard Time
- `Asia/Shanghai` - China Standard Time
- `Asia/Kolkata` - India Standard Time
- `Asia/Dubai` - Gulf Standard Time
- `Asia/Singapore` - Singapore Time

### Australia/Oceania
- `Australia/Sydney` - Australian Eastern Time
- `Australia/Melbourne` - Australian Eastern Time
- `Australia/Perth` - Australian Western Time
- `Pacific/Auckland` - New Zealand Time

### Special Zones
- `UTC` - Coordinated Universal Time
- `GMT` - Greenwich Mean Time

## Testing

The application includes comprehensive tests:

### Run All Tests
```bash
mvn test
```

### Run Specific Test Classes
```bash
# Unit tests for service layer
mvn test -Dtest=TimezoneDayServiceTest

# Controller tests
mvn test -Dtest=TimezoneDayControllerTest

# Integration tests
mvn test -Dtest=TimezoneDayApiIntegrationTest
```

### Test Coverage
- ✅ Service layer unit tests
- ✅ Controller layer tests
- ✅ Integration tests with embedded server
- ✅ Error handling tests
- ✅ Validation tests
- ✅ Multiple timezone support tests

## Configuration

### Application Properties

The application can be configured via `src/main/resources/application.properties`:

```properties
# Server Configuration
server.port=8080

# Logging Configuration
logging.level.com.example.timezone=INFO
logging.level.org.springframework.web=INFO

# JSON Serialization
spring.jackson.time-zone=UTC
spring.jackson.property-naming-strategy=SNAKE_CASE
```

## Project Structure

```
timezone-day-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/timezone/
│   │   │       ├── TimezoneDayApiApplication.java
│   │   │       ├── controller/
│   │   │       │   └── TimezoneDayController.java
│   │   │       ├── service/
│   │   │       │   └── TimezoneDayService.java
│   │   │       ├── dto/
│   │   │       │   └── DayResponse.java
│   │   │       └── exception/
│   │   │           └── GlobalExceptionHandler.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/example/timezone/
│               ├── service/
│               │   └── TimezoneDayServiceTest.java
│               ├── controller/
│               │   └── TimezoneDayControllerTest.java
│               └── integration/
│                   └── TimezoneDayApiIntegrationTest.java
├── pom.xml
└── README.md
```

## Architecture

### Layered Architecture
1. **Controller Layer**: Handles HTTP requests and responses
2. **Service Layer**: Contains business logic for timezone operations
3. **DTO Layer**: Data transfer objects for API responses
4. **Exception Handling**: Global exception handler for consistent error responses

### Key Components
- `TimezoneDayController`: REST controller with validation
- `TimezoneDayService`: Core service using `java.time` API
- `DayResponse`: Response DTO with timezone, day, and formatted datetime
- `GlobalExceptionHandler`: Centralized exception handling

## Error Handling

The API provides comprehensive error handling:

- **400 Bad Request**: Invalid timezone format or missing parameters
- **400 Validation Error**: Blank or empty timezone parameter
- **500 Internal Server Error**: Unexpected errors

All error responses include:
- `error`: Error type
- `message`: Descriptive error message
- `timestamp`: ISO 8601 timestamp

## Dependencies

- **Spring Boot 3.2.0**: Core framework
- **Spring Boot Starter Web**: REST API support
- **Spring Boot Starter Validation**: Input validation
- **Spring Boot Starter Test**: Testing framework
- **Java 17**: Language version

## Performance

- Lightweight: Minimal dependencies
- Fast: Uses efficient `java.time` API
- Scalable: Stateless REST design
- Memory Efficient: No timezone database duplication

## Best Practices

✅ **RESTful Design**: Follows REST principles
✅ **Input Validation**: Validates all inputs
✅ **Error Handling**: Comprehensive error responses
✅ **Testing**: Multiple layers of testing
✅ **Documentation**: Clear API documentation
✅ **Code Quality**: Clean, maintainable code
✅ **Java Best Practices**: Uses modern Java features

## License

This project is created for demonstration purposes.

## Contributing

This is a demonstration project. Feel free to use it as a reference for your own Spring Boot REST API projects.
