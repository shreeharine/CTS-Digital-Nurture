# Hands-on 3 - Spring Web Project using Maven

## Objective
Create a Spring Boot web project using Spring Initializr, build it with Maven, and understand the core project structure, annotations, and configuration.

## Project Details
- **Tool used:** Spring Initializr ([start.spring.io](https://start.spring.io))
- **Group:** com.cognizant
- **Artifact:** spring-learn
- **Packaging:** Jar
- **Java version:** 17
- **Dependencies:** Spring Web, Spring Boot DevTools

## Steps Performed

1. Generated the project on [start.spring.io](https://start.spring.io) with the above configuration.
2. Downloaded and extracted the project into:
   ```
   CTS-Digital-Nurture/WEEK 3/spring-learn
   ```
3. Opened the project in **VS Code** (with the Extension Pack for Java and Spring Boot Extension Pack installed).
4. Built the project using Maven:
   ```
   mvn clean package
   ```
5. Verified the build completed successfully (`BUILD SUCCESS`) with all tests passing.
6. Added SLF4J logging to `SpringLearnApplication.java` to trace the application startup.
7. Ran the application and confirmed the embedded Tomcat server started on port 8080.

## Build Output

![Build Success](./screenshots/handson3-build-success.png)

## Project Structure

```
spring-learn/
├── pom.xml
├── src/
│   ├── main/
│   │   ├── java/com/cognizant/spring_learn/
│   │   │   └── SpringLearnApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/cognizant/spring_learn/
│           └── SpringLearnApplicationTests.java
└── target/
    └── spring-learn-0.0.1-SNAPSHOT.jar
```

### Folder purposes
- **src/main/java** — application source code (main class, controllers, services, etc.)
- **src/main/resources** — configuration files (`application.properties`), static assets, templates
- **src/test/java** — test classes; includes the auto-generated `SpringLearnApplicationTests` which verifies the Spring context loads correctly

## SpringLearnApplication.java

```java
package com.cognizant.spring_learn;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringLearnApplication {

    private static final Logger logger = LoggerFactory.getLogger(SpringLearnApplication.class);

    public static void main(String[] args) {
        logger.info("Starting SpringLearnApplication...");
        SpringApplication.run(SpringLearnApplication.class, args);
        logger.info("SpringLearnApplication started successfully.");
    }
}
```

### What main() does
`SpringApplication.run()` bootstraps the entire Spring application context — it creates the `ApplicationContext`, registers all beans, starts the embedded Tomcat server (from `spring-boot-starter-web`), and wires all components together.

## @SpringBootApplication Annotation

This is a meta-annotation combining three annotations:

| Annotation | Purpose |
|---|---|
| `@SpringBootAutoConfiguration` | Auto-configures beans based on dependencies present on the classpath (e.g. auto-configures embedded Tomcat + Spring MVC because `spring-boot-starter-web` is present) |
| `@ComponentScan` | Scans the current package and sub-packages for `@Component`, `@Service`, `@Repository`, `@Controller` classes and registers them as Spring beans |
| `@Configuration` | Marks the class as a source of bean definitions |

## pom.xml Overview

| Section | Purpose |
|---|---|
| `<parent>` | Inherits from `spring-boot-starter-parent`, which manages dependency versions centrally |
| `<groupId>` / `<artifactId>` / `<version>` | Unique project coordinates |
| `spring-boot-starter-web` | Provides Spring MVC, embedded Tomcat, Jackson (JSON) support |
| `spring-boot-devtools` | Enables auto-restart on code changes during development |
| `spring-boot-starter-test` | Provides JUnit 5, Mockito, and Spring Test utilities |
| `spring-boot-maven-plugin` | Enables `mvn spring-boot:run` and packages the app as an executable jar |

### Dependency Hierarchy
Viewed via the Maven panel in VS Code (or `mvn dependency:tree` in the terminal). Key observation: a single dependency like `spring-boot-starter-web` pulls in many transitive dependencies (`spring-webmvc`, `spring-web`, `tomcat-embed-core`, `jackson-databind`, etc.) automatically — this is the value of Maven starters.

## Result
- Build Status: **BUILD SUCCESS**
- Tests: 1 run, 0 failures, 0 errors
- Application started successfully on port 8080, confirmed via console logs

## Learnings
- How Spring Initializr scaffolds a Spring Boot project
- Role of `@SpringBootApplication` and how it bundles configuration, auto-configuration, and component scanning
- Maven project structure and dependency management via `pom.xml`
- How to build and run a Spring Boot application via command line and VS Code
