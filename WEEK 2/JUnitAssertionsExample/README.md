# JUnit Assertions Example

## Exercise 3: Assertions in JUnit

### Scenario
Use different JUnit assertions to validate test results and understand
how each assertion type works.

### Files
- `pom.xml` – Maven configuration with JUnit 4.13.2 dependency.
- `AssertionsTest.java` – Test class demonstrating 5 different
  JUnit assertion types.

### Assertions Used
| Assertion | Purpose |
|---|---|
| `assertEquals(expected, actual)` | Checks two values are equal |
| `assertTrue(condition)` | Checks condition is true |
| `assertFalse(condition)` | Checks condition is false |
| `assertNull(object)` | Checks object is null |
| `assertNotNull(object)` | Checks object is not null |

### How to run
\`\`\`
mvn test
\`\`\`

### Output
See `output.png` for the execution screenshot.

1 test ran with 0 failures and 0 errors.