# Day 25 - Spring Boot Configuration and Profiles

## Objective
Build a Spring Boot application using the Web and Actuator starters, externalise three settings with `@ConfigurationProperties`, switch values using `dev` and `prod` profiles, and inspect auto-configuration with `--debug`.

## Technologies
- Java 17
- Spring Boot 3.5.7
- Spring Web
- Spring Boot Actuator
- Maven

## Three externalised settings
The `AppSettings` class maps these properties using the `app` prefix:
1. `app.application-name`
2. `app.support-email`
3. `app.max-bookings`

The values are kept outside Java code in:
- `application-dev.properties`
- `application-prod.properties`

## Run in development profile

From the project folder:

```powershell
mvn spring-boot:run "-Dspring-boot.run.profiles=dev"
```

Or run the packaged app:

```powershell
mvn clean package
java -jar target/day25-spring-boot-config-1.0.0.jar --spring.profiles.active=dev
```

Open:
- http://localhost:8080/
- http://localhost:8080/api/settings
- http://localhost:8080/actuator/health
- http://localhost:8080/actuator/configprops

Expected development values:
- applicationName: `Home Services Marketplace - DEVELOPMENT`
- supportEmail: `dev-support@example.com`
- maxBookings: `5`

## Run in production profile

Stop the running app with `Ctrl + C`, then run:

```powershell
mvn spring-boot:run "-Dspring-boot.run.profiles=prod"
```

Or:

```powershell
java -jar target/day25-spring-boot-config-1.0.0.jar --spring.profiles.active=prod
```

Expected production values:
- applicationName: `Home Services Marketplace`
- supportEmail: `support@example.com`
- maxBookings: `100`

## View the auto-configuration report

Run with the `--debug` application argument:

```powershell
mvn spring-boot:run "-Dspring-boot.run.profiles=dev" "-Dspring-boot.run.arguments=--debug"
```

Alternatively, after packaging:

```powershell
java -jar target/day25-spring-boot-config-1.0.0.jar --spring.profiles.active=dev --debug
```

In the console, find **CONDITIONS EVALUATION REPORT**. It lists:
- Positive matches: auto-configurations that were applied.
- Negative matches: auto-configurations that were not applied, often because a required class or property was absent.

For this app, look for web/MVC and actuator-related auto-configuration entries.

## Verify profile switching
1. Start with `dev` and open `/api/settings`.
2. Stop the app.
3. Start with `prod` and open `/api/settings`.
4. Compare the three values. No Java code changes are needed; only the active profile changes.

## Build and test

```powershell
mvn clean test
mvn clean package
```

## Important note
The `env` and `configprops` Actuator endpoints are exposed only in the development profile for learning/demo purposes. Do not expose sensitive Actuator endpoints publicly in a real production deployment.
