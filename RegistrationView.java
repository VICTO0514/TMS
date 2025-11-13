package view;

import model.Organization;

import java.util.List;
import java.util.Scanner;

public class RegistrationView {

    private final Scanner scanner;

    public RegistrationView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void showMenu() {
        System.out.println("\n--- USER REGISTRATION ---");
        System.out.println("1) Register new user");
        System.out.println("2) Register Oganizations");
        System.out.println("0) Back");
        System.out.print("Select option: ");
    }

    public String promptOption() {
        return scanner.nextLine().trim();
    }

    public String promptUsername() {
        System.out.print("Enter username: ");
        return scanner.nextLine().trim();
    }

    public String promptEmail() {
        System.out.print("Enter email: ");
        return scanner.nextLine().trim();
    }

    public String promptPassword() {
        System.out.print("Enter password: ");
        return scanner.nextLine();
    }

    public String promptRole() {
        System.out.print("Enter role (GLOBAL_ADMIN / ADMIN / USER) [leave blank for USER]: ");
        return scanner.nextLine().trim().toUpperCase();
    }

//    public String promptOrganizationId() {
//        System.out.print("Enter organization ID (leave blank if none): ");
//        return scanner.nextLine().trim();
//    }
    
    public String promptOrganizationName() {
        System.out.print("Enter organization Name: ");
        return scanner.nextLine().trim();
    }
    
    public String promptOrganizationEmail() {
		System.out.print("Enter Organization Email: ");
		return scanner.nextLine().trim();
	}
    
    public String promptOrganizationDescription() {
    	System.out.print("Enter Organization Description: ");
    	return scanner.nextLine().trim();
    }

    public void showOrganizations(List<Organization> orgs) {
        if (orgs == null || orgs.isEmpty()) {
            System.out.println("No organizations found!");
            return;
        }
        System.out.println("\n--- ORGANIZATIONS ---");
        for (Organization org : orgs) {
            System.out.printf("ID: %d | Name: %s | Description: %s%n",org.getId(), org.getName(), org.getDescription());
        }
    }

    public void showRegisterSuccess() {
        System.out.println("Registration successful!");
    }

    public void showExit() {
        System.out.println("Returning to previous menu...");
    }

    public void showInvalidOption() {
        System.out.println("Invalid option, please try again!");
    }

    public void showError(String message) {
        System.out.println("Error: " + message);
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }
}
