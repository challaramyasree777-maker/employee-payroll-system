import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

public class PayrollCsvExporter {

    private PayrollCsvExporter() {
    }

    public static void export(
            List<Employee> employees, Path path)
            throws IOException {

        if (employees == null) {

            throw new IllegalArgumentException(
                    "Employee list cannot be null.");
        }

        if (path == null) {

            throw new IllegalArgumentException(
                    "Export path cannot be null.");
        }

        Path absolutePath = path.toAbsolutePath();

        Path parent = absolutePath.getParent();

        if (parent != null) {
            Files.createDirectories(parent);
        }

        try (BufferedWriter writer =
                     Files.newBufferedWriter(
                             absolutePath,
                             StandardCharsets.UTF_8)) {

            writer.write(
                    "Employee ID,Employee Name,Category,Gross Salary," +
                    "Main Deduction,Other Deduction,Total Deduction,Net Salary");

            writer.newLine();

            for (Employee employee : employees) {

                writer.write(String.join(",",

                        csv(employee.getId()),

                        csv(employee.getName()),

                        csv(employee.getCategory()),

                        number(employee.calculateGrossSalary()),

                        number(employee.calculateMainDeduction()),

                        number(employee.getOtherDeduction()),

                        number(employee.getTotalDeduction()),

                        number(employee.getNetSalary())
                ));

                writer.newLine();
            }
        }
    }

    private static String number(double value) {

        return String.format(
                Locale.ROOT, "%.2f", value);
    }

    private static String csv(String value) {

        String safeValue =
                value == null ? "" : value;

        return "\"" +
                safeValue.replace("\"", "\"\"") +
                "\"";
    }
}
