import java.util.Scanner;

/**
 * Demonstrates encapsulation through a simple bank account.
 * Uses double for a small OOP example, not for real currency calculations.
 */
public class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        if (!Double.isFinite(initialBalance) || initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance must be finite and non-negative.");
        }

        balance = initialBalance;
    }

    // Rejects invalid deposits, overflow, and amounts too small to change the balance.
    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }

        double updatedBalance = balance + amount;
        if (!Double.isFinite(updatedBalance) || updatedBalance <= balance) {
            return false;
        }

        balance = updatedBalance;
        return true;
    }

    // Returns false for non-finite, non-positive or unaffordable withdrawals.
    public boolean withdraw(double amount) {
        if (!Double.isFinite(amount) || amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Initial balance: ");
        double initialBalance = sc.nextDouble();

        if (!Double.isFinite(initialBalance) || initialBalance < 0) {
            System.out.println("Initial balance must be finite and non-negative.");
            sc.close();
            return;
        }

        BankAccount account = new BankAccount(initialBalance);

        System.out.print("Deposit amount: ");
        double depositAmount = sc.nextDouble();
        System.out.println("Deposit successful: " + account.deposit(depositAmount));

        System.out.print("Withdrawal amount: ");
        double withdrawal = sc.nextDouble();

        System.out.println("Withdrawal successful: " + account.withdraw(withdrawal));
        System.out.println("Current balance: " + account.getBalance());
        sc.close();
    }
}
