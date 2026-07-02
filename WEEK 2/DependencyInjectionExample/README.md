# Dependency Injection Example

## Exercise 2: Implementing Dependency Injection

### Scenario
Manage dependencies between BookService and BookRepository using
Spring's IoC (Inversion of Control) and DI (Dependency Injection).

### Files
- `pom.xml` – Maven config with Spring Core and Spring Context.
- `applicationContext.xml` – XML config that wires BookRepository
  into BookService using the property tag (setter injection).
- `BookRepository.java` – Repository class injected into BookService.
- `BookService.java` – Service class with a setter method that Spring
  calls to inject BookRepository automatically.
- `LibraryManagementApp.java` – Main class that loads the Spring
  context and verifies dependency injection is working.

### Key Concepts
- **IoC (Inversion of Control)** – Instead of BookService creating
  its own BookRepository object, Spring creates and manages both
  objects and connects them together.
- **Setter Injection** – Spring calls `setBookRepository()` on
  BookService to inject the BookRepository bean. This is configured
  via the `<property>` tag in applicationContext.xml.
- **Bean Wiring** – The `ref="bookRepository"` in the XML tells
  Spring which bean to inject into BookService.

### How to run
\`\`\`
mvn compile exec:java '-Dexec.mainClass=com.library.LibraryManagementApp'
\`\`\`

### Output
See `output.png` for the execution screenshot.