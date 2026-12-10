public class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;
    private int shifts;

    public PartTimeEmployee(String id, String name, double otherDeduction,
                            double hourlyRate, double hoursWorked, int shifts) {
        super(id, name, otherDeduction);

        if (hourlyRate < 0 || hoursWorked < 0 || shifts < 0) {
            throw new IllegalArgumentException(
                "Rate, hours and shifts cannot be negative."
            );
        }

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
        this.shifts = shifts;
    }

    @Override
    public double calculateGrossSalary() {
        double shiftAllowance = shifts * 75.0;
        return hourlyRate * hoursWorked + shiftAllowance;
    }

    @Override
    public double calculateMainDeduction() {
        return 0;
    }

    @Override
    public String getCategory() {
        return "Part-time";
    }
}
