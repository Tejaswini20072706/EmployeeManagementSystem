import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * EmployeeApp.java
 * 
 * Main entry point of the Employee Management System.
 * Displays a menu-driven console interface and delegates
 * all business logic to the EmployeeService class.
 * 
 * @author B.Tech Summer Internship Project
 * @version 1.0
 */
public class EmployeeApp {

    public static void main(String[] args) {

        // Create a Scanner for reading user input
        Scanner scanner = new Scanner(System.in);

        // Create the service object that handles all operations
        EmployeeService service = new EmployeeService();

        // Flag to control the main loop
        boolean running = true;

        // Display welcome banner once at startup
        printWelcomeBanner();

        // ==================== Main Menu Loop ====================
        while (running) {

            printMenu();

            int choice = 0;

            // Read menu choice with exception handling
            try {
                System.out.print("  Enter your choice (1-5): ");
                choice = scanner.nextInt();
                scanner.nextLine(); // consume the leftover newline
            } catch (InputMismatchException e) {
                // Handle non-integer input gracefully
                System.out.println();
                System.out.println("  !! Invalid input. Please enter a number between 1 and 5.");
                scanner.nextLine(); // clear the invalid input
                continue;          // restart the loop
            }

            // Process the user's choice
            switch (choice) {

                case 1:
                    // ---- Add Employee ----
                    handleAddEmployee(scanner, service);
                    break;

                case 2:
                    // ---- View All Employees ----
                    service.viewEmployees();
                    break;

                case 3:
                    // ---- Search Employee ----
                    handleSearchEmployee(scanner, service);
                    break;

                case 4:
                    // ---- Update Department ----
                    handleUpdateDepartment(scanner, service);
                    break;

                case 5:
                    // ---- Exit ----
                    running = false;
                    printExitBanner();
                    break;

                default:
                    System.out.println();
                    System.out.println("  !! Invalid choice. Please select an option between 1 and 5.");
                    break;
            }
        }

        // Close the scanner to prevent resource leaks
        scanner.close();
    }

    // ==================== Handler Methods ====================

    /**
     * Handles the "Add Employee" workflow.
     * Reads Employee ID, Name, and Department from the user,
     * validates input, and delegates to the service.
     *
     * @param scanner the Scanner for user input
     * @param service the EmployeeService instance
     */
    private static void handleAddEmployee(Scanner scanner, EmployeeService service) {

        System.out.println();
        System.out.println("  ==================== ADD NEW EMPLOYEE =========================");
        System.out.println();

        int id = 0;

        // Read Employee ID with exception handling
        try {
            System.out.print("  Enter Employee ID     : ");
            id = scanner.nextInt();
            scanner.nextLine(); // consume newline
        } catch (InputMismatchException e) {
            System.out.println("  !! Invalid input. Employee ID must be a positive integer.");
            scanner.nextLine(); // clear invalid input
            return;
        }

        // Read Employee Name
        System.out.print("  Enter Employee Name   : ");
        String name = scanner.nextLine();

        // Read Department
        System.out.print("  Enter Department      : ");
        String department = scanner.nextLine();

        // Call the service method and print the result
        String result = service.addEmployee(id, name, department);
        System.out.println();
        System.out.println("  " + result);
        System.out.println();
    }

    /**
     * Handles the "Search Employee" workflow.
     * Reads Employee ID and delegates to the service.
     *
     * @param scanner the Scanner for user input
     * @param service the EmployeeService instance
     */
    private static void handleSearchEmployee(Scanner scanner, EmployeeService service) {

        System.out.println();
        System.out.println("  =================== SEARCH EMPLOYEE ==========================");
        System.out.println();

        int id = 0;

        try {
            System.out.print("  Enter Employee ID to search: ");
            id = scanner.nextInt();
            scanner.nextLine(); // consume newline
        } catch (InputMismatchException e) {
            System.out.println("  !! Invalid input. Employee ID must be a number.");
            scanner.nextLine();
            return;
        }

        service.searchEmployee(id);
    }

    /**
     * Handles the "Update Department" workflow.
     * Reads Employee ID and new Department, then delegates to the service.
     *
     * @param scanner the Scanner for user input
     * @param service the EmployeeService instance
     */
    private static void handleUpdateDepartment(Scanner scanner, EmployeeService service) {

        System.out.println();
        System.out.println("  ================ UPDATE DEPARTMENT ===========================");
        System.out.println();

        int id = 0;

        try {
            System.out.print("  Enter Employee ID to update: ");
            id = scanner.nextInt();
            scanner.nextLine(); // consume newline
        } catch (InputMismatchException e) {
            System.out.println("  !! Invalid input. Employee ID must be a number.");
            scanner.nextLine();
            return;
        }

        System.out.print("  Enter New Department       : ");
        String newDepartment = scanner.nextLine();

        String result = service.updateDepartment(id, newDepartment);
        System.out.println();
        System.out.println("  " + result);
        System.out.println();
    }

    // ==================== UI Display Methods ====================

    /**
     * Prints the welcome banner at application startup.
     */
    private static void printWelcomeBanner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════════════════════╗");
        System.out.println("  ║                                                              ║");
        System.out.println("  ║          EMPLOYEE MANAGEMENT SYSTEM  v1.0                    ║");
        System.out.println("  ║          ─────────────────────────────────                    ║");
        System.out.println("  ║                                                              ║");
        System.out.println("  ║          Core Java Console Application                       ║");
        System.out.println("  ║          B.Tech Summer Internship Project                    ║");
        System.out.println("  ║                                                              ║");
        System.out.println("  ╚══════════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    /**
     * Prints the main menu options.
     */
    private static void printMenu() {
        System.out.println("  ┌──────────────────────────────────────────────────────────────┐");
        System.out.println("  │                       MAIN MENU                              │");
        System.out.println("  ├──────────────────────────────────────────────────────────────┤");
        System.out.println("  │   1.  Add Employee                                          │");
        System.out.println("  │   2.  View All Employees                                    │");
        System.out.println("  │   3.  Search Employee by ID                                 │");
        System.out.println("  │   4.  Update Employee Department                            │");
        System.out.println("  │   5.  Exit                                                  │");
        System.out.println("  └──────────────────────────────────────────────────────────────┘");
    }

    /**
     * Prints the exit banner when the user chooses to quit.
     */
    private static void printExitBanner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════════════════════╗");
        System.out.println("  ║                                                              ║");
        System.out.println("  ║     Thank you for using Employee Management System!          ║");
        System.out.println("  ║     Application terminated successfully.                     ║");
        System.out.println("  ║                                                              ║");
        System.out.println("  ╚══════════════════════════════════════════════════════════════╝");
        System.out.println();
    }
}
