import java.util.Random;

/**
 * NumberGuessingGame.java
 * Has the game logic: picks a random number, checks the guesses and counts the attempts.
 */
public class NumberGuessingGame {

    public static final int MIN_NUMBER = 1;
    public static final int MAX_NUMBER = 100;
    public static final int MAX_ATTEMPTS = 7;

    // Results of checking a guess
    public static final int TOO_LOW = -1;
    public static final int CORRECT = 0;
    public static final int TOO_HIGH = 1;

    private final Random random = new Random();
    private int secretNumber;
    private int attempts;

    public NumberGuessingGame() {
        startNewGame();
    }

    /** Picks a new random number between 1 and 100 and resets the attempts. */
    public void startNewGame() {
        secretNumber = random.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
        attempts = 0;
    }

    /** Checks the guess, counts it as one attempt and tells if it is low, high or correct. */
    public int checkGuess(int guess) {
        attempts++;

        if (guess < secretNumber) {
            return TOO_LOW;
        } else if (guess > secretNumber) {
            return TOO_HIGH;
        } else {
            return CORRECT;
        }
    }

    public boolean isValidGuess(int guess) {
        return guess >= MIN_NUMBER && guess <= MAX_NUMBER;
    }

    public boolean hasAttemptsLeft() {
        return attempts < MAX_ATTEMPTS;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getAttemptsLeft() {
        return MAX_ATTEMPTS - attempts;
    }

    public int getSecretNumber() {
        return secretNumber;
    }
}
