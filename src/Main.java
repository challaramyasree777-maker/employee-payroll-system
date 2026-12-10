public class Main {
    public static void main(String[] args) {
        PayrollManager manager = new PayrollManager();
        PayrollConsole console = new PayrollConsole(manager);
        console.start();
    }
}
