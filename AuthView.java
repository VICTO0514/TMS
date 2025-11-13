package view;

import java.util.Scanner;

public class AuthView {

    private final Scanner scanner;

    public AuthView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void showMenu() {
        System.out.println("\n--- AUTHENTICATION ---");
        System.out.println("1) Login");
        System.out.println("2) Register");
        System.out.println("0) Exit");
        System.out.print("Select option: ");
    }

    public String promptOption() {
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

    public void showLoginSuccess() {
        System.out.println("Login successful!");
    }

    public void showInvalidCredentials() {
        System.out.println("Invalid credentials! Try again.");
    }

    public void showNoEmail() {
        System.out.println("No user registered with this email. Please register to login!");
    }

    public void showExit() {
        System.out.println("Exiting...");
    }

    public void showError(String msg) {
        System.out.println("Error: " + msg);
    }
}
