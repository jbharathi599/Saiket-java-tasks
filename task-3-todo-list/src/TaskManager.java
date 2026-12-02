import java.util.ArrayList;
import java.util.List;

/**
 * TaskManager.java
 * Keeps all the tasks in a list and has the methods to work on them.
 */
public class TaskManager {

    private final List<Task> tasks = new ArrayList<>();

    /** Adds a new task. Returns false if the title is empty. */
    public boolean addTask(String title) {
        if (title == null || title.trim().isEmpty()) {
            return false;
        }
        tasks.add(new Task(title.trim()));
        return true;
    }

    /**
     * Marks the task at the given number (starting from 1) as complete.
     * Returns false if the number is wrong or the task is already completed.
     */
    public boolean markComplete(int number) {
        if (!isValidNumber(number)) {
            return false;
        }
        Task task = tasks.get(number - 1);
        if (task.isCompleted()) {
            return false;
        }
        task.markAsComplete();
        return true;
    }

    /** Deletes the task at the given number (starting from 1). */
    public boolean deleteTask(int number) {
        if (!isValidNumber(number)) {
            return false;
        }
        tasks.remove(number - 1);
        return true;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public boolean isEmpty() {
        return tasks.isEmpty();
    }

    public int getTaskCount() {
        return tasks.size();
    }

    public int getCompletedCount() {
        int count = 0;
        for (Task task : tasks) {
            if (task.isCompleted()) {
                count++;
            }
        }
        return count;
    }

    private boolean isValidNumber(int number) {
        return number >= 1 && number <= tasks.size();
    }
}
