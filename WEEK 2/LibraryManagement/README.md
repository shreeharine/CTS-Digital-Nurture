# Library Management - Spring Application

## Exercise 1: Configuring a Basic Spring Application

### Scenario
A web application for managing a library uses the Spring Framework
to handle backend operations with dependency injection via XML
configuration.

### Files
- `pom.xml` – Maven config with Spring Core and Spring Context dependencies.
- `applicationContext.xml` – Spring XML configuration that defines
  BookRepository and BookService beans and injects the repository
  into the service.
- `BookRepository.java` – Repository class that handles saving and
  finding books.
- `BookService.java` – Service class that uses BookRepository to
  perform business operations.
- `LibraryManagementApp.java` – Main class that loads the Spring
  context and tests the beans.

### Key Concepts
- **Spring Bean** – An object managed by the Spring container,
  defined in applicationContext.xml.
- **Dependency Injection** – Spring injects BookRepository into
  BookService via the property tag in XML.
- **ApplicationContext** – The Spring container that reads the XML
  config and manages all beans.

### How to run
\`\`\`
mvn compile exec:java '-Dexec.mainClass=com.library.LibraryManagementApp'
\`\`\`

### Output
See `output.png` for the execution screenshot.