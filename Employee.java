
import java.util.Objects;

/**
 * Shared data and behaviour for every airline employee.
 * An Employee is never created directly; only specific employee types are.
 */
public abstract class Employee {

    private final String id;
    private final String name;
    private final Department department;
    private EmploymentStatus status;

    // New attributes
    private double salary;
    private int yearsOfExperience;
    private String email;
    private String phoneNumber;

    protected Employee(String id, String name, Department department) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Employee ID cannot be empty.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name cannot be empty.");
        }
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null.");
        }

        this.id = id.trim();
        this.name = name.trim();
        this.department = department;
        this.status = EmploymentStatus.ACTIVE;

        this.salary = 0.0;
        this.yearsOfExperience = 0;
        this.email = "";
        this.phoneNumber = "";
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    public EmploymentStatus getStatus() {
        return status;
    }

    public void setStatus(EmploymentStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Employment status cannot be null.");
        }
        this.status = status;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative or invalid.");
        }
        this.salary = salary;
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        if (yearsOfExperience < 0) {
            throw new IllegalArgumentException("Years of experience cannot be negative.");
        }
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("Please enter a valid email.");
        }
        this.email = email.trim();
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }
        this.phoneNumber = phoneNumber.trim();
    }

    public String displayRoleDetails() {
        return "ID: " + id
                + " | Name: " + name
                + " | Department: " + department.getDisplayName()
                + " | Status: " + status.getDescription()
                + " | Salary: " + salary
                + " | Years of experience: " + yearsOfExperience
                + " | Email: " + email
                + " | Phone: " + phoneNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee other = (Employee) o;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

