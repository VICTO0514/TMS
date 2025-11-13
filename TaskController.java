package controller;

import model.Task;
import model.Project;
import model.User;
import service.TaskService;
import service.UserService;
import view.TaskView;
import enums.TaskStatus;
import enums.TaskPriority;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class TaskController {

    private TaskService taskService;
    private UserService userService;
    private TaskView taskView;
    private Scanner scanner;

    public TaskController(TaskService ts, UserService us, TaskView tv, Scanner sc) {
        this.taskService = ts;
        this.userService = us;
        this.taskView = tv;
        this.scanner = sc;
    }

    public void showMenu(User currentUser, Project project) {
        while (true) {
            taskView.showMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": createTask(project);
                break;
                case "2": listTasks(project); 
                break;
                case "3": updateTask(project); 
                break;
                case "4": assignUser(project); 
                break;
                case "5": deleteTask(project);
                break;
                case "6": removeUserFromTask(project); 
                break;
                case "0": return;
                default: taskView.showInvalid();
            }
        }
    }

    private void createTask(Project project) {
        try {
            taskView.promptTitle();
            String title = scanner.nextLine().trim();

            taskView.promptDescription();
            String description = scanner.nextLine().trim();

            taskView.promptStatus();
            TaskStatus status = TaskStatus.fromString(scanner.nextLine().trim());

            taskView.promptPriority();
            TaskPriority priority = TaskPriority.fromString(scanner.nextLine().trim());

            taskView.promptDueDate();
            LocalDate dueDate = LocalDate.parse(scanner.nextLine().trim());

            Task task = new Task();
            task.setProjectId(project.getProjectId());
            task.setTitle(title);
            task.setDescription(description);
            task.setStatus(status.name());
            task.setPriority(priority.name());
            task.setDueDate(dueDate);

            if (taskService.create(task)) {
            	taskView.showCreated();
            }
            else {
            	taskView.showError("Failed to create task");
            }

        } 
        catch (Exception e) {
            taskView.showError(e.getMessage());
        }
    }

    private void listTasks(Project project) {
        try {
            List<Task> tasks = taskService.listByProject(project.getProjectId());
            taskView.showList(tasks);
        } 
        catch (SQLException e) {
            taskView.showError("Database error: " + e.getMessage());
        }
    }

    private void updateTask(Project project) {
        try {
            listTasks(project);
            taskView.showMessage("Enter Task ID to update: ");
            int taskId = Integer.parseInt(scanner.nextLine().trim());

            List<Task> tasks = taskService.listByProject(project.getProjectId());
            Task task = null;
            for (Task t : tasks) {
                if (t.getTaskId() == taskId) {
                    task = t;
                    break;
                }
            }
            if (task == null) {
                taskView.showError("Task not found");
                return;
            }

            taskView.showTask(task);
            taskView.promptUpdateTask();
            int fieldChoice = Integer.parseInt(scanner.nextLine().trim());

            switch (fieldChoice) {
                case 1: taskView.promptTitle(); task.setTitle(scanner.nextLine().trim()); break;
                case 2: taskView.promptDescription(); task.setDescription(scanner.nextLine().trim()); break;
                case 3: taskView.promptStatus(); task.setStatus(TaskStatus.fromString(scanner.nextLine().trim()).name()); break;
                case 4: taskView.promptPriority(); task.setPriority(TaskPriority.fromString(scanner.nextLine().trim()).name()); break;
                case 5: taskView.promptDueDate(); task.setDueDate(LocalDate.parse(scanner.nextLine().trim())); break;
                default: taskView.showInvalid(); return;
            }

            if (taskService.update(task)) {
            	taskView.showUpdated();
            }
            else {
            	taskView.showError("Failed to update task");
            }

        } 
        catch (Exception e) {
            taskView.showError(e.getMessage());
        }
    }

    private void assignUser(Project project) {
        try {
            listTasks(project);
            taskView.showMessage("Enter Task ID to assign: ");
            int taskId = Integer.parseInt(scanner.nextLine().trim());

            List<Task> tasks = taskService.listByProject(project.getProjectId());
            Task task = null;
            for (Task t : tasks) {
            	if (t.getTaskId() == taskId) {
            		task = t;
            	}
            }

            if (task == null) { 
            	taskView.showError("Task not found"); return; }

            List<User> users = userService.listAllUsers(null);
            taskView.showMessage("--- Users ---");
            for (User u : users) {
            	taskView.showMessage(u.getUserId() + " - " + u.getUsername());
            }

            taskView.showMessage("Enter User ID to assign: ");
            int userId = Integer.parseInt(scanner.nextLine().trim());

            User selectedUser = null;
            for (User u : users) {
            	if (u.getUserId() == userId) {
            		selectedUser = u;
            	}
            }

            if (selectedUser == null) { 
            	taskView.showError("User not found"); 
            	return; 
            }

            if (taskService.assignUser(task, selectedUser)) {
            	taskView.showAssigned();
            }
            else {
            	taskView.showError("Failed to assign user");
            }

        } 
        catch (Exception e) {
            taskView.showError(e.getMessage());
        }
    }

    private void removeUserFromTask(Project project) {
        try {
            listTasks(project);
            taskView.showMessage("Enter Task ID: ");
            int taskId = Integer.parseInt(scanner.nextLine().trim());

            List<Task> tasks = taskService.listByProject(project.getProjectId());
            Task task = null;
            for (Task t : tasks) {
            	if (t.getTaskId() == taskId) {
            		task = t;
            	}
            }

            if (task == null) { 
            	taskView.showError("Task not found"); 
            	return; 
            }

            List<User> users = userService.listAllUsers(null);
            taskView.showMessage("--- Users ---");
            for (User u : users) {
            	taskView.showMessage(u.getUserId() + " - " + u.getUsername());
            }

            taskView.showMessage("Enter User ID to remove: ");
            int userId = Integer.parseInt(scanner.nextLine().trim());

            User selectedUser = null;
            for (User u : users) {
            	if (u.getUserId() == userId) {
            		selectedUser = u;
            	}
            }

            if (selectedUser == null) { 
            	taskView.showError("User not found"); 
            	return; 
            }
            if (taskService.removeAssignee(task, selectedUser)) {
            	taskView.showUnassigned();
            }
            else {
            	taskView.showError("Failed to remove user");
            }

        } 
        catch (Exception e) {
            taskView.showError(e.getMessage());
        }
    }

    private void deleteTask(Project project) {
        try {
            listTasks(project);
            taskView.showMessage("Enter Task ID to delete: ");
            int taskId = Integer.parseInt(scanner.nextLine().trim());

            List<Task> tasks = taskService.listByProject(project.getProjectId());
            Task task = null;
            for (Task t : tasks) {
            	if (t.getTaskId() == taskId) { task = t;
            	
            	}
            }

            if (task == null) { 
            	taskView.showError("Task not found"); 
            	return; }

            if (taskService.delete(task)) {
            	taskView.showDeleted();
            }
            else {
            	taskView.showError("Failed to delete task");
            }

        } 
        catch (Exception e) {
            taskView.showError(e.getMessage());
        }
    }
}
