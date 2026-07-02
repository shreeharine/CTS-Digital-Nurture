# Logging Example

## Exercise 1: Logging Error Messages and Warning Levels

### Scenario
Demonstrate logging error messages and warning levels in a Java
application using SLF4J with Logback as the logging implementation.

### Files
- `pom.xml` – Maven configuration with SLF4J and Logback dependencies.
- `LoggingExample.java` – Java class that logs messages at different
  levels using SLF4J.

### Logging Levels Used
| Level | Purpose |
|---|---|
| `logger.error()` | Serious problems requiring immediate attention |
| `logger.warn()` | Potentially harmful situations |
| `logger.info()` | General informational messages |
| `logger.debug()` | Detailed debugging information |

### Key Concepts
- **SLF4J** – Simple Logging Facade for Java. It's an API that sits
  on top of any logging framework (like Logback or Log4j).
- **Logback** – The actual logging implementation that processes and
  outputs the log messages.
- **LoggerFactory.getLogger()** – Creates a logger tied to the
  specific class, so log output shows which class produced it.

### How to run
\`\`\`
mvn compile exec:java -Dexec.mainClass="com.logging.LoggingExample"
\`\`\`

### Output
See `output.png` for the execution screenshot.