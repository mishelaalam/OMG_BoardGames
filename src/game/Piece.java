package game;

public abstract class Piece {

    private Player owner;
    private int playerNum;
//    private String xPiece = "X";
//    private String oPiece = "O";
//

    public Piece(Player owner, int playerNum) {
        this.owner = owner;
        this.playerNum = playerNum;
    }

    @Override
    public String toString() {
        if (playerNum == 1) {
            return "1";
        }

        return "2";
    }

//    /**
//     * Parse through the Board grid and determine if the piece located in the square is X or O
//     *
//     * @param grid
//     * @return X or O depending on the value stored in the grid search
//     */
//    public String getType(Piece[][] grid) {
//        for (int i = 0; i < grid.length; i++) {
//            for (int j = 0; j < grid[i].length; j++) {
//                if (grid[i][j].equals("X")) {
//                    return xPiece;
//                } else if (grid[i][j].equals("O")) {
//                    return oPiece;
//                }
//            }
//        }
//        return "";
//    }

    public Player getOwner() {
        return owner;
    }

    public int getPlayerNum() {
        return this.playerNum;
    }
}
