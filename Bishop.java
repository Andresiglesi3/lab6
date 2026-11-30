//bishop class implements IntFigure interface
public class Bishop implements IntFigure {

    //attributes
    private PieceName name;
    private PieceColor color;
    private LocationX X;
    private int Y;

    //default constructor
    public Bishop(){
        this(PieceName.BISHOP, PieceColor.WHITE, LocationX.A, 1);
    }

    //constructor with all parameters
    public Bishop(PieceName name, PieceColor color, LocationX X, int Y){
        if(name != PieceName.BISHOP){
            throw new IllegalArgumentException("Invalid bishop name");
        }

        //initialize attributes using setters
        this.name = name;
        //setters to invalidate wrong input values
        setColor(color);
        setX(X);
        setY(Y);
    }

    //getters 
    public PieceName getName(){
        return name;
    }

    public PieceColor getColor(){
        return color;
    }

    public LocationX getX(){
        return X;
    }

    public int getY(){
        return Y;
    }

    //setters with validation
    public void setColor(PieceColor color){
        if(color == null){
            throw new IllegalArgumentException("Invalid color");
        }
        this.color = color;
    }

    public void setX(LocationX X){
        if(X == null){
            throw new IllegalArgumentException("Invalid column");
        }
        this.X = X;
    }

    public void setY(int Y){
        if(Y < 1 || Y > 8){
            throw new IllegalArgumentException("Invalid row");
        }
        this.Y = Y;
    }

    //verify movement rules: override IntFigure's moveTo method
    @Override
    public boolean moveTo(LocationX X, int Y){

        //check if target coordinates are insde the board
        if(X == null || Y < 1 || Y > 8){
            throw new IllegalArgumentException("Invalid target coordinates");
        }

        //calculate difference
        int colDiff = Math.abs(X.ordinal() - getX().ordinal());
        int rowDiff = Math.abs(Y - getY());

        //check if move is diagonal and changes location
        return colDiff == rowDiff && colDiff != 0;
    }

    //=print the specific values
    @Override
    public String toString(){
        return "This "+getName().name()+" is "+getColor().name()+ ", and is at column "+getX().name()+", and row "+getY();
    }
}
