/**
 * Task.java
 * Represents one task. It has a title and a status (done or not).
 */
public class Task {

    private String title;
    private boolean completed;

    public Task(String title) {
        this.title = title;
        this.completed = false; // a new task is always pending
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markAsComplete() {
        completed = true;
    }

    public String getStatus() {
        if (completed) {
            return "Completed";
        } else {
            return "Pending";
        }
    }

    @Override
    public String toString() {
        String mark = completed ? "[X]" : "[ ]";
        return mark + " " + title + " (" + getStatus() + ")";
    }
}
