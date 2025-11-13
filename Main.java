package main;

import model.Project;
import model.User;
import model.WorkSpace;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Optional;
import java.util.Scanner;

import util.DBConnection;

import controller.AuthController;
import controller.ProjectController;
import controller.TaskController;
import controller.WorkspaceController;

import repository.UserRepository;
import repository.TaskRepository;
import repository.ProjectRepository;
import repository.WorkspaceRepository;
import repository.OrganizationRepository;

import service.UserService;
import service.ProjectService;
import service.TaskService;
import service.WorkspaceService;
import service.OrganizationService;

import validator.UserValidator;
import validator.ProjectValidator;
import validator.TaskValidator;
import validator.WorkspaceValidator;

import view.AuthView;
import view.ProjectView;
import view.RegistrationView;
import view.TaskView;
import view.WorkspaceView;

public class Main {

    public static void main(String[] args) throws SQLException {

        Scanner scanner = new Scanner(System.in);
        Connection conn = DBConnection.getConnection();

        UserRepository userRepo = new UserRepository(conn);
        WorkspaceRepository wsRepo = new WorkspaceRepository(conn);
        ProjectRepository projectRepo = new ProjectRepository(conn);
        TaskRepository taskRepo = new TaskRepository(conn);
        OrganizationRepository orgRepo = new OrganizationRepository();

        UserValidator userValidator = new UserValidator();
        WorkspaceValidator workspaceValidator = new WorkspaceValidator();
        ProjectValidator projectValidator = new ProjectValidator();
        TaskValidator taskValidator = new TaskValidator();

        UserService userService = new UserService(userRepo, userValidator);
        WorkspaceService workspaceService = new WorkspaceService(wsRepo, workspaceValidator);
        ProjectService projectService = new ProjectService(projectRepo, wsRepo, projectValidator);
        TaskService taskService = new TaskService(taskRepo, taskValidator);
        OrganizationService orgService = new OrganizationService(orgRepo);

        AuthView authView = new AuthView(scanner);
        WorkspaceView workspaceView = new WorkspaceView();
        ProjectView projectView = new ProjectView();
        TaskView taskView = new TaskView();
        RegistrationView regView = new RegistrationView(scanner);

        AuthController authController = new AuthController(userService, orgService, authView,regView);
        WorkspaceController workspaceController = new WorkspaceController(workspaceService, workspaceView, scanner);
        ProjectController projectController = new ProjectController(projectService, projectView, scanner);
        TaskController taskController = new TaskController(taskService, userService, taskView, scanner);

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1) Authentication");
            System.out.println("0) Exit");
            System.out.print("Select option: ");
            String choice = scanner.nextLine().trim();

            if ("1".equals(choice)) {
                Optional<User> loggedUser = authController.showAuthMenu();
                if (loggedUser.isEmpty()) {
                	continue;
                }
                User currentUser = loggedUser.get();

                while (true) {
                    Optional<WorkSpace> selectedWs = workspaceController.showMenu(currentUser);
                    if (selectedWs.isEmpty()) {
                    	break;
                    }

                    while (true) {
                        Optional<Project> selectedProject = projectController.showMenu(currentUser, selectedWs.get());
                        if (selectedProject.isEmpty()) {
                        	break;
                        }
                        taskController.showMenu(currentUser, selectedProject.get());
                    }
                }

            } 
            else if ("0".equals(choice)) {
                System.out.println("Exit!");
                break;
            } 
            else {
                System.out.println("Invalid, try again!");
            }
        }

        scanner.close();
        try { 
        	if (conn != null && !conn.isClosed()) {
        		conn.close(); 
        	}
        }
        catch (SQLException ignored) {}
    }
}
