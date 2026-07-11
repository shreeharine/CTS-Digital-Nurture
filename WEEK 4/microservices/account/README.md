# Account Microservice

## Week 4: Microservices - Account Service

### Scenario
A standalone Spring Boot microservice that handles bank account
details. Returns dummy account information based on account number.

### Endpoint Details
- **Method:** GET
- **URL:** /accounts/{number}
- **Controller:** com.cognizant.account.controller.AccountController
- **Response:** Account details as JSON

### Sample Response
{
  "number": "00987987973432",
  "type": "savings",
  "balance": 234343
}

### Key Concepts
- **Microservice** - A small, independent service that handles one
  specific business function. Here it handles only account operations.
- **@RestController** - Marks the class as a REST controller.
- **@GetMapping** - Maps GET requests to the method.
- **@PathVariable** - Extracts the account number from the URL.
- **Port 8080** - Default port for this microservice.

### How to run
mvn spring-boot:run

Then open: http://localhost:8080/accounts/00987987973432

### Output
See output.png for execution screenshot.
