import javax.swing.JOptionPane;

public class ErrorHandler {

//Displays an error message, using a JOptionPane box.

    public static void showError(String message) {
        JOptionPane.showMessageDialog(null, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}