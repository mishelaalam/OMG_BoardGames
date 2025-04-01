package game.ticTacToe;

import game.Piece;
import game.Player;

public class TicTacToePiece extends Piece {
    public TicTacToePiece(Player owner, int playerNum) {
        super(owner, playerNum);
    }
    @Override
    public String toString(){
        return super.toString(); // "1" or "2"
    }
}
