import java.util.List;
import java.util.Arrays;
import java.util.Scanner;

/**
 * The console menu. This is the only class that reads input and prints;
 * all the rules live in the model classes.
 */
public class StaffConsole {

    private final StaffManager manager;
    private final Scanner scanner = new Scanner(System.in);

    public StaffConsole(StaffManager manager) {
        if (manager == null) {
            throw new IllegalArgumentException("Staff manager cannot be null.");
        }
        this.manager = manager;
    }

    public void run() {
        boolean running = true;

        while (running) {
            printMenu();

            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> displayAll();
                case 3 -> searchById();
                case 4 -> removeEmployee();
                case 5 -> displayByDepartment();
                case 6 -> System.out.println(
                        "Total employees: " + manager.getEmployeeCount()
                );
                case 7 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println(
                        "That option does not exist. Please choose 1 to 7."
                );
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== CrewVia - Airline Staff Management ===");
        System.out.println("1. Add an employee");
        System.out.println("2. Display all employees");
        System.out.println("3. Search for an employee by ID");
        System.out.println("4. Remove an employee");
        System.out.println("5. Display employees by department");
        System.out.println("6. Display total employees");
        System.out.println("7. Exit");
    }

    private void addEmployee() {

        System.out.println("\nEmployee type:");
        System.out.println("1. Pilot");
        System.out.println("2. Flight attendant");
        System.out.println("3. Cabin supervisor");

        int type = readInt("Choose type: ");

        if (type < 1 || type > 3) {
            System.out.println("That employee type does not exist.");
            return;
        }

        String id = readLine("ID: ").toUpperCase();
        String name = readLine("Name: ");

        double salary = readDouble("Salary: ");
        int experience = readInt("Years of experience: ");
        String email = readLine("Email: ");
        String phoneNumber = readLine("Phone number: ");

        try {

            Employee employee;

            // PILOT
            if (type == 1) {

                String licenseNumber = readLine("License number: ");
                double flightHours = readDouble("Flight hours: ");
                String licenseType = readLine("License type: ");
                String aircraftType = readLine("Aircraft type: ");

                employee = new Pilot(
                        id,
                        name,
                        licenseNumber,
                        flightHours,
                        licenseType,
                        aircraftType,
                        salary,
                        experience,
                        email,
                        phoneNumber
                );

            }

            // FLIGHT ATTENDANT
            else if (type == 2) {

                String certification = readLine("Safety certification: ");
                String qualifications = readLine("Qualifications: ");

                boolean firstAidCertified =
                        readBoolean("First aid certified (true/false): ");

                List<String> languages = readLanguages();

                int flightsCompleted =
                        readInt("Flights completed: ");

                employee = new FlightAttendant(
                        id,
                        name,
                        certification,
                        qualifications,
                        firstAidCertified,
                        languages,
                        flightsCompleted,
                        salary,
                        experience,
                        email,
                        phoneNumber
                );

            }

            // CABIN SUPERVISOR
            else {

                String certification = readLine("Safety certification: ");

                String supervisoryQualification =
                        readLine("Supervisory qualification: ");

                int yearsOfExperience =
                        readInt("Supervisory years of experience: ");

                boolean firstAidCertified =
                        readBoolean("First aid certified (true/false): ");

                List<String> languages = readLanguages();

                int teamSize = readInt("Team size: ");

                int leadershipExperience =
                        readInt("Leadership experience: ");

                employee = new CabinSupervisor(
                        id,
                        name,
                        certification,
                        supervisoryQualification,
                        yearsOfExperience,
                        firstAidCertified,
                        languages,
                        teamSize,
                        leadershipExperience,
                        salary,
                        experience,
                        email,
                        phoneNumber
                );
            }

            if (manager.addEmployee(employee)) {
                System.out.println("\nEmployee added successfully!");
            } else {
                System.out.println(
                        "\nAn employee with ID " + id + " already exists."
                );
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Could not add employee: " + e.getMessage());
        }
    }

    private List<String> readLanguages() {

        String input = readLine(
                "Languages (separate with commas): "
        );

        return Arrays.asList(input.split(","));
    }

    private boolean readBoolean(String prompt) {

        while (true) {

            String input = readLine(prompt);

            if (input.equalsIgnoreCase("true")) {
                return true;
            }

            if (input.equalsIgnoreCase("false")) {
                return false;
            }

            System.out.println("Please enter true or false.");
        }
    }

    private void displayAll() {

        printEmployees(manager.getAllEmployees());
    }

    private void searchById() {

        String id = readLine("Employee ID: ").toUpperCase();

        Employee employee = manager.findById(id);

        if (employee == null) {
            System.out.println("No employee with ID " + id + ".");
        } else {
            System.out.println("\n" + employee.displayRoleDetails());
        }
    }

    private void removeEmployee() {

        String id = readLine("Employee ID: ").toUpperCase();

        if (manager.removeEmployee(id)) {
            System.out.println("Employee removed successfully.");
        } else {
            System.out.println("No employee with ID " + id + ".");
        }
    }

    private void displayByDepartment() {

        Department[] departments = Department.values();

        System.out.println("\nChoose department:");

        for (int i = 0; i < departments.length; i++) {
            System.out.println(
                    (i + 1) + ". " + departments[i].getDisplayName()
            );
        }

        int choice = readInt("Choose department: ");

        if (choice < 1 || choice > departments.length) {
            System.out.println("That department does not exist.");
            return;
        }

        printEmployees(
                manager.getEmployeesByDepartment(departments[choice - 1])
        );
    }

    private void printEmployees(List<Employee> employees) {

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\n========== EMPLOYEE DETAILS ==========");

        for (Employee employee : employees) {
            System.out.println(employee.displayRoleDetails());
            System.out.println("--------------------------------------");
        }
    }

    private String readLine(String prompt) {

        System.out.print(prompt);

        if (!scanner.hasNextLine()) {
            return "";
        }

        return scanner.nextLine().trim();
    }

    private int readInt(String prompt) {

        while (true) {

            String text = readLine(prompt);

            try {
                return Integer.parseInt(text);

            } catch (NumberFormatException e) {

                System.out.println("Please enter a whole number.");

                if (!scanner.hasNextLine()) {
                    return 7;
                }
            }
        }
    }

    private double readDouble(String prompt) {

        while (true) {

            String text = readLine(prompt);

            try {

                double value = Double.parseDouble(text);

                if (Double.isFinite(value)) {
                    return value;
                }

            } catch (NumberFormatException e) {
                // Invalid number.
            }

            System.out.println("Please enter a valid number.");

            if (!scanner.hasNextLine()) {
                return 0;
            }
        }
    }
}
