package game.ticTacToe;

import game.Board;
import game.Piece;
import game.Player;
import game.NullPiece;


public class TicTacToeBoard extends Board {

    private final String type;

    public TicTacToeBoard(int rows, int columns) {
        super(rows, columns); // super handles NullPiece population
        this.type = "TicTacToe";
    }

    public Piece getPiece(int row, int column) {
        return getPieceAt(row, column); // calls protected method from Board
    }

    public void setPiece(int row, int column, Piece piece) {
        setPieceAt(row, column, piece); // calls protected method from Board
    }

    public String getType() {
        return this.type;
    }



}
