/**
 * SavingsAccount.java
 * A savings account must always keep a minimum balance.
 */
public class SavingsAccount extends Account {

    public static final double MINIMUM_BALANCE = 500.0;

    public SavingsAccount(int accountNumber, String holderName, double openingBalance) {
        super(accountNumber, holderName, openingBalance);
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }

    @Override
    public double getMinimumAllowedBalance() {
        return MINIMUM_BALANCE;
    }
}
