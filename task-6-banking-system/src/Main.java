import java.util.Scanner;

/**
 * Main.java
 * Shows the menu, takes input from the user and handles the exceptions.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Bank bank = new Bank();

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("      BASIC BANKING SYSTEM");
        System.out.println("=================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    showTransactionHistory();
                    break;
                case 6:
                    transfer();
                    break;
                case 0:
                    System.out.println("Thank you for banking with us. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a number from 0 to 6.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n----------- MENU -----------");
        System.out.println("1. Create account");
        System.out.println("2. Deposit money");
        System.out.println("3. Withdraw money");
        System.out.println("4. Check balance");
        System.out.println("5. Transaction history");
        System.out.println("6. Transfer money");
        System.out.println("0. Exit");
        System.out.println("----------------------------");
    }

    private static void createAccount() {
        System.out.print("Enter the account holder's name: ");
        String name = scanner.nextLine();

        System.out.println("Account type:");
        System.out.println("1. Savings (minimum balance Rs. " + SavingsAccount.MINIMUM_BALANCE + ")");
        System.out.println("2. Current (overdraft limit Rs. " + CurrentAccount.OVERDRAFT_LIMIT + ")");
        int type = readInt("Choose the account type: ");
        double openingBalance = readAmount("Enter the opening deposit: ");

        try {
            Account account = bank.createAccount(name, type, openingBalance);
            System.out.println("Account created successfully!");
            System.out.println("Your account number is " + account.getAccountNumber());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deposit() {
        Account account = askForAccount("Enter the account number: ");
        if (account == null) {
            return;
        }
        double amount = readAmount("Enter the amount to deposit: ");

        try {
            account.deposit(amount);
            System.out.println("Deposit successful. New balance: Rs. " + String.format("%.2f", account.getBalance()));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void withdraw() {
        Account account = askForAccount("Enter the account number: ");
        if (account == null) {
            return;
        }
        double amount = readAmount("Enter the amount to withdraw: ");

        try {
            account.withdraw(amount);
            System.out.println("Withdrawal successful. New balance: Rs. " + String.format("%.2f", account.getBalance()));
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void checkBalance() {
        Account account = askForAccount("Enter the account number: ");
        if (account != null) {
            System.out.println(account);
        }
    }

    private static void showTransactionHistory() {
        Account account = askForAccount("Enter the account number: ");
        if (account == null) {
            return;
        }

        System.out.println("\nTransaction history for account " + account.getAccountNumber()
                + " (" + account.getHolderName() + ")");
        System.out.println(String.format("%-20s %-22s %-13s %s", "Date & Time", "Description", "Amount", "Balance"));
        System.out.println("-------------------------------------------------------------------------");
        for (Transaction t : account.getTransactions()) {
            System.out.println(t);
        }
    }

    private static void transfer() {
        if (!bank.hasAccounts()) {
            System.out.println("No accounts yet. Please create an account first.");
            return;
        }

        int fromNumber = readInt("Enter your account number: ");
        int toNumber = readInt("Enter the account number to send money to: ");
        double amount = readAmount("Enter the amount to transfer: ");

        try {
            bank.transfer(fromNumber, toNumber, amount);
            System.out.println("Transfer successful.");
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /** Asks for an account number and returns the account, or null if it is not found. */
    private static Account askForAccount(String message) {
        if (!bank.hasAccounts()) {
            System.out.println("No accounts yet. Please create an account first.");
            return null;
        }

        int number = readInt(message);
        Account account = bank.findAccount(number);
        if (account == null) {
            System.out.println("Error: Account not found.");
        }
        return account;
    }

    /** Keeps asking until the user enters a whole number. */
    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    /** Keeps asking until the user enters a proper amount. */
    private static double readAmount(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (Double.isNaN(value) || Double.isInfinite(value)) {
                    System.out.println("Invalid input. Please enter a proper amount.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a numeric amount.");
            }
        }
    }
}
