import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.NoSuchFileException;
import java.util.List;
import java.util.Scanner;

/**
 * Main.java
 * Shows the menu, takes input from the user and handles the file errors.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final String DEFAULT_FILE = "sample.txt";

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("      TEXT FILE ANALYZER");
        System.out.println("=================================");

        TextFileAnalyzer analyzer = loadFileFromUser();

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    showStatistics(analyzer);
                    break;
                case "2":
                    searchForWord(analyzer);
                    break;
                case "3":
                    analyzer = loadFileFromUser();
                    break;
                case "0":
                    System.out.println("Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a number from 0 to 3.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n----------- MENU -----------");
        System.out.println("1. Show file statistics");
        System.out.println("2. Search for a word");
        System.out.println("3. Open a different file");
        System.out.println("0. Exit");
        System.out.println("----------------------------");
    }

    /**
     * Asks for a file name and loads it. Keeps asking until a file opens properly.
     * If the user just presses Enter, the default file (sample.txt) is used.
     */
    private static TextFileAnalyzer loadFileFromUser() {
        while (true) {
            System.out.print("\nEnter the file name (press Enter for " + DEFAULT_FILE + "): ");
            String fileName = scanner.nextLine().trim();
            if (fileName.isEmpty()) {
                fileName = DEFAULT_FILE;
            }

            TextFileAnalyzer analyzer = new TextFileAnalyzer(fileName);
            try {
                analyzer.loadFile();
                System.out.println("File loaded: " + fileName);
                return analyzer;
            } catch (NoSuchFileException | FileNotFoundException e) {
                System.out.println("Error: File not found - " + fileName);
            } catch (IOException e) {
                System.out.println("Error: Could not read the file. " + e.getMessage());
            }
            System.out.println("Please try again.");
        }
    }

    private static void showStatistics(TextFileAnalyzer analyzer) {
        System.out.println("\n------ FILE STATISTICS ------");
        System.out.println("File name                  : " + analyzer.getFileName());
        System.out.println("Number of lines            : " + analyzer.countLines());
        System.out.println("Number of words            : " + analyzer.countWords());
        System.out.println("Characters (with spaces)   : " + analyzer.countCharacters());
        System.out.println("Characters (without spaces): " + analyzer.countCharactersWithoutSpaces());
        System.out.println("-----------------------------");
    }

    private static void searchForWord(TextFileAnalyzer analyzer) {
        System.out.print("Enter the word to search: ");
        String word = scanner.nextLine().trim();

        if (word.isEmpty()) {
            System.out.println("Please enter a word to search.");
            return;
        }

        List<Integer> foundLines = analyzer.searchWord(word);

        if (foundLines.isEmpty()) {
            System.out.println("The word \"" + word + "\" was not found in the file.");
            return;
        }

        System.out.println("The word \"" + word + "\" was found " + foundLines.size() + " time(s):");
        int lastPrinted = -1;
        for (int lineNumber : foundLines) {
            if (lineNumber != lastPrinted) { // print each line only once
                System.out.println("  Line " + lineNumber + ": " + analyzer.getLine(lineNumber));
                lastPrinted = lineNumber;
            }
        }
    }
}
