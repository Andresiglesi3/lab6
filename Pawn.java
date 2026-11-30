//pawn class inherits from Figure
public class Pawn extends Figure{
    //default constructor
    public Pawn(){
        super(PieceName.PAWN, PieceColor.WHITE,LocationX.A,1);
    }

    //normal constructor/will all params (name, color, X, Y)
    public Pawn(PieceName name,PieceColor color,LocationX X,int Y){
        super(name, color, X, Y);
    }

    //verify pawn movement
    public boolean moveTo(LocationX X,int Y){
        if(X==null || Y < 1 || Y > 8){
            throw new IllegalArgumentException("Invalid coordinates");
        }
        //check if move remains in same col
        if(getX()!=X){
            return false;
        }
    
        //verify move depending on color
        if(getColor()==PieceColor.WHITE && (Y!=getY()+1)){
            return false;
        } else if(getColor()==PieceColor.BLACK && (Y!=getY()-1)){
            return false;
        }

        return true;
    }

    @Override
    //override toString to print specific values
    public String toString(){
        return "This "+getName().name()+" is "+getColor().name()+
        ", and is at column "+getX().name()+", and row "+getY();
    }
}
