# Day 35 — Best Coding Practices: Refactoring Kata

## Goal
Refactor a tightly coupled order-processing **god method** into small, testable classes while preserving observable behaviour. This sample is self-contained because no trainer-provided source file was attached.

## Scenario
An order contains items, a customer membership level, and a delivery choice. Processing validates the order, calculates discounts and tax, checks stock, determines shipping, and creates a receipt.

## Project structure
- `legacy/LegacyOrderProcessor.java` — intentionally procedural baseline. Treat this as the trainer's god-method example.
- `domain/` — immutable input/output models.
- `service/` — focused validation, pricing, stock, shipping, receipt and orchestration classes.
- `OrderProcessor.java` — clean entry point that composes the focused classes.
- `OrderProcessorCharacterizationTest.java` — runs the same scenarios against legacy and refactored implementations and checks exact output equality.
- `OrderProcessorTest.java` — focused unit tests for important rules.

## Run
Requires JDK 17+ and Maven.

```bash
mvn test
```

Expected: all tests pass.

## Refactoring approach
1. Run the existing tests first; they describe current behaviour.
2. Identify responsibilities inside the god method.
3. Extract validation, discount, tax, stock, shipping and receipt formatting.
4. Keep the public `process(Order)` contract unchanged.
5. Compare legacy and refactored output for the same inputs.
6. Add focused tests around each extracted rule.
7. Remove the legacy implementation only after the trainer confirms it is no longer needed.

## Important
The legacy and refactored implementations intentionally use the same business rules. Do not “improve” a rule during refactoring; behaviour changes should be a separate, reviewed change. Currency is represented as `BigDecimal` and rounded to two decimal places using `HALF_UP`.
