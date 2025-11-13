package model;

import java.time.LocalDateTime;

public class Project {
	  private int projectId;
	  private int workspaceId;
	  private String name;
	  private LocalDateTime createdAt;
	  
	  public Project() {}
	  
	  public Project(int projectId,int workspaceId, String name, LocalDateTime createdAt) {
		  this.projectId = projectId;
		  this.workspaceId = workspaceId;
		  this.name = name;
		  this.createdAt = createdAt;
	  }
	  
	  public int getProjectId() {
		  return projectId;
	  }
	  public void setProjectId(int projectId) {
		  this.projectId = projectId;
	  }
	  
	  public int getWorkspaceId() {
		  return workspaceId;
	  }
	  public void setWorkspaceId(int workspaceId) {
		  this.workspaceId = workspaceId;
	  }
	  
	  public String getName() {
		  return name;
	  }
	  public void setName(String name) {
		  this.name = name;
	  }
	  
	  public LocalDateTime getCreatedAt() {
		  return createdAt;
	  }
	  public void setCreatedAt(LocalDateTime createdAt) {
		  this.createdAt = createdAt;
	  }
}
