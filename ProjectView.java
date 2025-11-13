package view;

import model.Project;

import java.util.List;

public class ProjectView {

    public void showMenu() { 
        System.out.println("\n--- PROJECT MENU ---");
        System.out.println("1) Create project");
        System.out.println("2) List projects");
        System.out.println("3) Select project");
        System.out.println("4) Delete project");
        System.out.println("0) Back to Workspace");
        System.out.print("Select option: ");
    }

    public void promptProjectName() {
        System.out.print("Enter project name: ");
    }

    public void promptProjectSearch() {
        System.out.print("Enter project name to search: ");
    }

    public void showCreated() {
        System.out.println("Project created successfully!");
    }

    public void showList(List<Project> list) {
        System.out.println("\n--- Projects ---");
        if (list.isEmpty()) {
            System.out.println("No projects found.");
            return;
        }
        for (Project p : list) {
            System.out.println("- " + p.getName());
        }
    }
    
    public void showDeleted() {
        System.out.println("Project deleted!");
    }

    public void showError(String msg) {
        System.out.println("Error: " + msg);
    }

    public void showInvalid() {
        System.out.println("Invalid option!");
    }
}
