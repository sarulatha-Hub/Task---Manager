public class Task {

    String title;
    String description;
    int priority;
    String dueDate;
    boolean isDone;

    // Constructor
    public Task(String title, String description, int priority, String dueDate) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.dueDate = dueDate;
        this.isDone = false;
    }

    // Mark task as done
    public void markDone() {
        isDone = true;
    }

    // Display task info
    public String toString() {
        return "[" + (isDone ? "DONE" : "PENDING") + "] "
                + title + " | Priority: " + priority + " | Due: " + dueDate;
    }
}
