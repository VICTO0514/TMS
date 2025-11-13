package enums;

public enum TaskPriority {
    LOW,
    MEDIUM,
    HIGH;

    public static TaskPriority fromString(String value) {
        if (value == null) {
        	return null;
        }
        value = value.trim().toUpperCase();
        for (TaskPriority p : TaskPriority.values()) {
            if (p.name().equals(value)) {
            	return p;
            }
        }
        throw new IllegalArgumentException("Invalid Task Priority: " + value);
    }
}
