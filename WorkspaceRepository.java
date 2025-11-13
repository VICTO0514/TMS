package repository;

import model.WorkSpace;
import queries.ProjectQuery;
import queries.WorkspaceQuery;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class WorkspaceRepository {

    private Connection conn;

    public WorkspaceRepository(Connection conn) {
        this.conn = conn;
    }

    public boolean createWorkspace(WorkSpace ws) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(WorkspaceQuery.INSERT);
        ps.setInt(1, ws.getOwnerId());
        ps.setString(2, ws.getName());
        return ps.executeUpdate() > 0;
    }

    public List<WorkSpace> findByOwner(int ownerId) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(WorkspaceQuery.FIND_BY_OWNER);
        ps.setInt(1, ownerId);

        ResultSet rs = ps.executeQuery();
        List<WorkSpace> list = new ArrayList<>();
        while(rs.next()) list.add(mapRow(rs));
        return list;
    }

    public Optional<WorkSpace> findById(int id) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(WorkspaceQuery.FIND_BY_ID);
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();
        if(rs.next()) return Optional.of(mapRow(rs));
        return Optional.empty();
    }

    public boolean addMember(int workspaceId, int userId, String role) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(WorkspaceQuery.ADD_MEMBER);
        ps.setInt(1, workspaceId);
        ps.setInt(2, userId);
        ps.setString(3, role);
        return ps.executeUpdate() > 0;
    }

    public boolean removeMember(int workspaceId, int userId) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(WorkspaceQuery.REMOVE_MEMBER);
        ps.setInt(1, workspaceId);
        ps.setInt(2, userId);
        return ps.executeUpdate() > 0;
    }
    
    public Optional<WorkSpace> findByName(int ownerId, String name) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(WorkspaceQuery.FIND_BY_NAME);
        ps.setInt(1, ownerId);
        ps.setString(2, name);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) return Optional.of(mapRow(rs));
        return Optional.empty();
    }
    
    public boolean delete(String name) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(ProjectQuery.DELETE);
        ps.setString(1, name);
        int rows = ps.executeUpdate();
        return rows > 0;
    }

    private WorkSpace mapRow(ResultSet rs) throws SQLException {
        WorkSpace w = new WorkSpace();
        w.setWorkspaceId(rs.getInt("workspace_id"));
        w.setOwnerId(rs.getInt("owner_id"));
        w.setName(rs.getString("name"));
        w.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
        return w;
    }
}
