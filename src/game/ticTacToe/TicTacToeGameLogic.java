package game.ticTacToe;

import game.IGameLogic;
import game.Move;
import game.Player;

public class TicTacToeGameLogic implements IGameLogic {

    TicTacToeBoard board;
    public TicTacToeGameLogic(TicTacToeBoard board) {

        this.board = board;
    }

    @Override
    public boolean checkWin(Player player) {
        return false;
    }

    @Override
    public boolean checkDraw() {
        return false;
    }

    /**
     * Reflects the change in the board after a piece is placed on the GUI board
     * @param move The move made and is to be reflected on the board
     * @param player The player who made the move
     */
    @Override
    public void updateBoard(Move move, Player player) {
        board.updateBoard(move, new TicTacToePiece(player, player.getPlayerNum()));
    }

    @Override
    public boolean isValidMove(Move move) {
        return false;
    }
//    @Override
//    private boolean CheckWin(Player player) {
//        // Check for horizontal wins
//        for (int i = 0; i < 3; i++) {
//            if (isRowWin(i)) {
//                return true;
//            }
//        }
//
//        // Checking for any vertical wins
//        for (int i = 0; i < 3; i++) {
//            if (isColWin(i)) {
//                return true;
//            }
//        }
//
//        // Checking for any diagonal wins
//        if (isDiag1Win() || isDiag2Win()) {
//            return true;
//        }
//
//        // If none of the above checks passed, there is no winner
//        return false;
//    }
//
//    // Check if the given row has a winning combination
//    private boolean isRowWin(int row) {
//    if (grid[row][0] == ' ') {
//        return false; // If the first cell of the row is empty, no win is possible IN THE ROW
//    }
//
//    for (int col = 1; col < grid[row].length; col++) {
//        if (grid[row][col] != grid[row][col - 1]) {
//            return false; // If any element in the row is different, return false
//        }
//    }
//    return true; // All elements in the row are the same
//    }
//
//    // Check if the given column has a winning combination
//    private boolean isColWin(int col) {
//        char first = grid[0][col];
//        if (first = '') return false;
//
//        for (int row = 1; row < grid.length; row++) {
//            if (grid[row][col] != first) {
//                return false;
//            }
//        }
//        return true;
//
//
//        // Check if the first diagonal has a winning combination
//        private boolean isDiag1Win () {
//            char first = grid[0][0];
//            if (first == ' ') return false;
//
//            for (int i = 1; i < grid.length; i++) {
//                if (grid[i][i] != first) {
//                    return false;
//                }
//            }
//            return true;
//        }
//
//        // Check if the second diagonal has a winning combination
//        private boolean isDiag2Win () {
//            int n = grid.length;
//            char first = grid[0][n - 1];
//            if (first == ' ') return false;
//
//            for (int i = 1; i < n; i++) {
//                if (grid[i][n - 1 - i] != first) {
//                    return false;
//                }
//            }
//            return true;
//        }
//
//        @Override
//        public boolean checkDraw () {
//            for (int i = 0; i < SIZE; i++) {
//                for (int j = 0; j < SIZE; j++) {
//                    if (board[i][j] == ' ') {
//                        return false;
//                    }
//                }
//            }
//            return true;
//
//            @Override
//            public boolean isValidMove ( int row, int column){
//                return row >= 0 && row < SIZE && column >= 0 && column < SIZE && board[row][column] == ' ';
//            }
//
//        }
//    }
}