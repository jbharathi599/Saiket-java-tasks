/**
 * InsufficientFundsException.java
 * Our own exception. It is thrown when a withdrawal or transfer
 * is not allowed because there is not enough balance.
 */
public class InsufficientFundsException extends Exception {

    public InsufficientFundsException(String message) {
        super(message);
    }
}
