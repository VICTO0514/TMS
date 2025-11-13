package controller;

import model.User;
import model.Organization;
import service.UserService;
import service.OrganizationService;
import view.RegistrationView;

import java.sql.SQLException;

public class RegistrationController {

    private final UserService userService;
    private final OrganizationService orgService;
    private final RegistrationView regView;

    public RegistrationController(UserService userService, OrganizationService orgService, RegistrationView regView) {
        this.userService = userService;
        this.orgService = orgService;
        this.regView = regView;
    }

    public void showRegistrationMenu() {
        while (true) {
            regView.showMenu();
            String choice = regView.promptOption();

            switch (choice) {
                case "1":  
                    handleNormalUserRegistration();
                    break;
                case "2":
                    handleOrganizationRegistration();
                    break;
                case "0":
                    regView.showExit();
                    return;
                default:
                    regView.showInvalidOption();
            }
        }
    }

    private void handleNormalUserRegistration() {
        try {
            regView.showMessage("\n--- NORMAL USER REGISTRATION ---");

            String username = regView.promptUsername();
            String email = regView.promptEmail();
            String password = regView.promptPassword();

            User user = new User();
            user.setUsername(username);
            user.setEmail(email);
            user.setPasswordHash(password);
            user.setRole("USER");
            user.setOrganizationId(0); 

            boolean ok = userService.register(null, user);
            if (ok) {
                regView.showRegisterSuccess();
            } else {
                regView.showError("Registration failed! User may already exist.");
            }

        } catch (SQLException e) {
            regView.showError("Database error: " + e.getMessage());
        }
    }

    private void handleOrganizationRegistration() {
        try {
            regView.showMessage("\n--- ORGANIZATION REGISTRATION ---");

            String orgName = regView.promptOrganizationName();
            String orgEmail = regView.promptOrganizationEmail();
            String orgDesc = regView.promptOrganizationDescription();

            Organization org = new Organization();
            org.setName(orgName);
            org.setEmail(orgEmail);
            org.setDescription(orgDesc);

            boolean created = orgService.createOrganization(org); 
            if (!created) {
                regView.showError("Organization already exists or failed to create.");
                return;
            }

            regView.showMessage("\nNow create the initial Global Admin account for this organization:");
            String adminUsername = regView.promptUsername();
            String adminEmail = regView.promptEmail();
            String adminPassword = regView.promptPassword();

            User admin = new User();
            admin.setUsername(adminUsername);
            admin.setEmail(adminEmail);
            admin.setPasswordHash(adminPassword);
            admin.setRole("GLOBAL_ADMIN");
            admin.setOrganizationId(null);

            boolean ok = userService.register(null, admin);
            if (ok) {
                regView.showRegisterSuccess();
            } 
            else {
                regView.showError("Global Admin registration failed!");
            }

        } 
        catch (SQLException e) {
            regView.showError("Database error: " + e.getMessage());
        }
    }
}
