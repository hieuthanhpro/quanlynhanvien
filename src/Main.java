import view.EmployeeFrame;

public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new EmployeeFrame().setVisible(true);
        });
    }
}
