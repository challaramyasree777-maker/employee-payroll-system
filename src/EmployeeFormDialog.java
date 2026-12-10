import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class EmployeeFormDialog {

    private EmployeeFormDialog() {
    }

    public static Employee showDialog(Component parent) {

        JTextField idField = new JTextField(18);
        JTextField nameField = new JTextField(18);

        JComboBox<String> typeBox = new JComboBox<>(
                new String[]{
                        "Permanent",
                        "Contractual",
                        "Part-time"
                });

        JTextField deductionField =
                new JTextField("0", 18);

        JTextField basicSalaryField =
                new JTextField(18);

        JTextField hourlyRateField =
                new JTextField(18);

        JTextField hoursWorkedField =
                new JTextField(18);

        JTextField shiftsField =
                new JTextField("0", 18);

        JPanel form = new JPanel();

        form.setLayout(
                new BoxLayout(form, BoxLayout.Y_AXIS));

        form.setBorder(
                new EmptyBorder(10, 12, 10, 12));

        JPanel idRow =
                createRow("Employee ID", idField);

        JPanel nameRow =
                createRow("Employee name", nameField);

        JPanel typeRow =
                createRow("Employee type", typeBox);

        JPanel deductionRow =
                createRow("Other deduction", deductionField);

        JPanel basicRow =
                createRow("Basic monthly salary", basicSalaryField);

        JPanel rateRow =
                createRow("Hourly rate", hourlyRateField);

        JPanel hoursRow =
                createRow("Hours worked", hoursWorkedField);

        JPanel shiftsRow =
                createRow("Number of shifts", shiftsField);

        form.add(idRow);
        form.add(nameRow);
        form.add(typeRow);
        form.add(deductionRow);
        form.add(basicRow);
        form.add(rateRow);
        form.add(hoursRow);
        form.add(shiftsRow);

        Runnable updateFields = () -> {

            int selected = typeBox.getSelectedIndex();

            boolean permanent = selected == 0;

            basicRow.setVisible(permanent);
            rateRow.setVisible(!permanent);
            hoursRow.setVisible(!permanent);
            shiftsRow.setVisible(selected == 2);

            form.revalidate();
            form.repaint();
        };

        typeBox.addActionListener(
                e -> updateFields.run());

        updateFields.run();

        while (true) {

            int result = JOptionPane.showConfirmDialog(
                    parent,
                    form,
                    "Add employee",
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.PLAIN_MESSAGE);

            if (result != JOptionPane.OK_OPTION) {
                return null;
            }

            try {

                String id = requiredText(
                        idField.getText(), "Employee ID");

                String name = requiredText(
                        nameField.getText(), "Employee name");

                double otherDeduction = readAmount(
                        deductionField.getText(),
                        "Other deduction");

                switch (typeBox.getSelectedIndex()) {

                    case 0:

                        return new PermanentEmployee(
                                id,
                                name,
                                otherDeduction,
                                readAmount(
                                        basicSalaryField.getText(),
                                        "Basic salary"));

                    case 1:

                        return new ContractualEmployee(
                                id,
                                name,
                                otherDeduction,
                                readAmount(
                                        hourlyRateField.getText(),
                                        "Hourly rate"),
                                readAmount(
                                        hoursWorkedField.getText(),
                                        "Hours worked"));

                    case 2:

                        return new PartTimeEmployee(
                                id,
                                name,
                                otherDeduction,
                                readAmount(
                                        hourlyRateField.getText(),
                                        "Hourly rate"),
                                readAmount(
                                        hoursWorkedField.getText(),
                                        "Hours worked"),
                                readShifts(shiftsField.getText()));

                    default:

                        throw new IllegalArgumentException(
                                "Select an employee type.");
                }

            } catch (IllegalArgumentException ex) {

                JOptionPane.showMessageDialog(
                        parent,
                        ex.getMessage(),
                        "Check employee details",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static JPanel createRow(
            String labelText, JComponent input) {

        JPanel row = new JPanel(
                new BorderLayout(12, 0));

        row.setBorder(
                new EmptyBorder(4, 0, 4, 0));

        JLabel label = new JLabel(labelText);

        label.setPreferredSize(
                new Dimension(155, 28));

        row.add(label, BorderLayout.WEST);
        row.add(input, BorderLayout.CENTER);

        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        return row;
    }

    private static String requiredText(
            String value, String fieldName) {

        String cleaned = value.trim();

        if (cleaned.isEmpty()) {

            throw new IllegalArgumentException(
                    fieldName + " is required.");
        }

        return cleaned;
    }

    private static double readAmount(
            String value, String fieldName) {

        try {

            double amount =
                    Double.parseDouble(value.trim());

            if (!Double.isFinite(amount) || amount < 0) {

                throw new IllegalArgumentException(
                        fieldName
                                + " must be a finite, non-negative number.");
            }

            return amount;

        } catch (NumberFormatException ex) {

            throw new IllegalArgumentException(
                    "Enter a valid number for "
                            + fieldName + ".");
        }
    }

    private static int readShifts(String value) {

        try {

            int shifts =
                    Integer.parseInt(value.trim());

            if (shifts < 0) {

                throw new IllegalArgumentException(
                        "Number of shifts cannot be negative.");
            }

            return shifts;

        } catch (NumberFormatException ex) {

            throw new IllegalArgumentException(
                    "Enter a valid whole number for number of shifts.");
        }
    }
}
