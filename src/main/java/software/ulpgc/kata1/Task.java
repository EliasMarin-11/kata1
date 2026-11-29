package software.ulpgc.kata1;

import java.time.LocalDate;

public class Task {
    private final String title;
    private final LocalDate dueDate;

    public Task(String title, LocalDate dueDate) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title must not be null or blank");
        }
        if (dueDate == null) {
            throw new IllegalArgumentException("Task due date must not be null");
        }
        this.title = title.trim();
        this.dueDate = dueDate;
    }

    public String title() {
        return title;
    }

    public LocalDate dueDate() {
        return dueDate;
    }

    public boolean hasExpired() {
        return LocalDate.now().isAfter(dueDate);
    }
}