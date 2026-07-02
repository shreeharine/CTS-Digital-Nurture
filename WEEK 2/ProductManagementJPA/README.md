# Product Management JPA Example

## Spring Data JPA - Product Management

### Scenario
A simple product management system that saves, retrieves, and deletes
product records from an in-memory H2 database using Spring Data JPA.

### Files
- `pom.xml` – Maven config with Spring Boot Data JPA and H2.
- `application.properties` – Database and JPA configuration.
- `Product.java` – JPA entity class mapped to the PRODUCT table.
- `ProductRepository.java` – Spring Data JPA repository that provides
  CRUD operations automatically without writing any SQL.
- `ProductManagementApp.java` – Main Spring Boot application that
  demonstrates save, findAll, findById and delete operations.

### Key Concepts
- **@Entity** – Marks Product class as a JPA entity (database table).
- **@Id** – Marks the primary key field.
- **@GeneratedValue** – Auto-generates the ID value.
- **JpaRepository** – Provides built-in CRUD methods automatically.
- **H2** – In-memory database, no installation needed.
- **spring.jpa.show-sql=true** – Prints SQL queries to console so
  you can see what JPA is doing behind the scenes.

### How to run
\`\`\`
mvn spring-boot:run
\`\`\`

### Output
See `output.png` for the execution screenshot.