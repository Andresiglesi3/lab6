import java.util.HashSet;
import java.util.Set;

public class ChessController {
    private ChessBoard board;
    private Set<PieceName> usedPieces;
    private IntFigure activePiece;

    // Default Constructor
    public ChessController(){
        this.board = new ChessBoard();
        this.usedPieces = new HashSet<>();
        this.activePiece = null;
    }

    // Check if a piece has already been used using Java Collections
    public boolean isPieceUsed(PieceName name){
        return usedPieces.contains(name);
    }

    // Create a new piece and add it to the usedPieces set
    public IntFigure createPiece(PieceName name, PieceColor color, LocationX X, int Y){
        if(name == null){
            throw new IllegalArgumentException("Select a valid chess piece!");
        }
        if(usedPieces.contains(name)){
            throw new IllegalArgumentException("The piece " + name.name() + " has already been selected.");
        }

        board.verifyCoordinate(X, Y);

        switch(name){
            case PAWN:
                activePiece = new Pawn(name, color, X, Y);
                break;
            case ROOK:
                activePiece = new Rook(name, color, X, Y);
                break;
            case KNIGHT:
                activePiece = new Knight(name, color, X, Y);
                break;
            case BISHOP:
                activePiece = new Bishop(name, color, X, Y);
                break;
            case QUEEN:
                activePiece = new Queen(name, color, X, Y);
                break;
            case KING:
                activePiece = new King(name, color, X, Y);
                break;
            default:
                throw new IllegalArgumentException("Select a valid chess piece!");
        }
        usedPieces.add(name);
        return activePiece;
    }

    // Check movement for the single active piece 
    public boolean tryMoveActivePiece(LocationX targetX, int targetY){
        if(activePiece == null){
            throw new IllegalStateException("No piece is on the board.");
        }
        // Validate target coordinates movement
        board.verifyCoordinate(targetX, targetY);
        // Validate the move
        boolean validMove = activePiece.moveTo(targetX, targetY);

        // Update coordinates if the move is valid
        if(validMove){
            if(activePiece instanceof Figure){
                Figure figure = (Figure) activePiece;
                figure.setX(targetX);
                figure.setY(targetY);
            } else if(activePiece instanceof Bishop){
                Bishop bishop = (Bishop) activePiece;
                bishop.setX(targetX);
                bishop.setY(targetY);
            }
        }
        return validMove;
    }

    // Clear active piece for a new game
    public void clearActivePiece(){
        this.activePiece = null;
    }

    public IntFigure getActivePiece(){
        return this.activePiece;
    }

    public Set<PieceName> getUsedPieces(){
        return this.usedPieces;
    }
}
