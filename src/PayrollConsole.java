import java.util.Scanner;

public class PayrollConsole {
    private final PayrollManager manager;
    private final Scanner scanner = new Scanner(System.in);

    public PayrollConsole(PayrollManager manager) {
        this.manager = manager;
    }

    public void start() {
        boolean running = true;

        while (running) {
            System.out.println("\n===== EMPLOYEE PAYROLL MANAGEMENT =====");
            System.out.println("1. Add employee");
            System.out.println("2. View all employees");
            System.out.println("3. View salary slip");
            System.out.println("4. Remove employee");
            System.out.println("5. View total payroll");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    addEmployee();
                    break;
                case 2:
                    viewEmployees();
                    break;
                case 3:
                    viewSalarySlip();
                    break;
                case 4:
                    removeEmployee();
                    break;
                case 5:
                    System.out.printf("Total net payroll: %.2f%n",
                            manager.calculateTotalPayroll());
                    break;
                case 0:
                    running = false;
                    System.out.println("Payroll system closed.");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    private void addEmployee() {
        try {
            System.out.print("Employee ID: ");
            String id = scanner.nextLine().trim();

            System.out.print("Employee name: ");
            String name = scanner.nextLine().trim();

            System.out.print("Other deduction (enter 0 if none): ");
            double otherDeduction = readDouble();

            System.out.println("Employee type: 1. Permanent  2. Contractual  3. Part-time");
            System.out.print("Choose type: ");
            int type = readInt();

            Employee employee;

            switch (type) {
                case 1:
                    System.out.print("Basic monthly salary: ");
                    double basicSalary = readDouble();

                    employee = new PermanentEmployee(
                            id, name, otherDeduction, basicSalary);
                    break;

                case 2:
                    System.out.print("Hourly rate: ");
                    double contractRate = readDouble();

                    System.out.print("Hours worked: ");
                    double contractHours = readDouble();

                    employee = new ContractualEmployee(
                            id, name, otherDeduction, contractRate, contractHours);
                    break;

                case 3:
                    System.out.print("Hourly rate: ");
                    double partTimeRate = readDouble();

                    System.out.print("Hours worked: ");
                    double partTimeHours = readDouble();

                    System.out.print("Number of shifts: ");
                    int shifts = readInt();

                    employee = new PartTimeEmployee(
                            id, name, otherDeduction,
                            partTimeRate, partTimeHours, shifts);
                    break;

                default:
                    System.out.println("Invalid employee type.");
                    return;
            }

            manager.addEmployee(employee);
            System.out.println("Employee added successfully.");

        } catch (IllegalArgumentException exception) {
            System.out.println("Could not add employee: " + exception.getMessage());
        }
    }

    private void viewEmployees() {
        if (manager.getEmployees().isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\n----- EMPLOYEE LIST -----");

        for (Employee employee : manager.getEmployees()) {
            System.out.printf("%s | %s | %s | Net salary: %.2f%n",
                    employee.getId(),
                    employee.getName(),
                    employee.getCategory(),
                    employee.getNetSalary());
        }
    }

    private void viewSalarySlip() {
        System.out.print("Enter employee ID: ");
        String id = scanner.nextLine().trim();

        Employee employee = manager.findEmployee(id);

        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.println("\n========== SALARY SLIP ==========");
        System.out.println("Employee ID: " + employee.getId());
        System.out.println("Name: " + employee.getName());
        System.out.println("Category: " + employee.getCategory());
        System.out.printf("Gross salary: %.2f%n", employee.calculateGrossSalary());
        System.out.printf("Main deduction: %.2f%n",
                employee.calculateMainDeduction());
        System.out.printf("Other deduction: %.2f%n",
                employee.getOtherDeduction());
        System.out.printf("Total deduction: %.2f%n",
                employee.getTotalDeduction());
        System.out.printf("Net salary: %.2f%n", employee.getNetSalary());
        System.out.println("=================================");
    }

    private void removeEmployee() {
        System.out.print("Enter employee ID to remove: ");
        String id = scanner.nextLine().trim();

        if (manager.removeEmployee(id)) {
            System.out.println("Employee removed successfully.");
        } else {
            System.out.println("Employee not found.");
        }
    }

    private int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException exception) {
                System.out.print("Enter a valid whole number: ");
            }
        }
    }

    private double readDouble() {
        while (true) {
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());

                if (!Double.isFinite(value)) {
                    System.out.print("Enter a finite number: ");
                    continue;
                }

                return value;
            } catch (NumberFormatException exception) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}
