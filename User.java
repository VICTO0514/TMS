package model;

import java.time.LocalDateTime;

public class User {
    private int userId;
    private String username;
    private String email;
    private String passwordHash; 
    private LocalDateTime createdAt;
    private String role; 
    private Integer createdBy;  
    private Integer organizationId; 

    public User(int userId, String username, String email, String passwordHash,String role,Integer organizationId) {
    	this.userId = userId;
    	this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.organizationId = organizationId;
    }

    public User(String username, String email, String passwordHash,String role,Integer organizationId,Integer createdBy) {
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.organizationId = organizationId;
        this.createdBy = createdBy;
    }

    public User() {}

	public int getUserId() { 
    	return userId; 
    }
    public void setUserId(int userId) {
    	this.userId = userId;
    }

    public String getUsername() { 
    	return username;
    }
    public void setUsername(String username) { 
    	this.username = username; 
    }

    public String getEmail() { 
    	return email; 
    }
    public void setEmail(String email) { 
    	this.email = email;
    }

    public String getPasswordHash() { 
    	return passwordHash; 
    }
    public void setPasswordHash(String passwordHash) { 
    	this.passwordHash = passwordHash; 
    }

    public LocalDateTime getCreatedAt() { 
    	return createdAt; 
    }
    public void setCreatedAt(LocalDateTime createdAt) { 
    	this.createdAt = createdAt; 
    }
    
    public String getRole() {
    	return role;
    }
    public void setRole(String role) {
    	this.role = role;
    }
    
    public Integer getOrganizationId() {
    	return organizationId;
    }
    public void setOrganizationId(Integer organizationId) {
    	this.organizationId = organizationId;
    }
    
    public Integer getCreatedBy() {
    	return createdBy;
    }
    public void setCreatedBy(Integer createdBy) {
    	this.createdBy = createdBy;
    }

}
