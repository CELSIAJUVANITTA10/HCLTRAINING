# Day 17 – Maven

## 1. Objective
To understand and implement Maven for Java project management and build automation.

## 2. Technologies Used
- Java 17
- Apache Maven 3.10.2
- JUnit 5
- Visual Studio Code

## 3. Maven Project Structure
```text
DAY-17/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/com/hcl/assignment4/
    │       ├── Student.java
    │       └── StudentApp.java
    └── test/
        └── java/com/hcl/assignment4/
            └── StudentTest.java
```

## 4. External Dependency
JUnit Jupiter 5.10.2 is used for unit testing.

It helps execute automated test cases and verify application functionality.

## 5. Maven Build Lifecycle

The following Maven commands were executed:

```powershell
mvn clean
mvn compile
mvn test
mvn package
mvn clean package
```

- **clean:** Removes previously generated build files.
- **compile:** Compiles Java source files.
- **test:** Executes unit tests.
- **package:** Creates the JAR file.

## 6. Test Results
Three JUnit test cases were executed successfully.

- Tests run: 3
- Failures: 0
- Errors: 0

## 7. JAR Execution

```powershell
java -jar target/student-management-1.0-SNAPSHOT.jar
```

The Student Management application executed successfully.

## 8. Conclusion
Successfully created a Maven project, configured dependencies, executed Maven lifecycle phases, performed unit testing and generated an executable JAR file.
