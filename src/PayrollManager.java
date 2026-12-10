import java.util.ArrayList;
import java.util.List;

public class PayrollManager {
    private final List<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }

        if (findEmployee(employee.getId()) != null) {
            throw new IllegalArgumentException("Employee ID already exists.");
        }

        employees.add(employee);
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    public Employee findEmployee(String id) {
        for (Employee employee : employees) {
            if (employee.getId().equalsIgnoreCase(id)) {
                return employee;
            }
        }
        return null;
    }

    public boolean removeEmployee(String id) {
        Employee employee = findEmployee(id);
        return employee != null && employees.remove(employee);
    }

    public double calculateTotalPayroll() {
        double total = 0;

        for (Employee employee : employees) {
            total += employee.getNetSalary();
        }

        return total;
    }
}
