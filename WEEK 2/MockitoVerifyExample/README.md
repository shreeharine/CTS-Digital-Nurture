# Mockito Verify Example

## Exercise 2: Verifying Interactions

### Scenario
Ensure that a method is called with specific arguments by verifying
interactions on a mock object using Mockito.

### Files
- `pom.xml` – Maven configuration with JUnit 5 and Mockito dependencies.
- `ExternalApi.java` – Interface representing the external API.
- `MyService.java` – Service class that depends on ExternalApi.
- `MyServiceTest.java` – Test class that verifies getData() is called
  on the mock when fetchData() is invoked on MyService.

### Key Concepts
- **Mock** – A fake object replacing a real dependency.
  Created using `Mockito.mock(ExternalApi.class)`.
- **Verify** – Confirms that a specific method was actually called
  on the mock during the test.
  Done using `verify(mockApi).getData()`.
- The difference from Exercise 1 (stubbing) is that here we are not
  telling the mock what to return — we are only checking that the
  right method got called at all.

### How to run
\`\`\`
mvn test
\`\`\`

### Output
See `output.png` for the execution screenshot.

1 test ran with 0 failures and 0 errors.