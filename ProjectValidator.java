package validator;

public class ProjectValidator {

    public void validateName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Project name cannot be empty");

        if (name.trim().length() < 3)
            throw new IllegalArgumentException("Project name must be at least 3 characters");

        if (name.trim().length() > 80)
            throw new IllegalArgumentException("Project name too long (max 80)");
    }
}
