# Demo1 - Spring Boot WAR Application

An example Spring Boot application packaged as a WAR file that can be run standalone with `java -jar` or deployed on WildFly application server.

## Tech Stack

- Java 25
- Spring Boot 4.0.6 (BOM-managed)
- Log4j2 (logging)
- Lombok
- Jakarta Bean Validation
- SpringDoc OpenAPI (Swagger UI)

## Build

```bash
./mvnw clean package
```

This produces `target/demo1.war`.

## Run Standalone

```bash
java -jar target/demo1.war
```

The application starts on `http://localhost:8080/demo1`.

## Deploy on WildFly

1. Build the WAR file:
   ```bash
   ./mvnw clean package
   ```

2. Copy `target/demo1.war` to your WildFly deployment directory:
   ```bash
   cp target/demo1.war $WILDFLY_HOME/standalone/deployments/
   ```

3. Start WildFly:
   ```bash
   $WILDFLY_HOME/bin/standalone.sh
   ```

4. Access the application at `http://localhost:8080/demo1`.

### WildFly Notes

- A `jboss-deployment-structure.xml` is included under `src/main/webapp/WEB-INF/` to exclude WildFly's built-in logging subsystem, allowing the application to use its own Log4j2 configuration.
- Application logs are written to `$WILDFLY_HOME/standalone/log/demo1-app.log`.

## API Documentation

Once the application is running, access the API docs at:

- **Swagger UI**: [http://localhost:8080/demo1/swagger-ui.html](http://localhost:8080/demo1/swagger-ui.html)
- **OpenAPI JSON**: [http://localhost:8080/demo1/api-docs](http://localhost:8080/demo1/api-docs)

## Endpoints

| Method | Path          | Description                |
|--------|---------------|----------------------------|
| GET    | `/demo`       | Returns "Hello, World!"   |
| POST   | `/demo`       | Accepts a JSON request and returns a response DTO |

### POST /demo

**Request Body:**

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "message": "Hello"
}
```

| Field   | Required | Validation            |
|---------|----------|-----------------------|
| name    | Yes      | Must not be blank     |
| email   | Yes      | Must be a valid email |
| message | No       | -                     |

**Response:**

```json
{
  "name": "John Doe",
  "email": "john@example.com",
  "message": "Hello",
  "status": "SUCCESS",
  "timestamp": "2026-06-04T10:30:00"
}
```

