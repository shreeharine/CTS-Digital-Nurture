# Mockito Example

## Exercise 1: Mocking and Stubbing

### Scenario
Test a service that depends on an external API using Mockito to mock
the external API and stub its methods, so tests run without needing
a real external connection.

### Files
- `pom.xml` – Maven configuration with JUnit 5 and Mockito dependencies.
- `ExternalApi.java` – Interface representing the external API.
- `MyService.java` – Service class that depends on ExternalApi.
- `MyServiceTest.java` – Test class using Mockito to mock and stub
  the ExternalApi.

### Key Concepts
- **Mock** – A fake object that replaces a real dependency in tests.
  Created using `Mockito.mock(ExternalApi.class)`.
- **Stub** – Telling the mock what to return when a method is called.
  Done using `when(mockApi.getData()).thenReturn("Mock Data")`.
- **Verify** – Confirming that a method was actually called during
  the test. Done using `verify(mockApi, times(1)).getData()`.

### How to run
\`\`\`
mvn test
\`\`\`

### Output
See `output.png` for the execution screenshot.

1 test ran with 0 failures and 0 errors.