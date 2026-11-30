//ChesBoard class implements the IntChessBoard interface
public class ChessBoard{
    public static final int MAX_ROW=8;
    public static final int MIN_ROW=1;

    public boolean verifyCoordinate(LocationX X,int Y){
        if (Y<MIN_ROW || Y>MAX_ROW || X==null){
            throw new IllegalArgumentException("Invalid coordinate");
        }
        return true;
    }
}
