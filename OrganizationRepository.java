package repository;

import model.Organization;
import queries.OrganizationQuery;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrganizationRepository {

    private final Connection conn;

    public OrganizationRepository() throws SQLException {
        this.conn = DBConnection.getConnection();
    }

    public boolean create(Organization organization) throws SQLException {
    	if (findByName(organization.getName()).isPresent()) {
            return false; 
        }
        PreparedStatement ps = conn.prepareStatement(OrganizationQuery.INSERT);
        ps.setString(1, organization.getName());
        ps.setString(2, organization.getEmail());
        ps.setString(3, organization.getDescription());
        int rows = ps.executeUpdate(); 
        return rows > 0;

    }

    public boolean update(String name, String newDescription) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(OrganizationQuery.UPDATE);
        ps.setString(1, newDescription);
        ps.setString(2, name);
        return ps.executeUpdate() > 0;
    }

    public boolean delete(String name) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(OrganizationQuery.DELETE);
        ps.setString(1, name);
        return ps.executeUpdate() > 0;
    }

    public Optional<Organization> findByName(String name) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(OrganizationQuery.FIND_BY_NAME);
        ps.setString(1, name);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return Optional.of(mapRow(rs));
        }
        return Optional.empty();
    }

    public List<Organization> findAll() throws SQLException {
    	PreparedStatement ps = conn.prepareStatement(OrganizationQuery.FIND_ALL);
        ResultSet rs = ps.executeQuery();
        List<Organization> orgs = new ArrayList<>();
        while (rs.next()) {
        	orgs.add(mapRow(rs));
        }
        return orgs;
    }
    
    public int getOrganizationIdByNameOrEmail(String input) throws SQLException {
         PreparedStatement ps = conn.prepareStatement(OrganizationQuery.FIND_BY_NAME_EMAIL);

         ps.setString(1, input);
         ps.setString(2, input);

         ResultSet rs = ps.executeQuery();
         if (rs.next()) {
             return rs.getInt("id");
         }
         return -1;
    }

    private Organization mapRow(ResultSet rs) throws SQLException {
        Organization org = new Organization();
        org.setId(rs.getInt("id"));
        org.setName(rs.getString("name"));
        org.setDescription(rs.getString("description"));
        return org;
    }

}
