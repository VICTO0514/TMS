package queries;

public class OrganizationQuery {
    public static final String INSERT =
    	"INSERT INTO organizations (name,email, description) VALUES (?,?, ?)";
    
    public static final String UPDATE =
    	"UPDATE organizations SET description = ? WHERE LOWER(name) = LOWER(?)";

    public static final String FIND_ALL =
        "SELECT * FROM organizations ORDER BY name";

    public static final String FIND_BY_NAME =
        "SELECT * FROM organizations WHERE LOWER(name) = LOWER(?)";
    
    public static final String FIND_BY_NAME_EMAIL =
    	"SELECT id FROM organizations WHERE LOWER(name) = LOWER(?) OR LOWER(email) = LOWER(?)";

    public static final String DELETE =
        "DELETE FROM organizations WHERE id = ?";
}
