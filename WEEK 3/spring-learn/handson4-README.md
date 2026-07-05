# Hands-on 4 - Spring Core: Load Country from Spring Configuration XML

## Objective
Configure a `Country` bean in a Spring XML configuration file, load it using `ApplicationContext`, and display its details — demonstrating Spring's IoC (Inversion of Control) container and setter-based dependency injection.

## Files Added/Modified (within the existing `spring-learn` project)

```
spring-learn/
├── src/main/java/com/cognizant/spring_learn/
│   ├── Country.java                  (new)
│   └── SpringLearnApplication.java   (updated - added displayCountry())
├── src/main/resources/
│   ├── country.xml                   (new)
│   └── application.properties        (updated - enabled DEBUG logging)
```

## Country.java

```java
package com.cognizant.spring_learn;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Country {

	private static final Logger logger = LoggerFactory.getLogger(Country.class);

	private String code;
	private String name;

	public Country() {
		logger.debug("Inside Country Constructor.");
	}

	public String getCode() {
		logger.debug("Inside getCode() method.");
		return code;
	}

	public void setCode(String code) {
		logger.debug("Inside setCode() method. Value: {}", code);
		this.code = code;
	}

	public String getName() {
		logger.debug("Inside getName() method.");
		return name;
	}

	public void setName(String name) {
		logger.debug("Inside setName() method. Value: {}", name);
		this.name = name;
	}

	@Override
	public String toString() {
		return "Country [code=" + code + ", name=" + name + "]";
	}
}
```

## country.xml

```xml
<?xml version="1.0" encoding="UTF-8"?>
<beans xmlns="http://www.springframework.org/schema/beans"
       xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
       xsi:schemaLocation="http://www.springframework.org/schema/beans
       http://www.springframework.org/schema/beans/spring-beans.xsd">

    <bean id="country" class="com.cognizant.spring_learn.Country">
        <property name="code" value="IN" />
        <property name="name" value="India" />
    </bean>

</beans>
```

## displayCountry() method (added to SpringLearnApplication.java)

```java
public static void displayCountry() {
    ApplicationContext context = new ClassPathXmlApplicationContext("country.xml");
    Country country = context.getBean("country", Country.class);
    LOGGER.debug("Country : {}", country.toString());
}
```

Called from `main()` after `SpringApplication.run()`.

## Output

```
Inside Country Constructor.
Inside setCode() method. Value: IN
Inside setName() method. Value: India
Country : Country [code=IN, name=India]
```

![Country Output](./screenshots/handson4-country-output.png)

## SME Explanation

### bean tag, id, class, property, name, value

| Element | Purpose |
|---|---|
| `<bean>` | Tells Spring to create and manage an object — the "recipe" for one bean in the container |
| `id` | The unique name used to reference this bean later, e.g. `getBean("country", ...)` |
| `class` | The fully qualified class name Spring instantiates via reflection |
| `<property>` | Represents one field to inject using **setter injection** |
| `name` (inside property) | Must match the property/setter name (`code` → `setCode()`) |
| `value` | The literal value injected (used for Strings, primitives); `ref` is used instead for referencing other beans |

### ApplicationContext vs ClassPathXmlApplicationContext

- **ApplicationContext** — The core Spring interface representing the IoC container. Responsible for creating, wiring, and managing the lifecycle of all beans. It's an interface — never instantiated directly.
- **ClassPathXmlApplicationContext** — A concrete implementation that loads bean definitions from an XML file located on the classpath. Since `country.xml` sits in `src/main/resources`, it gets copied to `target/classes` during the build, making it accessible on the classpath by filename alone.

### What happens when context.getBean() is invoked

1. Spring looks up the bean definition matching the given `id` in its internal registry (built when the XML was parsed during context creation)
2. Checks if an instance already exists — for singleton-scoped beans (Spring's default scope), the same cached instance is returned
3. If not yet created, Spring instantiates the class using its no-argument constructor
4. Applies all `<property>` values via their respective setter methods (dependency injection)
5. Returns the fully configured bean, cast to the requested type

## Result
- Spring successfully loaded `country.xml`, created the `Country` bean, injected values via setters, and displayed the object correctly.
- Debug logs confirm the exact order of operations: constructor → setCode() → setName() → toString() output.

## Learnings
- How Spring XML-based configuration defines and wires beans
- Difference between constructor injection and setter injection (this exercise uses setter injection)
- Role of `ApplicationContext` as Spring's IoC container
- Internal steps Spring performs during `getBean()` resolution
