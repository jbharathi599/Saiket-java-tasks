import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Transaction.java
 * Stores the details of one transaction (deposit, withdrawal or transfer).
 */
public class Transaction {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    private final LocalDateTime dateTime;
    private final String description;
    private final double amount;       // positive for money in, negative for money out
    private final double balanceAfter; // balance after this transaction

    public Transaction(String description, double amount, double balanceAfter) {
        this.dateTime = LocalDateTime.now();
        this.description = description;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    @Override
    public String toString() {
        String sign = amount >= 0 ? "+" : "-";
        return String.format("%-20s %-22s %s%-12.2f %.2f",
                dateTime.format(FORMAT), description, sign, Math.abs(amount), balanceAfter);
    }
}
