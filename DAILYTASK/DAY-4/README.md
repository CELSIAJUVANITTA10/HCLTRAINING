# Day 4 – Bank Account Management System

## Objective
Develop a Bank Account Management System using Core Java concepts such as constructors, constructor chaining, encapsulation, validation, object comparison, and method overriding.

## Concepts Covered

- **Encapsulation:** Using private fields to protect account details.
- **Static Variable:** Maintaining a common account counter.
- **Final Variable:** Ensuring that the account number cannot be changed.
- **Constructor Overloading:** Creating objects using default, parameterized, and overloaded constructors.
- **Constructor Chaining:** Reusing constructors with `this()`.
- **Data Validation:** Validating account holder names, deposits, and withdrawals.
- **Getters:** Accessing private account information.
- **equals():** Comparing bank accounts based on account numbers.
- **hashCode():** Generating hash codes based on account numbers.
- **toString():** Displaying account information in a readable format.
- **Exception Handling:** Throwing `IllegalArgumentException` for invalid inputs.

## Implementation

The `BankAccount` class contains:

1. A default constructor that assigns the holder name as "Unknown".
2. A name-based constructor that initializes the balance to zero.
3. A parameterized constructor that accepts the holder name and initial balance.
4. A deposit method with amount and overflow validation.
5. A withdrawal method that checks the available balance.
6. Overridden `equals()`, `hashCode()`, and `toString()` methods.

## Bug Fix

The original withdrawal condition was:

`if (amount < balance)`

This prevented withdrawal of the exact available balance.

Corrected condition:

`if (amount <= balance)`

This allows customers to withdraw the entire available balance.

## Expected Result

- Creates bank accounts using three different constructors.
- Displays account details.
- Performs deposit and withdrawal operations.
- Compares accounts using `equals()`.
- Displays hash codes for account objects.

## How to Compile and Run

```bash
javac BankAccount.java
java BankAccount
```

## Conclusion

Successfully implemented a Bank Account Management System using Core Java OOP principles, constructor overloading, encapsulation, validation, and Object class method overriding.