/**
 * CurrentAccount.java
 * A current account can go below zero up to the overdraft limit.
 */
public class CurrentAccount extends Account {

    public static final double OVERDRAFT_LIMIT = 5000.0;

    public CurrentAccount(int accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public String getAccountType() {
        return "Current";
    }

    @Override
    public double getMinimumAllowedBalance() {
        return -OVERDRAFT_LIMIT;
    }
}
