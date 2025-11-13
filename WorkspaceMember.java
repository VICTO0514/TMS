package model;

public class WorkspaceMember {
	private int workspaceId;
	private int userId;
	private String role;
	
	public WorkspaceMember(int workspaceId,int userId,String role) {
		this.workspaceId = workspaceId;
		this.userId = userId;
		this.role = role;
	}
	
	public int getWorkspaceId() {
		return workspaceId;
	}
	public void setWorkSpaceId(int workspaceId) {
		this.workspaceId = workspaceId;
	}
	
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	
}
