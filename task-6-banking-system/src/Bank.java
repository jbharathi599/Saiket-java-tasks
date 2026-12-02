import java.util.ArrayList;
import java.util.List;

/**
 * Bank.java
 * Keeps all the accounts in a list and handles creating accounts,
 * finding accounts and transferring money.
 */
public class Bank {

    public static final int SAVINGS = 1;
    public static final int CURRENT = 2;

    private final List<Account> accounts = new ArrayList<>();
    private int nextAccountNumber = 1001;

    /**
     * Creates a new account and adds it to the bank.
     * @throws IllegalArgumentException if the details are not valid
     */
    public Account createAccount(String holderName, int type, double openingBalance) {
        if (holderName == null || holderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        if (Double.isNaN(openingBalance) || Double.isInfinite(openingBalance) || openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }

        Account account;
        if (type == SAVINGS) {
            if (openingBalance < SavingsAccount.MINIMUM_BALANCE) {
                throw new IllegalArgumentException("A savings account needs an opening balance of at least Rs. "
                        + String.format("%.2f", SavingsAccount.MINIMUM_BALANCE) + ".");
            }
            account = new SavingsAccount(nextAccountNumber, holderName.trim(), openingBalance);
        } else if (type == CURRENT) {
            account = new CurrentAccount(nextAccountNumber, holderName.trim(), openingBalance);
        } else {
            throw new IllegalArgumentException("Invalid account type.");
        }

        accounts.add(account);
        nextAccountNumber++;
        return account;
    }

    /** Returns the account with the given number, or null if there is no such account. */
    public Account findAccount(int accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }

    /**
     * Moves money from one account to another.
     * @throws InsufficientFundsException if the sender does not have enough balance
     * @throws IllegalArgumentException if an account is not found or the details are wrong
     */
    public void transfer(int fromNumber, int toNumber, double amount) throws InsufficientFundsException {
        if (fromNumber == toNumber) {
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        }

        Account from = findAccount(fromNumber);
        Account to = findAccount(toNumber);

        if (from == null || to == null) {
            throw new IllegalArgumentException("Account not found.");
        }

        // withdraw first: if it fails, nothing changes in either account
        from.withdraw(amount, "Transfer to " + toNumber);
        to.deposit(amount, "Transfer from " + fromNumber);
    }

    public boolean hasAccounts() {
        return !accounts.isEmpty();
    }
}
