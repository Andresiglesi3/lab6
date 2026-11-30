//king class inherits from Queen
public class King extends Queen {

    //default constructor
    public King(){
        super(PieceName.KING, PieceColor.WHITE, LocationX.A, 1);
    }

    //constructor with all parameters
    public King(PieceName name, PieceColor color, LocationX X, int Y){
        super(name, color, X, Y);
    }

    //verify king movement
    @Override
    public boolean moveTo(LocationX X, int Y){
        
        //check target coordinates are valid
        if(X == null || Y < 1 || Y > 8){
            throw new IllegalArgumentException("Invalid coordinates");
        }

        //calculate difference
        int colDiff = Math.abs(X.ordinal() - getX().ordinal());
        int rowDiff = Math.abs(Y - getY());

        //king can only move one square in any direction
        if((colDiff == 0 && rowDiff == 0) ||
           colDiff > 1 || rowDiff > 1){
            return false;
        }

        return true;
    }

    //print specific values
    @Override
    public String toString(){
        return "This "+getName().name()+" is "+getColor().name()+ ", and is at column "+getX().name()+", and row "+getY();
    }
}
