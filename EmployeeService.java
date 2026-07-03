import java.util.ArrayList;

/**
 * EmployeeService.java
 * 
 * Service class that contains all business logic for managing employees.
 * Uses an ArrayList to store Employee objects in memory.
 * Provides methods for CRUD operations: Add, View, Search, and Update.
 * 
 * @author B.Tech Summer Internship Project
 * @version 1.0
 */
public class EmployeeService {

    // ArrayList to store all employee records in memory
    private ArrayList<Employee> employeeList;

    /**
     * Constructor — initializes the employee list.
     */
    public EmployeeService() {
        employeeList = new ArrayList<>();
    }

    // ==================== Add Employee ====================

    /**
     * Adds a new Employee to the list after validation.
     * Checks that the ID is positive, not duplicate, and that
     * name and department are not empty.
     *
     * @param id         Employee ID (must be positive and unique)
     * @param name       Employee Name (must not be empty)
     * @param department Department (must not be empty)
     * @return a status message indicating success or failure reason
     */
    public String addEmployee(int id, String name, String department) {

        // Validate: ID must be a positive number
        if (id <= 0) {
            return "ERROR: Employee ID must be a positive number.";
        }

        // Validate: Name cannot be empty or blank
        if (name == null || name.trim().isEmpty()) {
            return "ERROR: Employee Name cannot be empty.";
        }

        // Validate: Department cannot be empty or blank
        if (department == null || department.trim().isEmpty()) {
            return "ERROR: Department cannot be empty.";
        }

        // Validate: Employee ID must be unique
        if (isDuplicateId(id)) {
            return "ERROR: Employee ID " + id + " already exists. Please use a unique ID.";
        }

        // All validations passed — create and add the employee
        Employee employee = new Employee(id, name.trim(), department.trim());
        employeeList.add(employee);

        return "SUCCESS: Employee '" + name.trim() + "' (ID: " + id + ") added successfully.";
    }

    // ==================== View All Employees ====================

    /**
     * Displays all employees in a formatted table.
     * If no employees exist, prints an appropriate message.
     */
    public void viewEmployees() {

        if (employeeList.isEmpty()) {
            System.out.println();
            System.out.println("  +----------------------------------------------------------+");
            System.out.println("  |              No employee records found.                   |");
            System.out.println("  |         Please add employees using Option 1.              |");
            System.out.println("  +----------------------------------------------------------+");
            System.out.println();
            return;
        }

        // Table header
        String separator = "  +--------------+---------------------------+----------------------+";

        System.out.println();
        System.out.println("  ====================== EMPLOYEE LIST =========================");
        System.out.println("  Total Records: " + employeeList.size());
        System.out.println(separator);
        System.out.println("  | " + String.format("%-12s", "EMP ID")
                         + "| " + String.format("%-25s", "NAME")
                         + "| " + String.format("%-20s", "DEPARTMENT") + "|");
        System.out.println(separator);

        // Print each employee using toString()
        for (Employee emp : employeeList) {
            System.out.println("  " + emp.toString());
        }

        System.out.println(separator);
        System.out.println();
    }

    // ==================== Search Employee ====================

    /**
     * Searches for an employee by ID and displays their details.
     *
     * @param id the Employee ID to search for
     */
    public void searchEmployee(int id) {

        Employee employee = findEmployeeById(id);

        if (employee == null) {
            System.out.println();
            System.out.println("  +----------------------------------------------------------+");
            System.out.println("  |  Employee not found. Please check the ID and try again.  |");
            System.out.println("  +----------------------------------------------------------+");
            System.out.println();
        } else {
            String separator = "  +--------------------+--------------------------------------+";
            System.out.println();
            System.out.println("  ================== EMPLOYEE DETAILS ==========================");
            System.out.println(separator);
            System.out.println("  | " + String.format("%-18s", "Employee ID")
                             + "| " + String.format("%-36s", employee.getId()) + "|");
            System.out.println(separator);
            System.out.println("  | " + String.format("%-18s", "Name")
                             + "| " + String.format("%-36s", employee.getName()) + "|");
            System.out.println(separator);
            System.out.println("  | " + String.format("%-18s", "Department")
                             + "| " + String.format("%-36s", employee.getDepartment()) + "|");
            System.out.println(separator);
            System.out.println();
        }
    }

    // ==================== Update Department ====================

    /**
     * Updates the department of an existing employee.
     *
     * @param id            the Employee ID whose department is to be updated
     * @param newDepartment the new department name
     * @return a status message indicating success or failure
     */
    public String updateDepartment(int id, String newDepartment) {

        // Validate: new department cannot be empty
        if (newDepartment == null || newDepartment.trim().isEmpty()) {
            return "ERROR: Department name cannot be empty.";
        }

        Employee employee = findEmployeeById(id);

        if (employee == null) {
            return "ERROR: Employee with ID " + id + " not found. Cannot update.";
        }

        String oldDepartment = employee.getDepartment();
        employee.setDepartment(newDepartment.trim());

        return "SUCCESS: Department updated for Employee '"
             + employee.getName() + "' (ID: " + id + ")\n"
             + "         Old Department: " + oldDepartment + "\n"
             + "         New Department: " + newDepartment.trim();
    }

    // ==================== Helper Methods ====================

    /**
     * Finds and returns an Employee object by its ID.
     *
     * @param id the Employee ID to look for
     * @return the Employee object if found, otherwise null
     */
    public Employee findEmployeeById(int id) {
        for (Employee emp : employeeList) {
            if (emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }

    /**
     * Checks whether an Employee ID already exists in the list.
     *
     * @param id the Employee ID to check
     * @return true if the ID is already taken, false otherwise
     */
    public boolean isDuplicateId(int id) {
        return findEmployeeById(id) != null;
    }
}
