package controller;

import model.User;
import service.UserService;
import service.OrganizationService;
import view.AuthView;
import view.RegistrationView;

import java.sql.SQLException;
import java.util.Optional;

public class AuthController {

    private final UserService userService;
    private final OrganizationService orgService;
    private final AuthView authView;
    private final RegistrationView regView;

    public AuthController(UserService userService, OrganizationService orgService, AuthView authView,RegistrationView regView) {
        this.userService = userService;
        this.orgService = orgService;
        this.authView = authView;
        this.regView = regView;
    }

    public Optional<User> showAuthMenu() {
        while (true) {
            authView.showMenu();
            String choice = authView.promptOption();

            switch (choice) {
                case "1": {
                    Optional<User> u = handleLogin();
                    if (u.isPresent()) {
                    	return u;
                    }
                    break;
                }
                case "2":
                	RegistrationController regController = new RegistrationController(userService, orgService, regView);
                    regController.showRegistrationMenu(); 
                    break;                
                case "0":
                    authView.showExit();
                    return Optional.empty();
                default:
                    authView.showError("Invalid option");
            }
        }
    }

    private Optional<User> handleLogin() {
        try {
            String email = authView.promptEmail();
            String password = authView.promptPassword();

            Optional<User> userOpt = userService.login(email, password);
            if (userOpt.isPresent()) {
                authView.showLoginSuccess();
                return userOpt;
            } 
            else {
                if (userService.findByEmail(email).isEmpty()) {
                    authView.showNoEmail();
                } 
                else {
                    authView.showInvalidCredentials();
                }
                return Optional.empty();
            }
        }
        catch (SQLException e) {
            authView.showError(e.getMessage());
            return Optional.empty();
        }
    }
}
