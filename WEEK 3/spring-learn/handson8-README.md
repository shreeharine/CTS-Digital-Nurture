# Hands-on 8: JWT Authentication Service

## Scenario
Create an authentication service that accepts user credentials via
Basic Auth and returns a JWT token.

## Endpoint Details
- **Method:** GET
- **URL:** /authenticate
- **Controller:** com.cognizant.spring_learn.controller.AuthController
- **Request:** Basic Auth header with username and password
- **Response:** JWT token as JSON

## Sample Request
curl -s -u user:pwd http://localhost:8090/authenticate

## Sample Response
{"token":"eyJhbGciOiJIUzI1NiJ9..."}

## Files Added
- AuthController.java - REST controller that reads Authorization
  header, decodes Basic Auth credentials, and returns a JWT token.
- JwtUtil.java - Utility class that generates JWT tokens using
  JJWT library with HS256 algorithm.
- SecurityConfig.java - Spring Security configuration that permits
  /authenticate endpoint and sets up in-memory user credentials.
- CountryService.java - Service class that loads country list from
  country.xml and filters by code using Java Stream.
- CountryController.java - Updated to add getCountry() method with
  @GetMapping and @PathVariable.

## Key Concepts
- JWT - A compact self-contained token for authentication containing
  subject, issued-at, and expiration claims signed with a secret key.
- Basic Auth - Credentials sent as Base64 encoded string in the
  Authorization header.
- Spring Security - Handles authentication and authorization.
- BCryptPasswordEncoder - Hashes passwords securely.
- InMemoryUserDetailsManager - Stores user credentials in memory.

## How to run
mvn spring-boot:run

Then open: http://localhost:8090/authenticate
Enter username: user, password: pwd

## Output
See handson8-browser.png for execution screenshot.
