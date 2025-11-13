package repository;

import model.Task;
import queries.TaskQuery;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskRepository {

    private Connection conn;

    public TaskRepository(Connection conn) { this.conn = conn; }

    public boolean create(Task t) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(TaskQuery.INSERT);
        ps.setInt(1, t.getProjectId());
        ps.setString(2, t.getTitle());
        ps.setString(3, t.getDescription());
        ps.setString(4, t.getStatus());
        ps.setString(5, t.getPriority());
        ps.setObject(6, t.getDueDate());
        return ps.executeUpdate() > 0;
    }

    public List<Task> findByProject(int projectId) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(TaskQuery.FIND_BY_PROJECT);
        ps.setInt(1, projectId);
        ResultSet rs = ps.executeQuery();
        List<Task> list = new ArrayList<>();
        while (rs.next()) {
            Task t = new Task();
            t.setTaskId(rs.getInt("task_id"));
            t.setProjectId(rs.getInt("project_id"));
            t.setTitle(rs.getString("title"));
            t.setDescription(rs.getString("description"));
            t.setStatus(rs.getString("status"));
            t.setPriority(rs.getString("priority"));
            Date due = rs.getDate("due_date");
            if (due != null) {
            	t.setDueDate(due.toLocalDate());
            }
            t.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
            list.add(t);
        }
        return list;
    }

    public boolean update(Task t) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(TaskQuery.UPDATE);
        ps.setString(1, t.getTitle());
        ps.setString(2, t.getDescription());
        ps.setString(3, t.getStatus());
        ps.setString(4, t.getPriority());
        ps.setObject(5, t.getDueDate());
        ps.setInt(6, t.getTaskId());
        return ps.executeUpdate() > 0;
    }

    public boolean deleteById(int taskId) throws SQLException {
        PreparedStatement ps = conn.prepareStatement("DELETE FROM tasks WHERE task_id=?");
        ps.setInt(1, taskId);
        return ps.executeUpdate() > 0;
    }

    public boolean assignUser(int taskId, int userId) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(TaskQuery.ASSIGN_USER);
        ps.setInt(1, taskId);
        ps.setInt(2, userId);
        return ps.executeUpdate() > 0;
    }

    public boolean removeAssignee(int taskId, int userId) throws SQLException {
        PreparedStatement ps = conn.prepareStatement(TaskQuery.REMOVE_ASSIGNEE);
        ps.setInt(1, taskId);
        ps.setInt(2, userId);
        return ps.executeUpdate() > 0;
    }
}
