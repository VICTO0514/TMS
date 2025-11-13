package controller;

import model.Organization;
import service.OrganizationService;
import view.OrganizationView;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class OrganizationController {

    private final OrganizationService orgService;
    private final OrganizationView orgView;
    private final Scanner scanner;

    public OrganizationController(OrganizationService orgService, OrganizationView orgView, Scanner scanner) {
        this.orgService = orgService;
        this.orgView = orgView;
        this.scanner = scanner;
    }

    public void showMenu() {
        while (true) {
            orgView.showMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": createOrganization(); 
                break;
                case "2": updateOrganization(); 
                break;
                case "3": deleteOrganization(); 
                break;
                case "4": listOrganizations(); 
                break;
                case "0": return;
                default: orgView.showError("Invalid option");
            }
        }
    }

    private void createOrganization() {
        String name = orgView.promptName();
        String email = orgView.promptEmail();
        String desc = orgView.promptDescription();

        try {
            Organization org = new Organization(name, email,desc);
            boolean ok = orgService.createOrganization(org);
            if (ok) {
            	orgView.showSuccess("Organization created successfully!");
            }
            else {
            	orgView.showError("Organization already exists!");
            }
        } 
        catch (SQLException e) {
            orgView.showError("Database error: " + e.getMessage());
        }
    }

    private void updateOrganization() {
        String name = orgView.promptName();
        String desc = orgView.promptDescription();

        try {
            boolean ok = orgService.updateOrganization(name, desc);
            if (ok) {
            	orgView.showSuccess("Organization updated successfully!");
            }
            else {
            	orgView.showError("Organization not found!");
            }
        } 
        catch (SQLException e) {
            orgView.showError("Database error: " + e.getMessage());
        }
    }

    private void deleteOrganization() {
        listOrganizations(); 
        String name = orgView.promptName();

        try {
            boolean ok = orgService.deleteOrganization(name);
            if (ok) {
            	orgView.showSuccess("Organization deleted successfully!");
            }
            else {
            	orgView.showError("Organization not found!");
            }
        } 
        catch (SQLException e) {
            orgView.showError("Database error: " + e.getMessage());
        }
    }

    private void listOrganizations() {
        try {
            List<Organization> list = orgService.listOrganizations();
            orgView.showOrganizations(list);
        } 
        catch (SQLException e) {
            orgView.showError("Database error: " + e.getMessage());
        }
    }
}
