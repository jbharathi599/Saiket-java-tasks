import java.util.Scanner;

/**
 * Main.java
 * Shows the menu and takes input from the user.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final TaskManager manager = new TaskManager();

    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("      TO-DO LIST APPLICATION");
        System.out.println("=================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    displayTasks();
                    break;
                case 3:
                    markTaskComplete();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 0:
                    System.out.println("Goodbye! Complete your pending tasks soon.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please select a number from 0 to 4.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n----------- MENU -----------");
        System.out.println("1. Add a task");
        System.out.println("2. View all tasks");
        System.out.println("3. Mark a task as complete");
        System.out.println("4. Delete a task");
        System.out.println("0. Exit");
        System.out.println("----------------------------");
    }

    private static void addTask() {
        System.out.print("Enter the task title: ");
        String title = scanner.nextLine();

        if (manager.addTask(title)) {
            System.out.println("Task added successfully.");
        } else {
            System.out.println("Task title cannot be empty.");
        }
    }

    private static void displayTasks() {
        if (manager.isEmpty()) {
            System.out.println("Your to-do list is empty.");
            return;
        }

        System.out.println("\n--------- YOUR TASKS ---------");
        for (int i = 0; i < manager.getTaskCount(); i++) {
            System.out.println((i + 1) + ". " + manager.getTasks().get(i));
        }
        System.out.println("------------------------------");
        System.out.println(manager.getCompletedCount() + " of " + manager.getTaskCount() + " tasks completed.");
    }

    private static void markTaskComplete() {
        if (manager.isEmpty()) {
            System.out.println("There are no tasks to mark.");
            return;
        }

        displayTasks();
        int number = readInt("Enter the task number to mark as complete: ");

        if (manager.markComplete(number)) {
            System.out.println("Task marked as complete.");
        } else {
            System.out.println("Invalid task number or the task is already completed.");
        }
    }

    private static void deleteTask() {
        if (manager.isEmpty()) {
            System.out.println("There are no tasks to delete.");
            return;
        }

        displayTasks();
        int number = readInt("Enter the task number to delete: ");

        if (manager.deleteTask(number)) {
            System.out.println("Task deleted.");
        } else {
            System.out.println("Invalid task number.");
        }
    }

    /** Keeps asking until the user enters a whole number. */
    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
