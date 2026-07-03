/**
 * Employee.java
 * 
 * Model class representing an Employee entity.
 * Demonstrates encapsulation by keeping fields private
 * and providing public getters and setters.
 * 
 * @author B.Tech Summer Internship Project
 * @version 1.0
 */
public class Employee {

    // Private instance variables (Encapsulation)
    private int id;
    private String name;
    private String department;

    /**
     * Parameterized Constructor to initialize an Employee object.
     *
     * @param id         Unique Employee ID
     * @param name       Employee Name
     * @param department Department the employee belongs to
     */
    public Employee(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    // ==================== Getters ====================

    /**
     * Returns the Employee ID.
     * @return employee id
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the Employee Name.
     * @return employee name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the Department of the Employee.
     * @return department name
     */
    public String getDepartment() {
        return department;
    }

    // ==================== Setters ====================

    /**
     * Sets the Employee ID.
     * @param id new employee id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Sets the Employee Name.
     * @param name new employee name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Sets the Department of the Employee.
     * @param department new department name
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    // ==================== toString ====================

    /**
     * Returns a formatted string representation of the Employee.
     * Used when printing employee details to the console.
     *
     * @return formatted employee details
     */
    @Override
    public String toString() {
        return "| " + String.format("%-12d", id)
             + "| " + String.format("%-25s", name)
             + "| " + String.format("%-20s", department) + "|";
    }
}
