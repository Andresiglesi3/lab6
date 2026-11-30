//abstract class, implements intfigure
public abstract class Figure implements IntFigure {
    private PieceName name;
    private PieceColor color;
    private LocationX X;
    private int Y;

    //default constructor
    public Figure(){
        this.name=PieceName.PIECE; this.color=PieceColor.WHITE;
        this.X=LocationX.A; this.Y=1;
    }

    //normal constructor/will all attributes (name,color,X,Y)
    public Figure(PieceName name,PieceColor color,LocationX X,int Y){
        this.name=name; this.color=color;
        this.X=X; this.Y=Y;
    }

    //partial implementation of moveTo method
    public abstract boolean moveTo(LocationX X,int Y);

    //getters
    public PieceName getName(){
        return this.name;
    }
    public PieceColor getColor(){
        return this.color;
    }
    public LocationX getX(){
        return this.X;
    }
    public int getY(){
        return this.Y;
    }

    //setters
    public void setX(LocationX X){
        this.X=X;
    }
    public void setY(int Y){
        this.Y=Y;
    }
}
