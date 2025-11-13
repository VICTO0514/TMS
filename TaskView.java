package view;

import model.Task;

import java.util.List;

public class TaskView {

    public void showMenu() {
        System.out.println("\n--- TASK MENU ---");
        System.out.println("1) Create task");
        System.out.println("2) List tasks");
        System.out.println("3) Update task status");
        System.out.println("4) Assign user to task");
        System.out.println("5) Delete task");
        System.out.println("6) Remove User from task");
        System.out.println("0) Back to Project");
        System.out.print("Select option: ");
    }
    
    public void promptUpdateTask() {
   	 System.out.println("\nCurrent Task Details:");
        System.out.println("1) Title: ");
        System.out.println("2) Description: ");
        System.out.println("3) Status: ");
        System.out.println("4) Priority: ");
        System.out.println("5) Due Date: ");
        System.out.println("Select field you want to update: ");
   }

    public void promptTitle() {
        System.out.print("Enter task title: ");
    }

    public void promptDescription() {
        System.out.print("Enter description: ");
    }

    public void promptStatus() {
        System.out.print("Enter status (TODO / IN_PROGRESS / DONE / BLOCKED): ");
    }

    public void promptPriority() {
        System.out.print("Enter priority (LOW / MEDIUM / HIGH): ");
    }

    public void promptDueDate() {
        System.out.print("Enter due date (yyyy-mm-dd): ");
    }

    public void showList(List<Task> list) {
        System.out.println("\n--- Tasks ---");
        if(list.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }
        for (Task t : list) {
            System.out.println("-- " + t.getTitle() + " (" + t.getStatus() + ") priority=" + t.getPriority());
        }
    }
    
    public void showTask(Task task) {
        System.out.println("\n--- Task Details ---");
        System.out.println("Title       : " + task.getTitle());
        System.out.println("Description : " + task.getDescription());
        System.out.println("Status      : " + task.getStatus());
        System.out.println("Priority    : " + task.getPriority());
        System.out.println("Due Date    : " + task.getDueDate());
    }

    public void showMessage(String message) {
    	System.out.println(message);
    }
    
    public void showCreated() {
        System.out.println("Task created!");
    }

    public void showUpdated() {
        System.out.println("Task updated!");
    }

    public void showDeleted() {
        System.out.println("Task deleted!");
    }

    public void showAssigned() {
        System.out.println("User assigned to task!");
    }
    
    public void showUnassigned() {
        System.out.println("User removed from task successfully!");
    }
    
    public void promptRemoveAssignee() {
        System.out.print("Enter username to remove from task: ");
    }

    public void showError(String msg) {
        System.out.println("Error: " + msg);
    }

    public void showInvalid() {
        System.out.println("Invalid option!");
    }

}
