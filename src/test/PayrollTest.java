import java.nio.file.Files;
import java.nio.file.Path;

public class PayrollTest {

    private static int passed = 0;

    private static void check(
            String name,
            double actual,
            double expected) {

        if (Math.abs(actual - expected) > 0.001) {

            throw new AssertionError(
                    name + " failed. Expected "
                            + expected + " but got " + actual);
        }

        passed++;

        System.out.println("PASS: " + name);
    }

    private static void checkTrue(
            String name, boolean condition) {

        if (!condition) {

            throw new AssertionError(
                    name + " failed.");
        }

        passed++;

        System.out.println("PASS: " + name);
    }

    public static void main(String[] args) throws Exception {

        // CREATE SAMPLE EMPLOYEES

        PermanentEmployee permanent =
                new PermanentEmployee(
                        "P1", "Asha", 50, 1000);

        ContractualEmployee contractual =
                new ContractualEmployee(
                        "C1", "Ravi", 0, 100, 10);

        PartTimeEmployee partTime =
                new PartTimeEmployee(
                        "T1", "Meena", 0, 20, 10, 2);

        // TEST PERMANENT EMPLOYEE

        check(
                "Permanent gross salary",
                permanent.calculateGrossSalary(),
                2800);

        check(
                "Permanent main deduction",
                permanent.calculateMainDeduction(),
                120);

        check(
                "Permanent net salary",
                permanent.getNetSalary(),
                2630);

        // TEST CONTRACTUAL EMPLOYEE

        check(
                "Contractual gross salary",
                contractual.calculateGrossSalary(),
                1080);

        check(
                "Contractual main deduction",
                contractual.calculateMainDeduction(),
                0);

        // TEST PART-TIME EMPLOYEE

        check(
                "Part-time gross salary",
                partTime.calculateGrossSalary(),
                350);

        check(
                "Part-time main deduction",
                partTime.calculateMainDeduction(),
                0);

        // TEST PAYROLL MANAGER

        PayrollManager manager =
                new PayrollManager();

        manager.addEmployee(permanent);
        manager.addEmployee(contractual);
        manager.addEmployee(partTime);

        checkTrue(
                "Employee count",
                manager.getEmployees().size() == 3);

        checkTrue(
                "Find employee",
                manager.findEmployee("P1") == permanent);

        check(
                "Total net payroll",
                manager.calculateTotalPayroll(),
                4060);

        // TEST DUPLICATE EMPLOYEE ID

        boolean duplicateRejected = false;

        try {

            manager.addEmployee(
                    new PermanentEmployee(
                            "P1", "Duplicate", 0, 1000));

        } catch (IllegalArgumentException ex) {

            duplicateRejected = true;
        }

        checkTrue(
                "Duplicate employee ID rejected",
                duplicateRejected);

        // TEST CSV EXPORT

        Path csv = Files.createTempFile(
                "payroll-test-", ".csv");

        try {

            PayrollCsvExporter.export(
                    manager.getEmployees(), csv);

            String content = Files.readString(csv);

            checkTrue(
                    "CSV header created",
                    content.startsWith(
                            "Employee ID,Employee Name"));

            checkTrue(
                    "CSV includes employee data",
                    content.contains("Asha")
                            && content.contains("Ravi")
                            && content.contains("Meena"));

        } finally {

            Files.deleteIfExists(csv);
        }

        // TEST EMPLOYEE REMOVAL

        checkTrue(
                "Remove employee",
                manager.removeEmployee("C1"));

        checkTrue(
                "Removed employee no longer found",
                manager.findEmployee("C1") == null);

        System.out.println(
                "\nAll " + passed
                        + " payroll tests passed.");
    }
}
