# Timezone API - Spring Boot REST Service

A Spring Boot REST API that returns the current day of the week for a given timezone.

## Features

- REST endpoint that accepts timezone as query parameter
- Returns current day of the week for the specified timezone
- Proper error handling for invalid/unsupported timezones
- Uses Java's built-in `java.time` package
- Spring Boot 3.2.0 with Java 17

## Endpoint Specification

### GET /api/day

**Query Parameter:**
- `timezone` (required) - Valid timezone ID (e.g., "America/New_York", "Europe/London")

**Response (Success):**
```json
{
  "timezone": "America/New_York",
  "day": "Friday"
}
```

**Response (Error - Invalid Timezone):**
```json
{
  "error": "Invalid timezone",
  "status": "400",
  "message": "Invalid timezone: Invalid/Timezone"
}
```

## Examples

```bash
# Get day for New York timezone
curl http://localhost:8080/api/day?timezone=America/New_York

# Get day for London timezone  
curl http://localhost:8080/api/day?timezone=Europe/London

# Get day for Tokyo timezone
curl http://localhost:8080/api/day?timezone=Asia/Tokyo

# Invalid timezone (returns error)
curl http://localhost:8080/api/day?timezone=Invalid/Timezone
```

## Building and Running

### Prerequisites
- Java 17+
- Maven 3.8+

### Build
```bash
mvn clean package
```

### Run
```bash
java -jar target/timezone-api-1.0-SNAPSHOT.jar
```

The application will start on port 8080 by default.

### Run Tests
```bash
mvn test
```

## Project Structure

```
src/main/java/com/example/
├── TimezoneApiApplication.java       # Main Spring Boot application
├── controller/
│   └── TimezoneController.java        # REST controller
└── exception/
    └── GlobalExceptionHandler.java    # Exception handling

src/main/resources/
└── application.properties              # Configuration

src/test/java/com/example/controller/
└── TimezoneControllerTest.java        # Unit tests
```

## Implementation Details

### TimezoneController
- Uses `@RestController` and `@GetMapping` annotations
- Accepts timezone as `@RequestParam`
- Uses `java.time.ZonedDateTime` and `java.time.ZoneId` for timezone handling
- Returns day of week in full English name (e.g., "Monday", "Tuesday")

### Error Handling
- `GlobalExceptionHandler` handles `IllegalArgumentException` for invalid timezones
- Returns 400 Bad Request for invalid timezone IDs
- Returns 500 Internal Server Error for other exceptions

### Dependencies
- Spring Boot Starter Web (REST support)
- Spring Boot Starter Test (testing support)
- Java 17 (required for java.time package)

## Supported Timezones

The API supports all timezone IDs recognized by Java's `ZoneId` class. Some examples:

- `America/New_York`
- `America/Los_Angeles`
- `Europe/London`
- `Europe/Paris`
- `Asia/Tokyo`
- `Asia/Shanghai`
- `Australia/Sydney`
- `UTC`

For a complete list, see: https://docs.oracle.com/javase/8/docs/api/java/time/ZoneId.html

## Configuration

The application can be configured via `src/main/resources/application.properties`:

```properties
# Server port
server.port=8080

# Application name
spring.application.name=timezone-api
```

## License

This project is licensed under the MIT License.
