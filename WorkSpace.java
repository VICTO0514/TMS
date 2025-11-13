package model;

import java.time.LocalDateTime;

public class WorkSpace {
 private int workspaceid;
 private int ownerId;
 private String name;
 private LocalDateTime createdAt;

 public WorkSpace() {}

 public WorkSpace(int workspaceid, int ownerId, String name) {
     this.workspaceid = workspaceid;
     this.ownerId = ownerId;
     this.name = name;

 }

 public int getWorkspaceId() {
     return workspaceid;
 }

 public void setWorkspaceId(int workspaceid) {
     this.workspaceid = workspaceid;
 }

 public String getName() {
     return name;
 }

 public void setName(String name) {
     this.name = name;
 }

 public int getOwnerId() {
     return ownerId;
 }

 public void setOwnerId(int ownerId) {
     this.ownerId = ownerId;
 }
 
 public LocalDateTime getCreatedAt() {
	 return createdAt;
 }
 public void setCreatedAt(LocalDateTime createdAt) {
	 this.createdAt = createdAt;
 }
}
