package validator;

import java.util.Set;

public class WorkspaceValidator {

    private static final Set<String> ALLOWED_ROLES = Set.of("ADMIN", "MEMBER");

    public void validateName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Workspace name cannot be empty");

        if (name.trim().length() < 3)
            throw new IllegalArgumentException("Workspace name must be >= 3 characters");

        if (name.trim().length() > 60)
            throw new IllegalArgumentException("Workspace name max length 60");
    }

    public void validateRole(String role) {
        if (role == null || !ALLOWED_ROLES.contains(role.toUpperCase()))
            throw new IllegalArgumentException("Invalid role — allowed: " + ALLOWED_ROLES);
    }
}
