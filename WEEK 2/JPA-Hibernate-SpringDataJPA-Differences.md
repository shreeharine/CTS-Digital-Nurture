# JPA vs Hibernate vs Spring Data JPA - Key Differences

### 1. JPA (Java Persistence API)
- JPA is a **specification** (a set of rules/interfaces), not an implementation.
- It defines how Java objects should be mapped to relational database tables.
- JPA itself cannot do anything on its own — it needs an implementation to work.
- Key annotations: `@Entity`, `@Id`, `@GeneratedValue`, `@Column`, `@Table`.

### 2. Hibernate
- Hibernate is the most popular **implementation** of the JPA specification.
- It does the actual work of converting Java objects to SQL queries and back.
- Hibernate can be used with or without JPA — it has its own native API too.
- It handles things like connection pooling, caching, lazy loading, etc.

### 3. Spring Data JPA
- Spring Data JPA is a **Spring abstraction layer on top of JPA/Hibernate**.
- It eliminates boilerplate code by providing ready-made CRUD operations.
- You just extend `JpaRepository<Entity, ID>` and Spring generates the
  implementation automatically.
- Supports custom query methods by method naming conventions,
  e.g. `findByName(String name)` automatically generates the correct SQL.

### Summary Table

| Feature | JPA | Hibernate | Spring Data JPA |
|---|---|---|---|
| Type | Specification | Implementation | Abstraction Layer |
| Can work alone? | No | Yes | No (needs JPA + Hibernate) |
| Boilerplate code | High | Medium | Very Low |
| Custom queries | Via JPQL | Via HQL/SQL | Via method names or @Query |

### In Simple Words
- **JPA** = The rulebook
- **Hibernate** = The worker who follows the rulebook
- **Spring Data JPA** = The manager who tells the worker what to do