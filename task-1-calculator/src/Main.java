import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main.java
 * Console menu for the calculator: handles user input and exceptions.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Calculator calculator = new Calculator();

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("      JAVA CALCULATOR");
        System.out.println("=================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readMenuChoice();

            switch (choice) {
                case 1, 2, 3, 4, 5, 6 -> performBinaryOperation(choice);
                case 7 -> performSquareRoot();
                case 0 -> {
                    System.out.println("Thank you for using the calculator. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice. Please select a number from 0 to 7.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n----------- MENU -----------");
        System.out.println("1. Addition (+)");
        System.out.println("2. Subtraction (-)");
        System.out.println("3. Multiplication (*)");
        System.out.println("4. Division (/)");
        System.out.println("5. Modulus (%)");
        System.out.println("6. Power (^)");
        System.out.println("7. Square Root");
        System.out.println("0. Exit");
        System.out.println("----------------------------");
    }

    /** Reads the menu choice; returns -1 if the input is not a valid integer. */
    private static int readMenuChoice() {
        System.out.print("Enter your choice: ");
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.next(); // discard the bad token
            return -1;
        }
    }

    /** Keeps asking until the user enters a valid number. */
    private static double readNumber(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                scanner.next(); // discard the bad token
                System.out.println("Invalid input. Please enter a numeric value.");
            }
        }
    }

    private static void performBinaryOperation(int choice) {
        double a = readNumber("Enter first number: ");
        double b = readNumber("Enter second number: ");

        try {
            double result;
            switch (choice) {
                case 1 -> result = calculator.add(a, b);
                case 2 -> result = calculator.subtract(a, b);
                case 3 -> result = calculator.multiply(a, b);
                case 4 -> result = calculator.divide(a, b);
                case 5 -> result = calculator.modulus(a, b);
                case 6 -> result = calculator.power(a, b);
                default -> throw new IllegalStateException("Unexpected operation: " + choice);
            }
            System.out.println("Result: " + format(result));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void performSquareRoot() {
        double a = readNumber("Enter a number: ");
        try {
            System.out.println("Result: " + format(calculator.squareRoot(a)));
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    /** Prints whole numbers without a trailing ".0". */
    private static String format(double value) {
        if (value == (long) value) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}
