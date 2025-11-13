package validator;

import enums.TaskPriority;
import enums.TaskStatus;
import model.Task;

public class TaskValidator {

    public void validate(Task t) {
        validateTitle(t.getTitle());
        validateStatus(t.getStatus());
        validatePriority(t.getPriority());
    }

    public void validateTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be empty");
        }
        if (title.length() < 3) {
            throw new IllegalArgumentException("Task title must be at least 3 characters");
        }
        if (title.length() > 120) {
            throw new IllegalArgumentException("Task title max length 120");
        }
    }

    public void validateStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Task status cannot be empty");
        }

        boolean valid = false;
        for (TaskStatus s : TaskStatus.values()) {
            if (s.name().equalsIgnoreCase(status.replace(" ", "_"))) {
                valid = true;
                break;
            }
        }
        if (!valid) {
            throw new IllegalArgumentException("Invalid Task status: " + status);}
    }

    public void validatePriority(String priority) {
        if (priority == null || priority.trim().isEmpty()) {
            throw new IllegalArgumentException("Task priority cannot be empty");}

        boolean valid = false;
        for (TaskPriority p : TaskPriority.values()) {
            if (p.name().equalsIgnoreCase(priority)) {
                valid = true;
                break;
            }
        }
        if (!valid) {
            throw new IllegalArgumentException("Invalid Task priority: " + priority);}
    }
}
