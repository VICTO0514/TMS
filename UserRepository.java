package repository;

import model.User;
import queries.UserQuery;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository {

    private Connection conn;

    public UserRepository(Connection conn) {
        this.conn = conn;
    }

    public boolean createUser(User user) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(UserQuery.INSERT);
        ps.setString(1, user.getUsername());
        ps.setString(2, user.getEmail());
        ps.setString(3, user.getPasswordHash());
        ps.setString(4, user.getRole());
        if (user.getOrganizationId() == null) {
            ps.setObject(5, null);
        }
        else {
            ps.setObject(5, user.getOrganizationId(), java.sql.Types.INTEGER);
        }
        if (user.getCreatedBy() != null) {
            ps.setInt(6, user.getCreatedBy());
        }
        else {
            ps.setNull(6, Types.INTEGER);
        }
        return ps.executeUpdate() > 0;
    }

    public Optional<User> login(String email, String passwordHash) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(UserQuery.LOGIN);
        ps.setString(1, email);
        ps.setString(2, passwordHash);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
        	return Optional.of(mapRow(rs));
        }
        return Optional.empty();
    }
    
    public Optional<User> findByEmail(String email) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(UserQuery.FIND_BY_EMAIL);
        ps.setString(1, email);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
        	return Optional.of(mapRow(rs));
        }
        return Optional.empty();
    }
    
    public List<User> findAll() throws SQLException {
    	PreparedStatement ps = conn.prepareStatement(UserQuery.FIND_ALL);
    	ResultSet rs = ps.executeQuery();
    	List<User> list = new ArrayList<>();
    	while(rs.next()) list.add(mapRowWithOrg(rs));
    	return list;
    	}

    public List<User> findByOrganization(int organizationId) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(UserQuery.FIND_BY_ORGANIZATION);
        ps.setInt(1, organizationId);
        ResultSet rs = ps.executeQuery();
        List<User> list = new ArrayList<>();
        while (rs.next()) {
        	list.add(mapRowWithOrg(rs));
        }
        return list;
    }
    
    private User mapRow(ResultSet rs) throws SQLException {
        User u = new User();
        u.setUserId(rs.getInt("user_id"));
        u.setUsername(rs.getString("username"));
        u.setEmail(rs.getString("email"));
        u.setPasswordHash(rs.getString("password_hash"));
        u.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        u.setRole(rs.getString("role"));
        u.setCreatedBy((Integer) rs.getObject("created_by"));
        u.setOrganizationId((Integer)rs.getObject("organization_id"));
        return u;
    }
    
    private User mapRowWithOrg(ResultSet rs) throws SQLException {
        User u = new User();
        u.setUserId(rs.getInt("user_id"));
        u.setUsername(rs.getString("username"));
        u.setEmail(rs.getString("email"));
        u.setRole(rs.getString("role"));
        u.setOrganizationId(0);
        return u;
    }
}

