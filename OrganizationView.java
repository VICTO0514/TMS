package view;

import model.Organization;
import java.util.List;
import java.util.Scanner;

public class OrganizationView {

    private final Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        System.out.println("\n--- ORGANIZATION MENU ---");
        System.out.println("1) Create Organization");
        System.out.println("2) Update Organization");
        System.out.println("3) Delete Organization");
        System.out.println("4) List All Organizations");
        System.out.println("0) Back");
        System.out.print("Choose: ");
    }

    public int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } 
        catch (NumberFormatException e) {
            return -1;
        }
    }

    public String promptName() {
        System.out.print("Enter Organization Name: ");
        return scanner.nextLine().trim();
    }

    public String promptDescription() {
        System.out.print("Enter Organization Description: ");
        return scanner.nextLine().trim();
    }
    
    public String promptEmail() {
        System.out.print("Enter Organization Email: ");
        return scanner.nextLine().trim();
    }

    public void showOrganizations(List<Organization> organizations) {
        if (organizations.isEmpty()) {
            System.out.println("No organizations available.");
            return;
        }
        System.out.println("\nAvailable Organizations:");
        for (Organization o : organizations) {
            System.out.println("-- " + o.getName() + " - " + o.getDescription());
        }
    }

    public void showSuccess(String msg) {
        System.out.println(msg);
    }

    public void showError(String msg) {
        System.out.println(msg);
    }

    public void showExit() {
        System.out.println("Back Menu");
    }
}
