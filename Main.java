import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

    private static void createAndShowGUI(){
        //Objects for the controller and event handler
        ChessController controller = new ChessController();
        ChessEventHandler handler = new ChessEventHandler(controller);

        JFrame frame=new JFrame("Chess");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1280, 720);

        JPanel boardContainerPanel=new JPanel(new GridLayout(9, 9));
        JPanel[][] boardCellArray=new JPanel[9][9];
        for(int row=0;row<9;row++){
            for(int col=0;col<9;col++){
                JPanel boardCell=new JPanel(new GridLayout());
                boolean isWhite=(row+col)%2==0;
                boardCell.setBackground(isWhite ? Color.WHITE:Color.GRAY);
                boardCellArray[row][col]=boardCell;
                boardContainerPanel.add(boardCell);
            }
        }

        for(int row=0;row<8;row++){
            boardCellArray[row][0].add(new JLabel(Integer.toString(8-row)));
        }
        String charLabels="ABCDEFGH";
        for(int col=1;col<=8;col++){
            boardCellArray[8][col].add(new JLabel(charLabels.substring(col-1,col)));
        }

        frame.add(boardContainerPanel,BorderLayout.CENTER);

        PieceName [] pieces=PieceName.values();
        JComboBox<PieceName> pieceSelector=new JComboBox<>(pieces);

        JButton clearButton=new JButton("Clear Board");

        JPanel controlPanel=new JPanel();

        controlPanel.add(new JLabel("Piece Type:"));
        controlPanel.add(pieceSelector);

        controlPanel.add(new JLabel("Initial Position (Column,Row):"));
            JTextField initRowCol= new JTextField();
            initRowCol.setPreferredSize(new Dimension(50,25));
        controlPanel.add(initRowCol);

        controlPanel.add(new JLabel("Color:"));
            JTextField color= new JTextField();
            color.setPreferredSize(new Dimension(50,25));
        controlPanel.add(color);

        //Added the verify move button and target position input field to the control panel
        JButton placePieceButton=new JButton("Place Piece");
        controlPanel.add(placePieceButton);

        // Target position input
        controlPanel.add(new JLabel("Target Position (Column,Row):"));

        JTextField targetRowCol = new JTextField();
        targetRowCol.setPreferredSize(new Dimension(50,25));
        controlPanel.add(targetRowCol);

        // Verify Move button
        JButton verifyMoveButton = new JButton("Verify Move");
        controlPanel.add(verifyMoveButton);

        //Clear button
        controlPanel.add(clearButton);

        // Exit button
        JButton exitButton = new JButton("Exit Game");
        controlPanel.add(exitButton);

        frame.add(controlPanel,BorderLayout.SOUTH);

        Figure[][] gameBoard=new Figure[8][8];

        //Action listener for the place piece button
        placePieceButton.addActionListener(e -> {

            String[] positions = initRowCol.getText().split(",");
            String colorIn = color.getText().trim();
            PieceName name = (PieceName) pieceSelector.getSelectedItem();

            // Check that two coordinates were entered
            if (positions.length != 2) {
                ErrorHandler.showError("Enter coordinates as Column,Row.");
                return;
            }

            String X = positions[0].trim();
            String Y = positions[1].trim();

            // Validate and create the piece
            if (handler.placeSelectedPiece(name, colorIn, X, Y)) {

                int row = 8 - Integer.parseInt(Y);
                int col = LocationX.valueOf(X.toUpperCase()).ordinal() + 1;

                JLabel pieceLabel = new JLabel(name.name(), SwingConstants.CENTER);

                boardCellArray[row][col].add(pieceLabel);
                boardCellArray[row][col].revalidate();
                boardCellArray[row][col].repaint();
            }
        });

        // Action listener for the verify move button
        verifyMoveButton.addActionListener(e -> {

        String[] positions = targetRowCol.getText().split(",", -1);

        // Check that two coordinates were entered
        if (positions.length != 2) {
            ErrorHandler.showError("Enter coordinates as Column,Row.");
            return;
        }

        String X = positions[0].trim();
        String Y = positions[1].trim();

        // check the movement
        if (handler.verifyMove(X, Y)) {

            int row = 8 - Integer.parseInt(Y);
            int col = LocationX.valueOf(X.toUpperCase()).ordinal() + 1;

            // Find the current piece on the board
            for (int r = 0; r < 8; r++) {
                for (int c = 1; c <= 8; c++) {

                    if (boardCellArray[r][c].getComponentCount() > 0) {

                        // Get the chess piece
                        Component piece = boardCellArray[r][c].getComponent(0);

                        // Remove the piece from its old position
                        boardCellArray[r][c].removeAll();
                        boardCellArray[r][c].revalidate();
                        boardCellArray[r][c].repaint();

                        // Place the piece at its new position
                        boardCellArray[row][col].add(piece);
                        boardCellArray[row][col].revalidate();
                        boardCellArray[row][col].repaint();

                        return;
                    }
                }
            }
        }
    });

    //Action listener for clear board button
    clearButton.addActionListener(e -> {

        //Clear active piece from controller
        handler.selectNewPiece();

        //Remove piece from chessboard
        for (int row = 0; row < 8; row++) {
            for (int col = 1; col <= 8; col++) {

                boardCellArray[row][col].removeAll();
                boardCellArray[row][col].revalidate();
                boardCellArray[row][col].repaint();
            }
        }

        //Clears inputs
        initRowCol.setText("");
        targetRowCol.setText("");
        color.setText("");
    });
    
    // Action listener for the exit button
    exitButton.addActionListener(e -> {
        handler.terminateGame();
    });
    frame.setVisible(true);
    }

    private static void placeImage(JPanel[][] boardCellArray, int row, LocationX col, String imagePath){
        boardCellArray[row][col.ordinal()].removeAll();

        ImageIcon icon= new ImageIcon(imagePath);
        Image scaledImage = icon.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon=new ImageIcon(scaledImage);

        JLabel pieceLabel=new JLabel(scaledIcon);
        boardCellArray[row][col.ordinal()].add(pieceLabel);
        boardCellArray[row][col.ordinal()].revalidate();
        boardCellArray[row][col.ordinal()].repaint();  
    }
}
