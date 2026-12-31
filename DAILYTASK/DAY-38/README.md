# Day 38 — SOLID Principles & Design Patterns

A Java 21 + Spring Boot 3.4 Maven practice project containing five deliberately flawed SOLID examples, their refactored designs, and a payment module demonstrating Strategy, Factory, Adapter, and Builder.

## Requirements
- JDK 21
- Maven 3.9+ (or use your IDE's Maven support)

## Run and test
```bash
mvn clean test
mvn spring-boot:run
```

The tests are the acceptance checks. The app starts on `http://localhost:8080`.

## Payment API
Send a request to `POST http://localhost:8080/api/payments`:
```json
{
  "provider": "UPI",
  "amount": 250.00,
  "reference": "ORDER-1001"
}
```
Supported providers: `CARD`, `UPI`, `GATEWAY`. The `GATEWAY` provider uses a local fake third-party SDK; no real payment is made. The response is a receipt JSON object.

## Part A — SOLID Clinic
Start with `solid/violations`. For each sample, identify the principle being broken before reading the corresponding refactor.

| Sample | Violation | Why it is a problem | Refactor |
|---|---|---|---|
| `SrpViolation` | Single Responsibility | Calculation, formatting, and persistence change for different reasons | `SrpInvoice`, `InvoiceFormatter`, `InvoiceRepository` |
| `OcpViolation` | Open/Closed | Adding a discount requires editing an if/else method | `DiscountPolicy`, `StudentDiscount`, `FestivalDiscount` |
| `LspViolation` | Liskov Substitution | Square overrides setters and breaks Rectangle's independent width/height contract | `Shape`, `Rectangle`, `Square` |
| `IspViolation` | Interface Segregation | Basic printer must implement scan/fax it cannot support | Small `Printer` and `Scanner` interfaces |
| `DipViolation` | Dependency Inversion | High-level service creates a concrete database class | `OrderStore` abstraction injected into `OrderService` |

### Practice challenge
For each violation:
1. Write the SOLID principle name.
2. Explain the exact line or design decision causing the violation.
3. State one consequence for testing or future changes.
4. Explain how the refactored version fixes it.
5. Add one extra implementation without modifying existing high-level code.

## Part B — Pattern Lab: payment module

### 1. Strategy — `PaymentStrategy`
Each provider implements the same `pay(amount, reference)` contract. `CardPaymentStrategy`, `UpiPaymentStrategy`, and `GatewayPaymentAdapter` can be substituted at runtime.

### 2. Factory + Spring bean map — `PaymentProviderFactory`
Spring injects all `PaymentStrategy` beans into `Map<String, PaymentStrategy>`. The bean names (`CARD`, `UPI`, `GATEWAY`) become map keys. The factory selects one by provider name and reports unsupported providers clearly. This avoids a long provider `if/else` chain.

### 3. Adapter — `GatewayPaymentAdapter`
The fake vendor class exposes `makeCharge(customerToken, rupees)`, which does not match our application's interface. The adapter implements `PaymentStrategy` and translates our method call to the vendor method. It is deliberately fake and does not connect to a payment network.

### 4. Builder — `ReceiptBuilder`
A fluent builder creates a `Receipt` with readable chained calls and validates required values before building. `receiptId` and `createdAt` have defaults; provider, positive amount, and payment reference are required.

### Request flow
```text
POST /api/payments
       |
PaymentController
       |
PaymentService
       |
PaymentProviderFactory ---- Map<String, PaymentStrategy>
       |                         | CARD / UPI / GATEWAY
       |                         v
       |                   Selected Strategy
       |                         |
       |                  Gateway Adapter (if GATEWAY)
       |                         |
       |                  Fake ThirdPartyGateway
       v
ReceiptBuilder -> Receipt -> JSON response
```

## Suggested learning order
1. Open each violation class and predict its problem.
2. Compare it with the refactored classes.
3. Run `mvn clean test` and inspect the test names.
4. Trace a `UPI` request through controller → service → factory → strategy → builder.
5. Change the request provider to `GATEWAY` and inspect the adapter.
6. Add a `WalletPaymentStrategy` bean named `WALLET`; verify the factory can select it without changing the factory.

## Notes
- This is a learning/demo project, not production payment software.
- The fake gateway only returns a string; it never charges money.
- The example uses constructor injection and small interfaces to keep dependencies testable.
