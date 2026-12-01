public class ChessEventHandler {

    private ChessController controller;

    //Constructor
    public ChessEventHandler(ChessController controller) {
        this.controller = controller;
    }

    // Validate and place a chess piece
    public boolean placeSelectedPiece(PieceName name, String color, String x, String y) {

        if (!InputValidator.validColor(color)) {
            ErrorHandler.showError("Invalid color! Enter WHITE or BLACK.");
            return false;
        }

        if (!InputValidator.validX(x)) {
            ErrorHandler.showError("Invalid X coordinate! Enter A-H.");
            return false;
        }

        if (!InputValidator.validY(y)) {
            ErrorHandler.showError("Invalid Y coordinate! Enter 1-8.");
            return false;
        }

        if (controller.isPieceUsed(name)) {
            ErrorHandler.showError("This piece has already been selected!");
            return false;
        }

        if (controller.getActivePiece() != null) {
            ErrorHandler.showError("Clear the board before placing another piece.");
            return false;
        }

        try {
            PieceColor pieceColor = PieceColor.valueOf(color.toUpperCase());
            LocationX positionX = LocationX.valueOf(x.toUpperCase());
            int positionY = Integer.parseInt(y);

            controller.createPiece(name, pieceColor, positionX, positionY);

            return true;

        } catch (IllegalArgumentException e) {
            ErrorHandler.showError(e.getMessage());
            return false;
        }
    }

    // Validate and move the selected chess piece
    public boolean verifyMove(String x, String y) {

        // Check if a piece is currently on the board
        if (controller.getActivePiece() == null) {
            ErrorHandler.showError("No piece has been placed!");
            return false;
        }

        // Validate X coordinate
        if (!InputValidator.validX(x)) {
            ErrorHandler.showError("Invalid X coordinate! Enter A-H.");
            return false;
        }

        // Validate Y coordinate
        if (!InputValidator.validY(y)) {
            ErrorHandler.showError("Invalid Y coordinate! Enter 1-8.");
            return false;
        }

        try {
            // Convert inputs into the correct data types
            LocationX targetX = LocationX.valueOf(x.toUpperCase());
            int targetY = Integer.parseInt(y);

            // Check the movement
            if (controller.tryMoveActivePiece(targetX, targetY)) {
                return true;
            } else {
                ErrorHandler.showError("Invalid chess movement!");
                return false;
            }

        } catch (Exception e) {
            ErrorHandler.showError(e.getMessage());
            return false;
        }
    }
    
    // Method that allows the user to enter another target position
    public boolean anotherTarget() {

        if (controller.getActivePiece() == null) {
            ErrorHandler.showError("No piece has been placed!");
            return false;
        }

        return true;
    }

    // Method that allows the user to select another chess piece
    public void selectNewPiece() {
        controller.clearActivePiece();
    }

    // Method to terminate the game
    public void terminateGame() {
        System.exit(0);
    }

}