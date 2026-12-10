public class PermanentEmployee extends Employee {
    private double basicSalary;

    public PermanentEmployee(String id, String name, double otherDeduction,
                             double basicSalary) {
        super(id, name, otherDeduction);

        if (basicSalary < 0) {
            throw new IllegalArgumentException("Basic salary cannot be negative.");
        }

        this.basicSalary = basicSalary;
    }

    @Override
    public double calculateGrossSalary() {
        double hra = basicSalary * 0.20;
        double da = basicSalary * 0.10;
        double medicalAllowance = 1500;
        return basicSalary + hra + da + medicalAllowance;
    }

    @Override
    public double calculateMainDeduction() {
        return basicSalary * 0.12;
    }

    @Override
    public String getCategory() {
        return "Permanent";
    }
}
