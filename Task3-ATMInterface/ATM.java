package ATMProject;

import java.util.Scanner;

public class ATM {
    private BankAccount userAccount;
    private Scanner scanner;

    public ATM(BankAccount account, Scanner scanner) {
        this.userAccount = account;
        this.scanner = scanner;
    }

    // Display menu
    public void showMenu() {
        System.out.println("\n===== ATM MENU =====");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Account Information");
        System.out.println("5. Transaction History");
        System.out.println("6. Exit");
        System.out.print("Choose option (1-6): ");
    }

    // PIN verification with limited attempts
    public boolean verifyUser() {
        int attempts = 3;
        while (attempts > 0) {
            System.out.print("Enter your 4-digit PIN: ");
            String inputPin = scanner.next();
            if (userAccount.verifyPin(inputPin)) {
                System.out.println("✅ PIN verified successfully!");
                return true;
            } else {
                attempts--;
                System.out.println("❌ Invalid PIN! Attempts left: " + attempts);
            }
        }
        System.out.println("⚠️ Too many failed attempts. Account locked.");
        return false;
    }

    // ATM operation loop
    public void start() {
        if (!verifyUser()) return;

        boolean running = true;
        while (running) {
            showMenu();

            if (!scanner.hasNextInt()) {
                System.out.println("⚠️ Invalid input! Please enter a number.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    System.out.printf("💰 Current Balance: $%.2f%n", userAccount.getBalance());
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: $");
                    if (scanner.hasNextDouble()) {
                        double depositAmount = scanner.nextDouble();
                        if (userAccount.deposit(depositAmount)) {
                            System.out.printf("✅ Deposited: $%.2f%n", depositAmount);
                        } else {
                            System.out.println("❌ Invalid deposit amount!");
                        }
                    } else {
                        System.out.println("⚠️ Please enter a valid number.");
                        scanner.next();
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: $");
                    if (scanner.hasNextDouble()) {
                        double withdrawAmount = scanner.nextDouble();
                        if (userAccount.withdraw(withdrawAmount)) {
                            System.out.printf("✅ Withdrawn: $%.2f%n", withdrawAmount);
                        } else {
                            System.out.println("❌ Withdrawal failed! Check balance or amount.");
                        }
                    } else {
                        System.out.println("⚠️ Please enter a valid number.");
                        scanner.next();
                    }
                    break;

                case 4:
                    System.out.println(userAccount.getAccountInfo());
                    break;

                case 5:
                    System.out.println("📜 Transaction History:");
                    for (String record : userAccount.getTransactionHistory()) {
                        System.out.println("- " + record);
                    }
                    break;

                case 6:
                    running = false;
                    System.out.println("🙏 Thank you for using our ATM. Goodbye!");
                    break;

                default:
                    System.out.println("⚠️ Invalid option! Please choose 1-6.");
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount account = new BankAccount("Digvijay Patil", 123456789, 1000.0, "2025");
        ATM atm = new ATM(account, scanner);
        atm.start();
        scanner.close();
    }
}
