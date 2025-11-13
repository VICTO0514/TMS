package queries;

public final class WorkspaceQuery {

    private WorkspaceQuery() {} 

    public static final String INSERT =
            "INSERT INTO workspaces(owner_id, name) VALUES(?,?)";

    public static final String FIND_BY_OWNER =
            "SELECT * FROM workspaces WHERE owner_id=? ORDER BY created_at DESC";

    public static final String FIND_BY_ID =
            "SELECT * FROM workspaces WHERE workspace_id=?";

    public static final String ADD_MEMBER =
            "INSERT INTO workspace_members(workspace_id,user_id,role) VALUES(?,?,?)";

    public static final String REMOVE_MEMBER =
            "DELETE FROM workspace_members WHERE workspace_id=? AND user_id=?";
    
    public static final String DELETE =
            "DELETE FROM tasks WHERE name = ?";
    
    public static final String FIND_BY_NAME = "SELECT * FROM workspaces WHERE owner_id = ? AND name = ?";

    public static final String LIST_MEMBERS =
            "SELECT wm.user_id, wm.role, u.username, u.email " +
            "FROM workspace_members wm " +
            "JOIN users u ON wm.user_id = u.user_id " +
            "WHERE wm.workspace_id=?";

}
