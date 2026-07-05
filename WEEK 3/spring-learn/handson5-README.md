# Hands-on 5: Hello World RESTful Web Service

## Scenario
Write a REST service in the spring-learn application that returns
"Hello World!!" using Spring Web Framework.

## Endpoint Details
- **Method:** GET
- **URL:** /hello
- **Controller:** com.cognizant.spring_learn.controller.HelloController
- **Method:** sayHello()
- **Response:** Hello World!!

## Files Added
- `HelloController.java` - REST controller with @RestController and
  @GetMapping("/hello") annotations that returns "Hello World!!".
- `application.properties` - Updated with server.port=8083.

## Key Concepts
- **@RestController** - Marks the class as a REST controller. Combines
  @Controller and @ResponseBody, so the return value of each method
  is written directly to the HTTP response body.
- **@GetMapping("/hello")** - Maps HTTP GET requests to /hello URL
  to the sayHello() method.
- **HTTP Headers** - Metadata sent with every HTTP request/response.
  Visible in Chrome DevTools Network tab.

## How to run
mvn spring-boot:run

Then open: http://localhost:8083/hello

## Output
See handson5-browser.png for execution screenshot.
