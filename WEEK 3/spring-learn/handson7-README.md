# Hands-on 7: REST - Get Country Based on Country Code

## Scenario
Write a REST service that returns a specific country based on country
code passed as a path variable. The matching is case insensitive.

## Endpoint Details
- **Method:** GET
- **URL:** /countries/{code}
- **Controller:** com.cognizant.spring_learn.controller.CountryController
- **Method:** getCountry(String code)
- **Service:** com.cognizant.spring_learn.service.CountryService
- **Response:** Matching Country object as JSON

## Sample Requests and Responses
- http://localhost:8083/countries/in  -> {"code":"IN","name":"India"}
- http://localhost:8083/countries/us  -> {"code":"US","name":"United States"}
- http://localhost:8083/countries/de  -> {"code":"DE","name":"Germany"}
- http://localhost:8083/countries/jp  -> {"code":"JP","name":"Japan"}

## Files Added/Modified
- `CountryService.java` - Service class that loads country list from
  country.xml and filters by code using Java Stream with equalsIgnoreCase.
- `CountryController.java` - Updated to add getCountry() method with
  @GetMapping and @PathVariable.
- `country.xml` - Updated to include all 4 countries as a list bean.

## Key Concepts
- **@GetMapping("/countries/{code}")** - Maps GET requests with a
  path variable to the getCountry() method.
- **@PathVariable** - Extracts the country code from the URL path
  and passes it as a method parameter.
- **@Service** - Marks CountryService as a Spring service component,
  allowing it to be injected with @Autowired.
- **@Autowired** - Injects CountryService into CountryController
  automatically by Spring.
- **Lambda/Stream** - Used to iterate through the country list and
  find the matching country using equalsIgnoreCase() for case
  insensitive matching.

## How to run
mvn spring-boot:run

Then open: http://localhost:8083/countries/in

## Output
See handson7-browser.png for execution screenshot.
