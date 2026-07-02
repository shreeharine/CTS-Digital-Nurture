# Maven Library Management

## Exercise 4: Creating and Configuring a Maven Project

### Scenario
Set up a new Maven project for the library management application
and add Spring dependencies with Maven Compiler Plugin configuration.

### Files
- `pom.xml` – Maven configuration with Spring Context, Spring AOP,
  and Spring WebMVC dependencies, and Maven Compiler Plugin set to
  Java 1.8.

### Dependencies Added
| Dependency | Purpose |
|---|---|
| `spring-context` | Core Spring IoC and DI support |
| `spring-aop` | Aspect Oriented Programming support |
| `spring-webmvc` | Spring MVC web framework support |

### Maven Compiler Plugin
Configured to use Java source and target version **1.8**, ensuring
the project compiles with Java 8 compatibility.

### How to verify the configuration
\`\`\`
mvn validate
\`\`\`
This checks that the pom.xml is correct and all dependencies are
resolvable without actually compiling any code.