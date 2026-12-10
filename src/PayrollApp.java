import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class PayrollApp {

    private PayrollApp() {
    }

    public static void main(String[] args) {

        try {

            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName());

        } catch (Exception ex) {

            System.err.println(
                    "Using the default application appearance.");
        }

        SwingUtilities.invokeLater(() -> {

            PayrollManager manager =
                    new PayrollManager();

            PayrollDashboard dashboard =
                    new PayrollDashboard(manager);

            dashboard.setVisible(true);
        });
    }
}
