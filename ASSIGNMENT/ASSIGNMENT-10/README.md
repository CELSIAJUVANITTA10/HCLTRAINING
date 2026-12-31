# Assignment 10 — SOLID and Design Patterns

## 1. Single Responsibility Principle (SRP) Refactoring
A monolithic registration class that performs **input validation**, **database persistence**, and **email sending** violates SRP because it has three distinct reasons to change (validation rules, DB schema/ORM, and email provider).

Refactored into focused components:
- `StudentValidator`: validates `StudentRegistrationRequest`.
- `StudentRepository`: persistence abstraction.
- `EmailSender`: notification abstraction.
- `StudentRegistrationService`: coordinates the workflow via constructor injection.

## 2. Strategy Pattern & Constructor Injection
- `FeeDiscountStrategy` defines `applyDiscount(BigDecimal baseFee)` with two interchangeable implementations:
  - `MeritDiscountStrategy` (20% discount)
  - `SiblingDiscountStrategy` (10% discount)
- `StudentRegistrationService` receives `StudentValidator`, `StudentRepository`, `EmailSender`, and `FeeDiscountStrategy` via **constructor injection**, depending on abstractions rather than concrete implementations.

## 3. Appropriate Use Cases for Common Patterns
- **Factory**: Creating different `PaymentGateway` implementations (`RazorpayGateway`, `StripeGateway`) based on configuration or payment mode.
- **Adapter**: Wrapping a legacy or third-party SMS/email SDK behind our clean `NotificationSender` interface.
- **Repository**: Abstracting database queries and persistence (`StudentRepository`, `InvoiceRepository`) away from business services.
- **Builder**: Constructing complex immutable DTOs or `Invoice` objects with many optional fields (discounts, late fees, tax, due date).

## 4. Why Unnecessary Patterns Hurt Maintainability
Introducing a pattern without a real design need adds extra interfaces, factories, and indirection. Developers must jump through multiple files to trace simple logic, onboarding slows down, and simple changes require editing several boilerplate classes instead of one straightforward method.
