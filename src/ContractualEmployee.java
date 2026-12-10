public class ContractualEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public ContractualEmployee(String id, String name, double otherDeduction,
                               double hourlyRate, double hoursWorked) {
        super(id, name, otherDeduction);

        if (hourlyRate < 0 || hoursWorked < 0) {
            throw new IllegalArgumentException("Rate and hours cannot be negative.");
        }

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateGrossSalary() {
        double allowance = hourlyRate * hoursWorked * 0.08;
        return hourlyRate * hoursWorked + allowance;
    }

    @Override
    public double calculateMainDeduction() {
        return 0;
    }

    @Override
    public String getCategory() {
        return "Contractual";
    }
}
