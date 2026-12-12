# Day 24 – Notification Lab

A Spring Boot / Spring Core practice project demonstrating:
- `NotificationSender` interface with Email and SMS implementations.
- Constructor injection.
- `@Primary` to select Email as the default implementation.
- `@Qualifier` to explicitly select the SMS implementation.
- Bean lifecycle logging using `@PostConstruct` and `@PreDestroy`.
- Singleton and prototype scopes, compared using `System.identityHashCode()`.

## Requirements
- JDK 17+
- Maven 3.6+

## Run
From this folder:

```bash
mvn clean package
mvn spring-boot:run
```

Or run the generated JAR:

```bash
java -jar target/day24-notification-lab-1.0.0.jar
```

## Expected observations
1. `NotificationService` receives the Email sender because Email is marked `@Primary`.
2. The explicitly qualified SMS sender is also injected and used.
3. The same singleton bean is returned twice, so its identity hash codes match.
4. Two prototype lookups return different instances, so their identity hash codes should differ.
5. Spring invokes lifecycle callbacks for managed singleton beans at startup and shutdown. Prototype beans are created and initialized by Spring, but Spring does not manage their destruction callbacks after handing them to the caller.

## Important annotations
| Annotation | Purpose |
|---|---|
| `@Component` | Registers a class as a Spring bean |
| `@Service` | Registers a service-layer bean |
| `@Primary` | Makes one implementation the default when multiple candidates match |
| `@Qualifier` | Selects a bean by its qualifier/name |
| `@Scope("singleton")` | One shared instance per Spring container |
| `@Scope("prototype")` | A new instance for each bean lookup |
| `@PostConstruct` | Runs after dependency injection and bean initialization |
| `@PreDestroy` | Runs before Spring destroys a managed bean |

## Project structure

```text
src/main/java/com/hcl/day24/
  Day24Application.java
  notification/
    NotificationSender.java
    EmailNotificationSender.java
    SmsNotificationSender.java
    NotificationService.java
  lifecycle/
    LifecycleLogger.java
  scope/
    SingletonTracker.java
    PrototypeTracker.java
    ScopeDemoRunner.java
```
