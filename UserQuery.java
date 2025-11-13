package queries;

public class UserQuery {

    public static final String INSERT =
        "INSERT INTO users(username,email,password_hash, role, organization_Id,created_by) VALUES(?,?,?,?,?,?)";

    public static final String LOGIN =
        "SELECT * FROM users WHERE email=? AND password_hash=?";

    public static final String FIND_BY_ID =
        "SELECT * FROM users WHERE user_id=?";
    
    public static final String FIND_BY_EMAIL =
    	"SELECT * FROM users WHERE email = ?";
    
    public static final String FIND_ALL = 
    		"SELECT u.user_id, u.username, u.email, u.role, o.name AS organization_name " +
    		        "FROM users u LEFT JOIN organizations o ON u.organization_id = o.organization_id " +
    		        "ORDER BY u.username";
    
    public static final String FIND_BY_ORGANIZATION =
            "SELECT u.user_id, u.username, u.email, u.role, o.name AS organization_name " +
            "FROM users u LEFT JOIN organizations o ON u.organization_id = o.organization_id " +
            "WHERE u.organization_id = ? ORDER BY u.username";
    
}

