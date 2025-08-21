# LinkedIn Profile Searcher

A Spring Boot application that searches for LinkedIn profiles of alumni from specified educational institutions using the PhantomBuster API.

## Features

- RESTful API for searching alumni profiles
- PostgreSQL database integration
- PhantomBuster API integration (mock implementation included)
- Comprehensive unit tests with JUnit and Mockito
- Input validation and error handling

## API Endpoints

### Search Alumni Profiles
```
POST /api/alumni/search
Content-Type: application/json

{
  "university": "MIT",
  "designation": "Software Engineer",
  "passoutYear": 2020
}
```

### Get All Alumni Profiles
```
GET /api/alumni/all
```

## Setup Instructions

1. **Database Setup**
   ```sql
   CREATE DATABASE alumni_db;
   ```

2. **Configuration**
   Update `src/main/resources/application.properties` with your PostgreSQL credentials:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/alumni_db
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Build and Run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. **Testing with Postman**
   - Import the provided Postman collection
   - Test the endpoints at `http://localhost:8080`

## Running Tests

```bash
mvn test
```

## Architecture

- **Entity Layer**: JPA entities for data persistence
- **Repository Layer**: Spring Data JPA repositories
- **Service Layer**: Business logic and PhantomBuster integration
- **Controller Layer**: REST API endpoints
- **DTO Layer**: Data transfer objects for API requests/responses

## PhantomBuster Integration

The current implementation includes a mock PhantomBuster service. To integrate with the actual PhantomBuster API:

1. Add PhantomBuster API credentials to application.properties
2. Implement HTTP client calls in `PhantomBusterService`
3. Handle API rate limits and error responses

## Error Handling

The application includes comprehensive error handling:
- Input validation using Bean Validation
- Custom exception handling
- Standardized API response format