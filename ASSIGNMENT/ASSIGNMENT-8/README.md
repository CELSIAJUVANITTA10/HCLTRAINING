# Assignment 8 — Backend Testing and Code Quality

## 1. Test Suite Summary
- **Total Tests**: 13 (`Tests run: 13, Failures: 0, Errors: 0, Skipped: 0`)
  - `GradeCalculatorTest`: 8 parameterized tests (boundaries `0, 49, 50, 74, 75, 100` via `@CsvSource`, plus `-1, 101` via `@ValueSource`).
  - `StudentServiceTest`: 3 Mockito unit tests (`@Mock StudentRepository`, `ArgumentCaptor<Student>`, `verify(..., never())`).
  - `GradeControllerMockMvcTest`: 2 `@WebMvcTest` MockMvc tests (`200 OK` and `400 Bad Request`).

## 2. JaCoCo Code Coverage Report
Generated at `HCL assignment/Assignment8/target/site/jacoco/index.html` (and `jacoco.xml`):
- **Instruction**: `120 / 128` (**93.75%**)
- **Branch**: `11 / 12` (**91.67%**)
- **Line**: `28 / 30` (**93.33%**)
- **Method**: `10 / 11` (**90.91%**)
- **Class**: `5 / 5` (**100%**)

### What Code Coverage Proves — and Does Not Prove
- **What it proves**: Which instructions, branches, lines, and methods were executed during the test run, helping spot untested paths (such as missing error-handling branches or dead code).
- **What it does NOT prove**:
  - That the assertions are meaningful or that business requirements are actually verified (a test with no assertions can still achieve 100% coverage).
  - That edge cases, concurrency issues, or real database/network integration work (mocked dependencies only test interactions, not real SQL or HTTP).

## 3. Code-Quality Scan & Severity Classification
No local SonarQube server is running in this environment, so a formal SonarQube scan was not executed. To run against a SonarQube server:
```bash
mvn test sonar:sonar -Dsonar.host.url=<SONAR_URL> -Dsonar.token=<SONAR_TOKEN>
```

Standard SonarQube severity classification used for triaging findings:
- **Blocker / Critical**: Security vulnerabilities, hardcoded secrets, null-pointer dereferences, resource leaks.
- **Major**: High cyclomatic complexity, duplicated logic, improper exception handling, missing validation.
- **Minor**: Naming convention issues, unused imports/variables, minor style/formatting smells.
- **Info**: Informational suggestions (e.g., TODO comments).
