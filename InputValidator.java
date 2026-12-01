// To check if X is between A-H and Y is between 1-8 
// and color is either WHITE or BLACK
// also prevents any invalid inputs.

public class InputValidator {

    // Checks the X coordinate
    public static boolean validX(String x) {
        return x != null && x.length() == 1 && "ABCDEFGH".contains(x.toUpperCase());
    }

    // Checks the Y coordinate
    public static boolean validY(String y) {
        try {
            int row = Integer.parseInt(y);
            return row >= 1 && row <= 8;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // Checks the piece color
    public static boolean validColor(String color) {
        return "WHITE".equalsIgnoreCase(color) || "BLACK".equalsIgnoreCase(color);
    }
}