package controller;

import model.User;
import model.WorkSpace;
import service.WorkspaceService;
import view.WorkspaceView;

import java.sql.SQLException;
import java.util.Optional;
import java.util.Scanner;

public class WorkspaceController {

    private final WorkspaceService workspaceService;
    private final WorkspaceView workspaceView;
    private final Scanner scanner;

    public WorkspaceController(WorkspaceService workspaceService,WorkspaceView workspaceView,Scanner scanner) {
        this.workspaceService = workspaceService;
        this.workspaceView = workspaceView;
        this.scanner = scanner;
    }

    public Optional<WorkSpace> showMenu(User currentUser) {

        while(true) {
            workspaceView.showMenu();
            String choice = scanner.nextLine();

            switch(choice) {
                case "1" : createWorkspace(currentUser);
                break;
                case "2" : listWorkspaces(currentUser);
                break;
                case "3" : 
                    Optional<WorkSpace> wsOpt = selectWorkspace(currentUser);
                    if(wsOpt.isPresent()) {
                    	return wsOpt;
                    }
                    break;
                case "4" : deleteWorkspace();
                case "0" :
                    return Optional.empty(); 
                default : workspaceView.showInvalid();
            }
        }
    }

    private void createWorkspace(User currentUser) {
        workspaceView.promptWorkspaceName();
        String name = scanner.nextLine();

        try {
            boolean ok = workspaceService.createWorkspace(currentUser, name);
            if (ok) {
            	workspaceView.showCreated();
            }
        } 
        catch (Exception e) {
            workspaceView.showError(e.getMessage());
        }
    }

    private void listWorkspaces(User currentUser) {
        try {
            var list = workspaceService.listOwnedWorkspaces(currentUser);
            workspaceView.showList(list);
        } 
        catch (SQLException e) {
            workspaceView.showError(e.getMessage());
        }
    }
    
    private Optional<WorkSpace> selectWorkspace(User currentUser) {
        workspaceView.promptWorkspaceName();
        String name = scanner.nextLine();

        try {
            return workspaceService.findByName(currentUser, name);
        } 
        catch (SQLException e) {
            workspaceView.showError(e.getMessage());
            return Optional.empty();
        }
    }
    
    private void deleteWorkspace() {
    	workspaceView.promptWorkspaceName();
    	String name = scanner.nextLine();
    	try {
    		boolean ok = workspaceService.delete(name);
    		if(ok) {
    			workspaceView.showDeleted();
    		}
    		else {
    			workspaceView.showError("Workspace not found");
    		}
    	}
    	catch(SQLException e) {
    		workspaceView.showError(e.getMessage());
    	}
    }

}
