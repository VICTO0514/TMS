package queries;

public final class ProjectQuery {

    private ProjectQuery() {}

    public static final String INSERT =
            "INSERT INTO projects(workspace_id, name) VALUES(?,?)";

    public static final String FIND_BY_WORKSPACE =
            "SELECT * FROM projects WHERE workspace_id=? ORDER BY created_at DESC";

    public static final String FIND_BY_NAME =
            "SELECT * FROM projects WHERE name=?";
    
    public static final String DELETE = 
    		"DELETE FROM projects WHERE name = ?";

}
