# Hands-on 6: REST - Country Web Service

## Scenario
Write a REST service that returns India country details loaded from
Spring XML configuration.

## Endpoint Details
- **Method:** GET
- **URL:** /country
- **Controller:** com.cognizant.spring_learn.controller.CountryController
- **Method:** getCountryIndia()
- **Response:** Country object as JSON

## Sample Response
{
  "code": "IN",
  "name": "India"
}

## Files Added
- `CountryController.java` - REST controller that loads the country
  bean from country.xml and returns it as a JSON response.

## Key Concepts
- **@RequestMapping("/country")** - Maps any HTTP request to /country
  URL to the getCountryIndia() method.
- **Bean to JSON conversion** - Spring Boot automatically includes
  Jackson library which converts the Country Java object into a JSON
  response. Each field in the Country class becomes a key in the JSON.
- **@RestController** - Ensures the return value is written directly
  to the HTTP response body as JSON.
- **ClassPathXmlApplicationContext** - Loads country.xml from the
  classpath and creates the Country bean with code=IN and name=India.

## How to run
mvn spring-boot:run

Then open: http://localhost:8083/country

## Output
See handson6-browser.png for execution screenshot.
