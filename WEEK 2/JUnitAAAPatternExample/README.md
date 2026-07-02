# JUnit AAA Pattern Example

## Exercise 4: Arrange-Act-Assert Pattern, Test Fixtures, Setup and Teardown

### Scenario
Organize JUnit tests using the Arrange-Act-Assert (AAA) pattern and
use @Before and @After annotations for setup and teardown methods.

### Files
- `pom.xml` – Maven configuration with JUnit 4.13.2 dependency.
- `BankAccount.java` – Class with deposit and withdraw methods used
  as the subject under test.
- `BankAccountTest.java` – Test class using AAA pattern with setup
  and teardown methods.

### AAA Pattern Explained
- **Arrange** – Set up the data and conditions needed for the test.
- **Act** – Call the method being tested.
- **Assert** – Verify the result is what was expected.

### Annotations Used
- `@Before` – Runs before each test method to set up a fresh
  `BankAccount` object so tests don't affect each other.
- `@After` – Runs after each test method to clean up by setting
  the account to null.
- `@Test` – Marks each method as a test case.

### How to run
\`\`\`
mvn test
\`\`\`

### Output
See `output.png` for the execution screenshot.

4 tests ran with 0 failures and 0 errors.