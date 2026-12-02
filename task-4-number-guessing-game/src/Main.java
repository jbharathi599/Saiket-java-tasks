import java.util.Scanner;

/**
 * Main.java
 * Runs the game: takes the guesses from the user and shows the hints.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        NumberGuessingGame game = new NumberGuessingGame();

        int gamesPlayed = 0;
        int gamesWon = 0;
        int bestScore = 0; // fewest attempts used to win (0 means no win yet)

        System.out.println("=================================");
        System.out.println("      NUMBER GUESSING GAME");
        System.out.println("=================================");

        boolean playAgain = true;
        while (playAgain) {
            game.startNewGame();
            gamesPlayed++;

            System.out.println("\nI have picked a number between " + NumberGuessingGame.MIN_NUMBER
                    + " and " + NumberGuessingGame.MAX_NUMBER + ".");
            System.out.println("You have " + NumberGuessingGame.MAX_ATTEMPTS + " attempts to guess it.");

            boolean won = false;

            // loop runs until the user guesses correctly or the attempts are over
            while (game.hasAttemptsLeft() && !won) {
                int guess = readGuess(game);
                int result = game.checkGuess(guess);

                if (result == NumberGuessingGame.CORRECT) {
                    won = true;
                } else if (result == NumberGuessingGame.TOO_LOW) {
                    System.out.println("Too low! Try a higher number. Attempts left: " + game.getAttemptsLeft());
                } else {
                    System.out.println("Too high! Try a lower number. Attempts left: " + game.getAttemptsLeft());
                }
            }

            if (won) {
                gamesWon++;
                System.out.println("\nCongratulations! You guessed it in " + game.getAttempts() + " attempt(s).");
                if (bestScore == 0 || game.getAttempts() < bestScore) {
                    bestScore = game.getAttempts();
                    System.out.println("New best score!");
                }
            } else {
                System.out.println("\nGame over! You used all your attempts. The number was "
                        + game.getSecretNumber() + ".");
            }

            System.out.println("Games played: " + gamesPlayed + " | Games won: " + gamesWon
                    + " | Best score: " + (bestScore == 0 ? "-" : bestScore + " attempt(s)"));

            playAgain = askToPlayAgain();
        }

        System.out.println("Thanks for playing. Goodbye!");
        scanner.close();
    }

    /** Keeps asking until the user enters a whole number between 1 and 100. */
    private static int readGuess(NumberGuessingGame game) {
        while (true) {
            System.out.print("\nEnter your guess: ");
            String input = scanner.nextLine().trim();

            try {
                int guess = Integer.parseInt(input);
                if (game.isValidGuess(guess)) {
                    return guess;
                }
                System.out.println("Please enter a number between " + NumberGuessingGame.MIN_NUMBER
                        + " and " + NumberGuessingGame.MAX_NUMBER + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static boolean askToPlayAgain() {
        while (true) {
            System.out.print("\nDo you want to play again? (y/n): ");
            String answer = scanner.nextLine().trim();

            if (answer.equalsIgnoreCase("y")) {
                return true;
            } else if (answer.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Please type y or n.");
        }
    }
}
