
import java.util.Objects;

public class BankAccount {

    // 1. Private fields
    private static int counter = 1000;

    private final int accountNumber;
    private String holderName;
    private double balance;

    // 2. Constructor 1: Default constructor
    public BankAccount() {
        this("Unknown");
    }

    // 3. Constructor 2: Name constructor
    public BankAccount(String holderName) {
        this(holderName, 0.0);
    }

    // 4. Constructor 3: Parameterized constructor
    public BankAccount(String holderName, double balance) {

        if (holderName == null || holderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid holder name");
        }

        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Invalid initial balance");
        }

        this.accountNumber = ++counter;
        this.holderName = holderName;
        this.balance = balance;
    }

    // 5. Getters
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    // 6. Deposit method with validation
    public void deposit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount");
        }

        if (balance > Double.MAX_VALUE - amount) {
            throw new IllegalArgumentException("Balance overflow");
        }

        balance += amount;

        System.out.println("Deposit successful!");
    }

    // 7. Withdrawal method with intentional bug
    public boolean withdraw(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }

        // INTENTIONAL BUG: Fix using debugger
        if (amount < balance) {

            balance -= amount;

            System.out.println("Withdrawal successful!");

            return true;
        }

        System.out.println("Insufficient balance!");

        return false;
    }

    // 8. equals() method
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof BankAccount)) {
            return false;
        }

        BankAccount other = (BankAccount) obj;

        return accountNumber == other.accountNumber;
    }

    // 9. hashCode() method
    @Override
    public int hashCode() {
        return Objects.hash(accountNumber);
    }

    // 10. toString() method
    @Override
    public String toString() {

        return "Account Number: " + accountNumber
                + "\nHolder Name: " + holderName
                + "\nBalance: Rs. " + balance;
    }

    // 11. Main method
    public static void main(String[] args) {

        // Creating objects using three constructors
        BankAccount account1 = new BankAccount();

        BankAccount account2 = new BankAccount("Arun");

        BankAccount account3 = new BankAccount("Priya", 1500);

        System.out.println("===== ACCOUNT DETAILS =====");

        System.out.println(account1);
        System.out.println();

        System.out.println(account2);
        System.out.println();

        System.out.println(account3);

        // Deposit
        System.out.println("\n===== DEPOSIT =====");

        account3.deposit(500);

        System.out.println("Current Balance: Rs. "
                + account3.getBalance());

        // Withdrawal
        System.out.println("\n===== WITHDRAWAL =====");

        account3.withdraw(2000);

        // Updated balance
        System.out.println("\n===== UPDATED BALANCE =====");

        System.out.println("Balance: Rs. "
                + account3.getBalance());

        // equals() demonstration
        System.out.println("\n===== EQUALS TEST =====");

        BankAccount anotherAccount =
                new BankAccount("Priya", 2000);

        System.out.println(
                "Are accounts equal? "
                + account3.equals(anotherAccount)
        );

        // hashCode() demonstration
        System.out.println("\n===== HASH CODE =====");

        System.out.println("Account 1: " + account1.hashCode());

        System.out.println("Account 2: " + account2.hashCode());

        System.out.println("Account 3: " + account3.hashCode());
    }
}
