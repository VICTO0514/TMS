package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import model.User;
import util.DBConnection;

public class RegistrationRepository {

    public boolean register(User user) throws SQLException {
        String query = "INSERT INTO users (username, email, password_hash, role, organization_id) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getPasswordHash());
            stmt.setString(4, user.getRole());
            
            if (user.getOrganizationId() != 0) {
                stmt.setInt(5, user.getOrganizationId());
            } else {
                stmt.setNull(5, java.sql.Types.INTEGER);
            }

            int rows = stmt.executeUpdate();
            return rows > 0;
        }
    }
}
