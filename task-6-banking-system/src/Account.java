import java.util.ArrayList;
import java.util.List;

/**
 * Account.java
 * Parent class for all accounts. It has the common details and the
 * deposit and withdraw methods. SavingsAccount and CurrentAccount extend it.
 */
public abstract class Account {

    private final int accountNumber;
    private final String holderName;
    private double balance;
    private final List<Transaction> transactions = new ArrayList<>();

    public Account(int accountNumber, String holderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = openingBalance;
        transactions.add(new Transaction("Account opened", openingBalance, balance));
    }

    /** Name of the account type, for example "Savings". */
    public abstract String getAccountType();

    /** The lowest balance this type of account is allowed to have. */
    public abstract double getMinimumAllowedBalance();

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void deposit(double amount) {
        deposit(amount, "Deposit");
    }

    public void deposit(double amount, String description) {
        checkAmount(amount);
        balance += amount;
        transactions.add(new Transaction(description, amount, balance));
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        withdraw(amount, "Withdrawal");
    }

    public void withdraw(double amount, String description) throws InsufficientFundsException {
        checkAmount(amount);

        if (balance - amount < getMinimumAllowedBalance()) {
            throw new InsufficientFundsException("Insufficient funds. Your " + getAccountType()
                    + " account cannot go below Rs. " + String.format("%.2f", getMinimumAllowedBalance())
                    + ". Current balance: Rs. " + String.format("%.2f", balance));
        }

        balance -= amount;
        transactions.add(new Transaction(description, -amount, balance));
    }

    /** The amount must be a proper number greater than zero. */
    private void checkAmount(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }

    @Override
    public String toString() {
        return getAccountType() + " Account | No: " + accountNumber + " | Holder: " + holderName
                + " | Balance: Rs. " + String.format("%.2f", balance);
    }
}
