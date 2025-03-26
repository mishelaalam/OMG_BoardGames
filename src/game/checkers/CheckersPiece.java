package game.checkers;

import game.Piece;
import game.Player;

public class CheckersPiece extends Piece {

    private boolean isAlive = true;
    private boolean isKing = false;
    public CheckersPiece(Player owner, int playerNum) {
        super(owner, playerNum);
    }

    @Override
    public String toString() {
        if (isAlive && !isKing) {
            return "you guys decideee";
        } else if (isAlive && isKing) {
            return "adfa";
        }

        return "*"; // BETTER YET, WHEN A PIECE DIES,
                    // JUST CREATE ANOTHER NULL PIECE AND REPLEACE IT THERE
    }
}
