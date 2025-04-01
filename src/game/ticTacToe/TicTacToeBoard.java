package game.ticTacToe;

import game.Board;
import game.Piece;
import game.NullPiece;


public class TicTacToeBoard extends Board {

    private String type;

    public TicTacToeBoard(int rows, int columns) {
        super(rows, columns);
        this.type = "TicTacToe";
    }

    public String getType() {
        return type;
    }

    public void updateBoard(int row, int column, Piece piece) {
//maybe?
        if (!(getPieceAt(row, column) instanceof NullPiece)) {
            throw new IllegalStateException("Cell is already occupied.");
        }
        setPieceAt(row, column, piece);
    }

    @Override
    public int getRows(){
        return super.getRows();
    }

    @Override
    public int getCols(){
        return super.getCols();
    }

    @Override
    public String toString() {
        return super.toString();
    }


}
