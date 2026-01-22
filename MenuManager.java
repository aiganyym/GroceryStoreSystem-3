package menu;

import exception.InvalidInputException;
import model.Customer;
import model.Employee;
import model.LoyaltyMember;
import model.User;

import java.util.ArrayList;
import java.util.Scanner;

public class MenuManager implements Menu {

    private final ArrayList<User> users = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public void displayMenu() {
        System.out.println("\n--- Store Management System ---");
        System.out.println("1. Add Customer");
        System.out.println("2. Add Employee");
        System.out.println("3. View All (Polymorphism)");
        System.out.println("0. Exit");
        System.out.print("Choose option: ");
    }

    @Override
    public void run() {
        boolean running = true;

        while (running) {
            displayMenu();

            try {
                int choice = readInt();

                switch (choice) {
                    case 1 -> addCustomer();
                    case 2 -> addEmployee();
                    case 3 -> viewAllUsers();
                    case 0 -> running = false;
                    default -> System.out.println("Invalid option. Try again!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a NUMBER!");
            } catch (InvalidInputException e) {
                System.out.println("Input Error: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage());
            }
        }

        scanner.close();
        System.out.println("Program finished.");
    }

    private int readInt() {
        String s = scanner.nextLine().trim();
        return Integer.parseInt(s);
    }

    private void addCustomer() throws InvalidInputException {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();

        System.out.print("Enter loyalty points: ");
        int points = readInt();


        if (points > 1_000_000) {
            throw new InvalidInputException("Points are too large!");
        }

        users.add(new Customer(name, phone, points));
        System.out.println("Customer added!");
    }

    private void addEmployee() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();

        System.out.print("Enter position: ");
        String position = scanner.nextLine();

        users.add(new Employee(name, phone, position));
        System.out.println("Employee added!");
    }

    private void viewAllUsers() {
        System.out.println("\n--- User List ---");

        if (users.isEmpty()) {
            System.out.println("No users yet.");
            return;
        }

        for (User u : users) {
            u.displayInfo(); // polymorphism
            if (u instanceof LoyaltyMember) {
                System.out.println("   -> Loyalty member");
            }
        }
    }
}
