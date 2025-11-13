package controller;

import model.Project;
import model.User;
import model.WorkSpace;
import service.ProjectService;
import view.ProjectView;

import java.sql.SQLException;
import java.util.Optional;
import java.util.Scanner;

public class ProjectController {

    private final ProjectService projectService;
    private final ProjectView projectView;
    private final Scanner scanner;

    public ProjectController(ProjectService projectService,ProjectView projectView,Scanner scanner) {
        this.projectService = projectService;
        this.projectView = projectView;
        this.scanner = scanner;
    }

    public Optional<Project> showMenu(User currentUser, WorkSpace currentWorkspace) {

        while (true) {
            projectView.showMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" : createProject(currentUser, currentWorkspace);
                break;
                case "2" : listProjects(currentWorkspace);
                break;
                case "3" : 
                    Optional<Project> p = selectProject();
                    if (p.isPresent()) {
                    	return p;
                    }
                    break;
                case "4" : deleteProject();
                case "0" :
                    return Optional.empty();
                default : projectView.showInvalid();
            }
        }
    }

    private void createProject(User currentUser, WorkSpace currentWorkspace) {
        projectView.promptProjectName();
        String name = scanner.nextLine();

        try {
            boolean ok = projectService.createProject(currentUser, currentWorkspace.getWorkspaceId(), name);
            if (ok) {
            	projectView.showCreated();
            }
        } 
        catch (Exception e) {
            projectView.showError(e.getMessage());
        }
    }

    private void listProjects(WorkSpace currentWorkspace) {
        try {
            var list = projectService.listByWorkspace(currentWorkspace.getWorkspaceId());
            projectView.showList(list);
        } 
        catch (SQLException e) {
            projectView.showError(e.getMessage());
        }
    }

    private Optional<Project> selectProject() {
        projectView.promptProjectSearch();
        String name = scanner.nextLine().trim().replaceAll("\\s+", "").toLowerCase();
        try {
            return projectService.searchByName(name);
        } 
        catch (SQLException e) {
            projectView.showError(e.getMessage());
            return Optional.empty();
        }
    }
    
    private void deleteProject() {
        projectView.promptProjectName();
        String name = scanner.nextLine();

        try {
            boolean ok = projectService.delete(name);
            if(ok) {
                projectView.showDeleted();
            } 
            else {
                projectView.showError("Project not found");
            }
        } 
        catch(Exception e) {
            projectView.showError(e.getMessage());
        }
    }

}
