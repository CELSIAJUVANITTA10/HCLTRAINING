# DAY-6: Order Processor with Custom Exception Handling

## Objective
Develop an Order Processing System using Java custom exceptions and exception handling mechanisms.

## Concepts Covered

- **Custom Checked Exception:** Create `InsufficientStockException` by extending `Exception`.
- **Custom Unchecked Exception:** Create `InvalidQuantityException` by extending `RuntimeException`.
- **Exception Handling:** Use `try-catch` blocks to handle errors.
- **Exception Chaining:** Preserve the original cause of an exception.
- **Multi-Catch:** Handle multiple exception types in a single catch block.
- **Finally Block:** Perform audit logging whether an order succeeds or fails.

## Program Features

1. Maintains product stock details.
2. Processes orders after validating product availability.
3. Throws an exception when stock is insufficient.
4. Rejects invalid quantities such as zero or negative values.
5. Handles products that do not exist.
6. Uses exception chaining to retain the root cause.
7. Records order attempts using the `finally` block.

## Expected Output
See `output.txt` for the program output.

## Learning Outcome
Understood checked and unchecked exceptions, custom exception creation, exception chaining, multi-catch, and the use of `finally` in Java.