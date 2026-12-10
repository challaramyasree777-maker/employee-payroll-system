import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

public class PayrollDashboard extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final Color BACKGROUND =
            new Color(245, 247, 250);
    private static final Color NAVY =
            new Color(31, 48, 71);
    private static final Color MUTED =
            new Color(105, 116, 132);
    private static final Color PRIMARY =
            new Color(43, 91, 140);

    private final PayrollManager manager;
    private final DefaultTableModel tableModel;
    private final JTable employeeTable;
    private final JLabel totalPayrollLabel;
    private final JLabel employeeCountLabel;

    public PayrollDashboard(PayrollManager manager) {

        if (manager == null) {
            throw new IllegalArgumentException(
                    "Payroll manager cannot be null.");
        }

        this.manager = manager;

        setTitle("Employee Payroll Management System");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(950, 560));
        setSize(1120, 680);
        setLocationRelativeTo(null);

        JPanel root = new JPanel(
                new BorderLayout(0, 18));

        root.setBackground(BACKGROUND);
        root.setBorder(new EmptyBorder(22, 24, 22, 24));
        setContentPane(root);

        // HEADER

        JPanel header = new JPanel(
                new BorderLayout(20, 0));

        header.setOpaque(false);

        JPanel heading = new JPanel();
        heading.setOpaque(false);
        heading.setLayout(
                new BoxLayout(heading, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Employee Payroll");

        title.setFont(
                new Font("SansSerif", Font.BOLD, 25));
        title.setForeground(NAVY);

        JLabel subtitle = new JLabel(
                "Manage employees and review salary details");

        subtitle.setFont(
                new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);

        heading.add(title);
        heading.add(Box.createVerticalStrut(5));
        heading.add(subtitle);

        header.add(heading, BorderLayout.WEST);

        // PAYROLL SUMMARY

        JPanel summary = new JPanel(
                new GridLayout(2, 1, 0, 5));

        summary.setBackground(Color.WHITE);

        summary.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(224, 229, 236)),
                        new EmptyBorder(10, 16, 10, 16)));

        JLabel summaryTitle =
                new JLabel("TOTAL NET PAYROLL");

        summaryTitle.setFont(
                new Font("SansSerif", Font.BOLD, 10));
        summaryTitle.setForeground(MUTED);

        totalPayrollLabel = new JLabel("₹0.00");

        totalPayrollLabel.setFont(
                new Font("SansSerif", Font.BOLD, 20));
        totalPayrollLabel.setForeground(NAVY);

        summary.add(summaryTitle);
        summary.add(totalPayrollLabel);

        header.add(summary, BorderLayout.EAST);

        root.add(header, BorderLayout.NORTH);

        // EMPLOYEE TABLE

        String[] columns = {
                "Employee ID",
                "Employee Name",
                "Category",
                "Gross Salary",
                "Main Deduction",
                "Other Deduction",
                "Total Deduction",
                "Net Salary"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(
                    int row, int column) {
                return false;
            }
        };

        employeeTable = new JTable(tableModel);

        employeeTable.setFont(
                new Font("SansSerif", Font.PLAIN, 13));

        employeeTable.setForeground(
                new Color(45, 55, 70));

        employeeTable.setRowHeight(32);

        employeeTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        employeeTable.setAutoCreateRowSorter(true);
        employeeTable.setFillsViewportHeight(true);

        employeeTable.setGridColor(
                new Color(232, 236, 241));

        employeeTable.setShowVerticalLines(false);

        employeeTable.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 12));

        employeeTable.getTableHeader().setForeground(NAVY);

        employeeTable.getTableHeader().setBackground(
                new Color(238, 242, 247));

        employeeTable.getTableHeader().setPreferredSize(
                new Dimension(0, 38));

        employeeTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF);

        int[] widths = {
                105, 155, 100, 125,
                125, 125, 125, 125
        };

        for (int i = 0; i < widths.length; i++) {
            employeeTable.getColumnModel()
                    .getColumn(i)
                    .setPreferredWidth(widths[i]);
        }

        JScrollPane scrollPane =
                new JScrollPane(employeeTable);

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        new Color(224, 229, 236)));

        scrollPane.getViewport().setBackground(Color.WHITE);

        root.add(scrollPane, BorderLayout.CENTER);

        // FOOTER AND BUTTONS

        JPanel footer = new JPanel(
                new BorderLayout(12, 0));

        footer.setOpaque(false);

        JPanel info = new JPanel();

        info.setOpaque(false);

        info.setLayout(
                new BoxLayout(info, BoxLayout.Y_AXIS));

        employeeCountLabel =
                new JLabel("0 employees");

        employeeCountLabel.setFont(
                new Font("SansSerif", Font.BOLD, 13));

        employeeCountLabel.setForeground(NAVY);

        JLabel hint = new JLabel(
                "Select an employee to view a salary slip or remove the record.");

        hint.setFont(
                new Font("SansSerif", Font.PLAIN, 11));

        hint.setForeground(MUTED);

        info.add(employeeCountLabel);
        info.add(Box.createVerticalStrut(4));
        info.add(hint);

        footer.add(info, BorderLayout.WEST);

        JPanel actions = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 8, 0));

        actions.setOpaque(false);

        JButton addButton = createButton(
                "Add employee", PRIMARY, Color.WHITE);

        JButton slipButton = createButton(
                "Salary slip",
                new Color(231, 237, 244), NAVY);

        JButton removeButton = createButton(
                "Remove",
                new Color(250, 235, 235),
                new Color(151, 55, 55));

        JButton refreshButton = createButton(
                "Refresh",
                new Color(231, 237, 244), NAVY);

        JButton exportButton = createButton(
                "Export CSV",
                new Color(231, 237, 244), NAVY);

        actions.add(addButton);
        actions.add(slipButton);
        actions.add(removeButton);
        actions.add(refreshButton);
        actions.add(exportButton);

        footer.add(actions, BorderLayout.EAST);

        root.add(footer, BorderLayout.SOUTH);

        // BUTTON ACTIONS

        addButton.addActionListener(
                e -> addEmployee());

        slipButton.addActionListener(
                e -> viewSalarySlip());

        removeButton.addActionListener(
                e -> removeEmployee());

        refreshButton.addActionListener(
                e -> refreshTable());

        exportButton.addActionListener(
                e -> exportCsv());

        refreshTable();
    }

    private JButton createButton(
            String text,
            Color background,
            Color foreground) {

        JButton button = new JButton(text);

        button.setFont(
                new Font("SansSerif", Font.BOLD, 12));

        button.setBackground(background);
        button.setForeground(foreground);
        button.setFocusPainted(false);

        button.setBorder(
                new EmptyBorder(9, 13, 9, 13));

        button.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR));

        return button;
    }

    private void addEmployee() {

        Employee employee =
                EmployeeFormDialog.showDialog(this);

        if (employee == null) {
            return;
        }

        try {
            manager.addEmployee(employee);

            refreshTable();

            JOptionPane.showMessageDialog(
                    this,
                    "Employee added successfully.",
                    "Employee added",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage(),
                    "Unable to add employee",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private Employee getSelectedEmployee() {

        int selectedRow =
                employeeTable.getSelectedRow();

        if (selectedRow < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select an employee from the table first.",
                    "No employee selected",
                    JOptionPane.WARNING_MESSAGE);

            return null;
        }

        int modelRow =
                employeeTable.convertRowIndexToModel(
                        selectedRow);

        String id = tableModel.getValueAt(
                modelRow, 0).toString();

        Employee employee =
                manager.findEmployee(id);

        if (employee == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "The selected employee is no longer available. Refresh the table.",
                    "Employee not found",
                    JOptionPane.WARNING_MESSAGE);
        }

        return employee;
    }

    private void viewSalarySlip() {

        Employee employee = getSelectedEmployee();

        if (employee != null) {
            SalarySlipDialog.showDialog(this, employee);
        }
    }

    private void removeEmployee() {

        Employee employee = getSelectedEmployee();

        if (employee == null) {
            return;
        }

        int answer = JOptionPane.showConfirmDialog(
                this,
                "Remove " + employee.getName()
                        + " (" + employee.getId() + ")?",
                "Confirm employee removal",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (answer == JOptionPane.YES_OPTION) {

            manager.removeEmployee(employee.getId());

            refreshTable();
        }
    }

    private void exportCsv() {

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle(
                "Export payroll to CSV");

        chooser.setSelectedFile(
                new java.io.File("payroll-report.csv"));

        if (chooser.showSaveDialog(this)
                != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try {

            PayrollCsvExporter.export(
                    manager.getEmployees(),
                    chooser.getSelectedFile().toPath());

            JOptionPane.showMessageDialog(
                    this,
                    "Payroll report exported successfully.",
                    "Export complete",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException | IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Could not export the CSV file: "
                            + ex.getMessage(),
                    "Export failed",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    public void refreshTable() {

        tableModel.setRowCount(0);

        java.util.List<Employee> employees =
                manager.getEmployees();

        for (Employee employee : employees) {

            tableModel.addRow(new Object[]{

                    employee.getId(),
                    employee.getName(),
                    employee.getCategory(),

                    money(employee.calculateGrossSalary()),

                    money(employee.calculateMainDeduction()),

                    money(employee.getOtherDeduction()),

                    money(employee.getTotalDeduction()),

                    money(employee.getNetSalary())
            });
        }

        int count = employees.size();

        employeeCountLabel.setText(
                count + (count == 1
                        ? " employee" : " employees"));

        totalPayrollLabel.setText(
                money(manager.calculateTotalPayroll()));
    }

    private static String money(double amount) {

        NumberFormat format =
                NumberFormat.getCurrencyInstance(
                        Locale.forLanguageTag("en-IN"));

        return format.format(amount);
    }
}
