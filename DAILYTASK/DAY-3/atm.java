
package day3;

import java.util.Scanner;

public class ATM {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        final int CORRECT_PIN = 1234;
        double balance = 5000.0;

        // Store transaction history
        String[] transactions = new String[10];
        int transactionCount = 0;

        boolean authenticated = false;

        // 1. Allow only 3 PIN attempts
        for (int attempt = 1; attempt <= 3; attempt++) {

            System.out.print("Enter your 4-digit PIN: ");
            String pinInput = sc.nextLine();

            // Input validation
            if (!pinInput.matches("\\d{4}")) {
                System.out.println("Invalid PIN! Enter exactly 4 digits.");
                continue;
            }

            int pin = Integer.parseInt(pinInput);

            if (pin == CORRECT_PIN) {
                authenticated = true;
                System.out.println("\nLogin Successful!");
                break;
            } else {
                System.out.println("Incorrect PIN!");

                if (attempt < 3) {
                    System.out.println("Attempts remaining: "
                            + (3 - attempt));
                }
            }
        }

        // Stop if authentication fails
        if (!authenticated) {
            System.out.println("\nYour account is locked.");
            sc.close();
            return;
        }

        int choice;

        // 2. Display ATM menu using do-while
        do {

            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            String menuInput = sc.nextLine();

            // 3. Menu input validation
            if (!menuInput.matches("\\d+")) {
                System.out.println("Invalid input! Enter a number.");
                continue;
            }

            choice = Integer.parseInt(menuInput);

            // 4. Perform operations using switch
            switch (choice) {

                case 1:
                    System.out.println("Available Balance: Rs. " + balance);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    String depositInput = sc.nextLine();

                    if (!depositInput.matches("\\d+(\\.\\d+)?")) {
                        System.out.println("Invalid deposit amount!");
                        break;
                    }

                    double deposit = Double.parseDouble(depositInput);

                    if (deposit <= 0) {
                        System.out.println("Amount must be greater than zero.");
                    } else {
                        balance += deposit;

                        if (transactionCount < transactions.length) {
                            transactions[transactionCount++] =
                                    "Deposited: Rs. " + deposit;
                        }

                        System.out.println("Deposit Successful!");
                        System.out.println("Updated Balance: Rs. " + balance);
                    }
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    String withdrawInput = sc.nextLine();

                    if (!withdrawInput.matches("\\d+(\\.\\d+)?")) {
                        System.out.println("Invalid withdrawal amount!");
                        break;
                    }

                    double withdraw = Double.parseDouble(withdrawInput);

                    if (withdraw <= 0) {
                        System.out.println("Amount must be greater than zero.");
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient Balance!");
                    } else {
                        balance -= withdraw;

                        if (transactionCount < transactions.length) {
                            transactions[transactionCount++] =
                                    "Withdrawn: Rs. " + withdraw;
                        }

                        System.out.println("Withdrawal Successful!");
                        System.out.println("Remaining Balance: Rs. " + balance);
                    }
                    break;

                case 4:
                    System.out.println("\n======= MINI STATEMENT =======");

                    if (transactionCount == 0) {
                        System.out.println("No transactions available.");
                    } else {

                        // 5. Enhanced for loop
                        for (String transaction : transactions) {
                            if (transaction != null) {
                                System.out.println(transaction);
                            }
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using our ATM!");
                    break;

                default:
                    System.out.println("Invalid menu choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
