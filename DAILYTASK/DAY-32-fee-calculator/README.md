# Day 32 – FeeCalculator Parameterized Tests

## Objective
Test a `FeeCalculator` using JUnit 5, including normal values, boundaries, and invalid inputs.

## Business rules
- Fee rate: 2% of the supplied amount.
- Minimum fee: 1.00.
- Maximum fee: 50.00.
- Result is rounded to 2 decimal places using `HALF_UP`.
- `null` and negative amounts throw `IllegalArgumentException`.

## Test coverage
The parameterized test uses eight `@CsvSource` cases:
1. `0.01` → `1.00` (minimum fee)
2. `10.00` → `1.00` (minimum fee)
3. `50.00` → `1.00` (minimum fee)
4. `100.00` → `2.00` (normal calculation)
5. `125.50` → `2.51` (decimal calculation)
6. `1000.00` → `20.00` (normal calculation)
7. `2500.00` → `50.00` (maximum fee)
8. `3000.00` → `50.00` (maximum fee cap)

Two additional tests verify null and negative inputs.

## Run
Requires Java 17 and Maven.

```powershell
mvn clean test
```

Expected: 10 successful test executions (8 parameterized invocations + 2 exception tests).
