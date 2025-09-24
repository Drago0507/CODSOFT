package ATMProject;

import java.util.ArrayList;
import java.util.List;

public class BankAccount {
    private String accountHolder;
    private int accountNumber;
    private double balance;
    private String pin;
    private List<String> transactionHistory;

    // Constructor
    public BankAccount(String accountHolder, int accountNumber, double initialBalance, String pin) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.pin = pin;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with balance: $" + initialBalance);
    }

    // Withdraw money
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrew $" + amount + " | Balance: $" + balance);
            return true;
        }
        return false;
    }

    // Deposit money
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactionHistory.add("Deposited $" + amount + " | Balance: $" + balance);
            return true;
        }
        return false;
    }

    // Check balance
    public double getBalance() {
        return balance;
    }

    // Verify PIN
    public boolean verifyPin(String inputPin) {
        return this.pin.equals(inputPin);
    }

    // Get account info
    public String getAccountInfo() {
        return "Account Holder: " + accountHolder +
               "\nAccount Number: " + accountNumber +
               "\nBalance: $" + String.format("%.2f", balance);
    }

    // Get transaction history
    public List<String> getTransactionHistory() {
        return transactionHistory;
    }
}
