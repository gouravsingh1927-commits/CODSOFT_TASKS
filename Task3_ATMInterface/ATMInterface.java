package Task3_ATMInterface;

import java.util.Scanner;

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = Math.max(initialBalance, 0);
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}

class ATM {
    private final BankAccount account;
    private final Scanner scanner;

    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== Welcome to the ATM ===");
        boolean running = true;

        while (running) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    handleDeposit();
                    break;
                case 3:
                    handleWithdrawal();
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select an option from 1 to 4.");
            }
        }
        scanner.close();
    }

    private void checkBalance() {
        System.out.printf("Current Balance: %.2f%n", account.getBalance());
    }

    private void handleDeposit() {
        System.out.print("Enter amount to deposit: ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid amount entered.");
            scanner.next();
            return;
        }
        double amount = scanner.nextDouble();
        if (account.deposit(amount)) {
            System.out.printf("Successfully deposited %.2f. New balance: %.2f%n",
                    amount, account.getBalance());
        } else {
            System.out.println("Deposit failed. Amount must be greater than 0.");
        }
    }

    private void handleWithdrawal() {
        System.out.print("Enter amount to withdraw: ");
        if (!scanner.hasNextDouble()) {
            System.out.println("Invalid amount entered.");
            scanner.next();
            return;
        }
        double amount = scanner.nextDouble();
        if (account.withdraw(amount)) {
            System.out.printf("Successfully withdrew %.2f. Remaining balance: %.2f%n",
                    amount, account.getBalance());
        } else if (amount <= 0) {
            System.out.println("Withdrawal failed. Amount must be greater than 0.");
        } else {
            System.out.printf("Withdrawal failed. Insufficient balance (Available: %.2f).%n",
                    account.getBalance());
        }
    }
}

public class ATMInterface {
    public static void main(String[] args) {
        BankAccount userAccount = new BankAccount(1000.00); // Starting balance
        ATM atm = new ATM(userAccount);
        atm.start();
    }
}
    

