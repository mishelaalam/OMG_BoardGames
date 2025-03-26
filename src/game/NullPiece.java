package game;

public class NullPiece extends Piece {

    // TODO: WARNING: NULL PLAYER?
    public NullPiece() {
        super(null, -1); // assigns the playNumber to an invalid number

    }

    @Override
    public String toString() {
        return "*";
    }
}
