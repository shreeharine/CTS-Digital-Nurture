# Loan Microservice

## Week 4: Microservices - Loan Service

### Scenario
A standalone Spring Boot microservice that handles loan details.
Returns dummy loan information based on loan number. Runs on port
8081 so it can run alongside the Account microservice on port 8080.

### Endpoint Details
- **Method:** GET
- **URL:** /loans/{number}
- **Controller:** com.cognizant.loan.controller.LoanController
- **Response:** Loan details as JSON

### Sample Response
{
  "number": "H00987987972342",
  "type": "car",
  "loan": 400000,
  "emi": 3258,
  "tenure": 18
}

### Key Concepts
- **Microservice** - A small independent service handling only loan
  operations, completely separate from the account service.
- **server.port=8081** - Custom port to avoid conflict with the
  account service running on port 8080.
- **Independent deployment** - Each microservice has its own pom.xml,
  its own Spring Boot application, and runs as a completely separate
  process.

### How to run
mvn spring-boot:run

Then open: http://localhost:8081/loans/H00987987972342

Note: Account service runs on port 8080, Loan service runs on 8081.
Both can run simultaneously as independent microservices.

### Output
See output.png for execution screenshot.
