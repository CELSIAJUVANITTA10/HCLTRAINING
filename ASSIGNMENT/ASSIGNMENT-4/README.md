# HCL Assignment 4 – Maven, IDE, Debugging and Stack Trace Analysis

## 1. Project Overview
This project demonstrates a Student Management System developed using Java and Maven.

## 2. Technologies Used
- Java 17
- Apache Maven 3.10.2
- JUnit 5
- Visual Studio Code

## 3. Project Structure
```text
ASSIGNMENT-4/
├── pom.xml
├── README.md
├── src/
│   ├── main/java/com/hcl/assignment4/
│   │   ├── Student.java
│   │   └── StudentApp.java
│   └── test/java/com/hcl/assignment4/
│       └── StudentTest.java
├── evidence/
└── target/
```

## 4. External Dependency
JUnit Jupiter 5.10.2 is used for unit testing.

It helps verify student details and grade calculation automatically.

## 5. Maven Commands
```powershell
mvn clean
mvn compile
mvn test
mvn package
mvn clean package
```

## 6. Debugging and Logical Error
An intentional logical error was introduced in the grade calculation:

```java
else if (marks > 75)
```

Using a breakpoint and inspecting the marks variable, the issue was identified.

**Correction:**
```java
else if (marks >= 75)
```

After correction, a student with 75 marks correctly received Grade B.

## 7. Stack Trace Analysis
An intentional NullPointerException was created by calling `length()` on a null String.

**Exception:** NullPointerException

**Cause:** The `studentName` variable was null.

**Location:** StudentApp.java, line 26 (line number may change).

**Resolution:** Initialized the String with a valid value before calling `length()`.

## 8. Run the Application
```powershell
java -jar target/student-management-1.0-SNAPSHOT.jar
```

## 9. Test Results
All three JUnit test cases passed successfully.

Maven build completed successfully.
