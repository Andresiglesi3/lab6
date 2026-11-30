//queen class inheriting from Rook
public class Queen extends Rook{

    //default constructor
    public Queen(){
        super(PieceName.QUEEN, PieceColor.WHITE, LocationX.A, 1);
    }

    //constructor with all parameters
    public Queen(PieceName name, PieceColor color, LocationX X, int Y){
        super(name, color, X, Y);
    }

    //verify queen movement 
    @Override
    public boolean moveTo(LocationX X, int Y){
        //check coordinates are within the board
        if(X == null || Y < 1 || Y > 8){
            throw new IllegalArgumentException("Invalid coordinates");
        }

        // Check if rook movement is valid
        if(super.moveTo(X, Y)){
            return true;
        }

        //calculate difference
        int colDiff = Math.abs(X.ordinal() - getX().ordinal());
        int rowDiff = Math.abs(Y - getY());

        //check move
        return colDiff == rowDiff && colDiff != 0;
    }

    //print specific values
    @Override
    public String toString(){
        return "This "+getName().name()+" is "+getColor().name()+ ", and is at column "+getX().name()+", and row "+getY();
    }
}
