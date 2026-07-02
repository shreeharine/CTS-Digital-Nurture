# JUnit Example

## Exercise 1: Setting Up JUnit

### Scenario
Set up JUnit in a Java Maven project and write unit tests to verify
the correctness of a simple Calculator class.

### Project Structure
JUnitExample/
├── pom.xml
└── src/
├── main/
│   └── java/
│       └── com/junit/
│           └── Calculator.java
└── test/
└── java/
└── com/junit/
└── CalculatorTest.java

### Files
- `pom.xml` – Maven configuration file that includes the JUnit 4.13.2
  dependency.
- `Calculator.java` – Simple class with add, subtract, multiply and
  divide methods.
- `CalculatorTest.java` – JUnit test class with 5 test cases covering
  all Calculator methods including divide by zero.

### JUnit Annotations Used
- `@Before` – Runs before each test to set up the Calculator object.
- `@Test` – Marks a method as a test case.
- `@Test(expected = ...)` – Verifies that a specific exception is thrown.
- `assertEquals` – Checks that the expected and actual values match.

### How to run
\`\`\`
mvn test
\`\`\`

### Output
See `output.png` for the execution screenshot.

All 5 tests passed with 0 failures and 0 errors.