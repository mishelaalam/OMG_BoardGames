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



}
