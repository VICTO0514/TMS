package enums;

public enum TaskStatus {
    TODO,
    IN_PROGRESS,
    DONE,
    BLOCKED;

    public static TaskStatus fromString(String value) {
        if (value == null) {
        	return null;
        }
        value = value.trim().toUpperCase().replace(" ", "_");
        for (TaskStatus s : TaskStatus.values()) {
            if (s.name().equals(value)) {
            	return s;
            }
        }
        throw new IllegalArgumentException("Invalid Task Status: " + value);
    }
}
