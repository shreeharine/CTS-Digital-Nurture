# Singleton Pattern Example

## Exercise 1: Implementing the Singleton Pattern

### Scenario
A logging utility class needs to have only one instance throughout the
application lifecycle, to keep logging consistent across the app.

### Files
- `Logger.java` – Singleton class with a private constructor and a static
  `getInstance()` method that always returns the same object.
- `LoggerTest.java` – Test class that calls `getInstance()` multiple times
  and confirms all references point to the same object.

### How it works
1. `Logger`'s constructor is `private`, so it can't be called with `new Logger()` outside the class.
2. A `private static Logger instance` variable holds the one and only object.
3. `getInstance()` creates the object only the first time (when `instance` is `null`). Every call after that just returns the same object.

### How to run
\`\`\`
javac Logger.java LoggerTest.java
java LoggerTest
\`\`\`

### Output
See `output.png` for the execution screenshot.

"Logger instance created." prints only once even though `getInstance()`
is called three times, which proves only one object is ever created.