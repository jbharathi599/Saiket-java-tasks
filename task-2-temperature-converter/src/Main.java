import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Main.java
 * Asks the user for the scales and the temperature, then shows the result.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final TemperatureConverter converter = new TemperatureConverter();

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("   TEMPERATURE CONVERTER");
        System.out.println("=================================");

        boolean again = true;
        while (again) {
            int from = readScale("Choose the INPUT scale:");
            int to = readScale("Choose the OUTPUT scale:");
            double value = readTemperature("Enter the temperature in " + TemperatureConverter.scaleName(from) + ": ");

            try {
                double result = converter.convert(value, from, to);
                System.out.println("\nResult: " + format(value) + " " + TemperatureConverter.scaleName(from)
                        + " = " + format(result) + " " + TemperatureConverter.scaleName(to));
            } catch (IllegalArgumentException e) {
                System.out.println("\nError: " + e.getMessage());
            }

            again = askToContinue();
        }

        System.out.println("Thank you for using the converter. Goodbye!");
        scanner.close();
    }

    /** Shows the scale menu and keeps asking until the choice is 1, 2 or 3. */
    private static int readScale(String message) {
        while (true) {
            System.out.println("\n" + message);
            System.out.println("1. Celsius");
            System.out.println("2. Fahrenheit");
            System.out.println("3. Kelvin");
            System.out.print("Enter your choice: ");
            try {
                int choice = scanner.nextInt();
                if (choice >= 1 && choice <= 3) {
                    return choice;
                }
                System.out.println("Please choose 1, 2 or 3 only.");
            } catch (InputMismatchException e) {
                scanner.next(); // remove the wrong input
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    /** Keeps asking until the user enters a proper number. */
    private static double readTemperature(String message) {
        while (true) {
            System.out.print("\n" + message);
            try {
                return scanner.nextDouble();
            } catch (InputMismatchException e) {
                scanner.next(); // remove the wrong input
                System.out.println("Invalid input. Please enter a numeric value.");
            }
        }
    }

    private static boolean askToContinue() {
        System.out.print("\nDo you want to convert another temperature? (y/n): ");
        String answer = scanner.next();
        return answer.equalsIgnoreCase("y");
    }

    /** Shows the number with 2 decimal places. */
    private static String format(double value) {
        return String.format("%.2f", value);
    }
}
