public abstract class Employee {
    private String id;
    private String name;
    private double otherDeduction;

    public Employee(String id, String name, double otherDeduction) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID is required.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name is required.");
        }
        if (otherDeduction < 0) {
            throw new IllegalArgumentException("Deduction cannot be negative.");
        }

        this.id = id;
        this.name = name;
        this.otherDeduction = otherDeduction;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getOtherDeduction() {
        return otherDeduction;
    }

    public abstract double calculateGrossSalary();
    public abstract double calculateMainDeduction();
    public abstract String getCategory();

    public double getTotalDeduction() {
        return calculateMainDeduction() + otherDeduction;
    }

    public double getNetSalary() {
        return calculateGrossSalary() - getTotalDeduction();
    }
}
