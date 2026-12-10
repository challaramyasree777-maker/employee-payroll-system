import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Component;
import java.util.Locale;

public class SalarySlipDialog {

    private SalarySlipDialog() {
    }

    public static void showDialog(
            Component parent, Employee employee) {

        if (employee == null) {
            return;
        }

        String slip = String.format(
                Locale.ROOT,

                "                 SALARY SLIP%n" +
                "------------------------------------------%n" +
                "Employee ID       : %s%n" +
                "Employee Name     : %s%n" +
                "Employee Category : %s%n" +
                "------------------------------------------%n" +
                "Gross Salary      : %12.2f%n" +
                "Main Deduction    : %12.2f%n" +
                "Other Deduction   : %12.2f%n" +
                "Total Deduction   : %12.2f%n" +
                "------------------------------------------%n" +
                "NET SALARY        : %12.2f%n" +
                "------------------------------------------%n",

                employee.getId(),
                employee.getName(),
                employee.getCategory(),

                employee.calculateGrossSalary(),
                employee.calculateMainDeduction(),
                employee.getOtherDeduction(),
                employee.getTotalDeduction(),
                employee.getNetSalary());

        JTextArea area = new JTextArea(slip, 16, 43);

        area.setEditable(false);
        area.setFocusable(false);

        area.setFont(
                new java.awt.Font(
                        java.awt.Font.MONOSPACED,
                        java.awt.Font.PLAIN,
                        13));

        area.setBorder(
                new EmptyBorder(12, 14, 12, 14));

        JOptionPane.showMessageDialog(
                parent,
                new JScrollPane(area),
                "Salary slip - " + employee.getId(),
                JOptionPane.INFORMATION_MESSAGE);
    }
}
