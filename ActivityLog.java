package model;

import java.time.LocalDateTime;

public class ActivityLog {
    private int logId;
    private int taskId;
    private int userId;
    private String changeDescription;
    private LocalDateTime changedAt;
    
	 public ActivityLog(int logId,int taskId,int userId,String changeDescription,LocalDateTime changedAt) {
		 this.logId = logId;
	     this.taskId = taskId;
	     this.userId = userId;
	     this.changeDescription = changeDescription;
	     this.changedAt = changedAt;
	 }
	 
	 public int getlogId() {
		 return logId;
	 }
	 public void setlogId(int logId) {
		 this.logId = logId;
	 }
	 
	 public int getTaskId() {
		 return taskId;
	 }
	 public void setTaskId(int taskId) {
		 this.taskId = taskId;
	 }
	 
	 public int getUserId() {
		 return userId;
	 }
	 public void setUserId(int userId) {
		 this.userId = userId;
	 }
	 
	 public String getChangeDescription() {
		 return changeDescription;
	 }
	 public void setChangeDescription(String changeDescription) {
		 this.changeDescription = changeDescription;
	 }
	 
	 public LocalDateTime getChangedAt() {
		 return changedAt;
	 }
	 public void setChangedAt(LocalDateTime changedAt) {
		 this.changedAt = changedAt;
	 }
	 
}
