import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

    private static void createAndShowGUI(){
        JFrame frame=new JFrame("Chess");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(750, 750);

        JPanel boardContainerPanel=new JPanel(new GridLayout(8, 8));
        JPanel[][] boardCellArray=new JPanel[8][8];
        for(int row=0;row<8;row++){
            for(int col=0;col<8;col++){
                JPanel boardCell=new JPanel(new GridLayout());
                boolean isWhite=(row+col)%2==0;
                boardCell.setBackground(isWhite ? Color.WHITE:Color.GRAY);
                boardCellArray[row][col]=boardCell;
                boardContainerPanel.add(boardCell);
            }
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

        JButton placePieceButton=new JButton("Place Piece");
        controlPanel.add(placePieceButton);

        frame.add(controlPanel,BorderLayout.SOUTH);

        Figure[][] gameBoard=new Figure[8][8];

        // placePieceButton.addActionListener(e ->{
        //     String[] positions=initRowCol.getText().split(",");
        //     String colorIn=color.getText();
        //     try{
        //         LocationX X = LocationX.valueOf(positions[1].trim());
        //         PieceColor pieceColor = PieceColor.valueOf(colorIn);
        //         int Y = Integer.parseInt(positions[0].trim());
        //     } catch (IllegalArgumentException err){
        //         JDialog errMessage = new JDialog(frame,"Incorrect Information");
        //         JLabel message=new JLabel("At least one of the inputs is incorrect");
        //         errMessage.add(message);
        //         errMessage.setSize(250, 100);
        //         errMessage.setVisible(true);
        //     }
            //create piece(s)
        // });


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
