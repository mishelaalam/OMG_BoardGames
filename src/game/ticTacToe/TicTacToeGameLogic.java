package game.ticTacToe;

import game.IGameLogic;
import game.Player;

public class TicTacToeGameLogic implements IGameLogic {

    TicTacToeBoard board = new TicTacToeBoard;

    public TicTacToeGameLogic(TicTacToeBoard board) {

    }
    @Override
    private static boolean CheckWin(Player player) {
        // Check for horizontal wins
        for (int i = 0; i < 3; i++) {
            if (isRowWin(i)) {
                return true;
            }
        }

        // Checking for any vertical wins
        for (int i = 0; i < 3; i++) {
            if (isColWin(i)) {
                return true;
            }
        }

        // Checking for any diagonal wins
        if (isDiag1Win() || isDiag2Win()) {
            return true;
        }

        // If none of the above checks passed, there is no winner
        return false;
    }

    // Check if the given row has a winning combination
    private static boolean isRowWin(int row) {
    if (board[row][0] == ' ') {
        return false; // If the first cell of the row is empty, no win is possible IN THE ROW
    }
    
    for (int col = 1; col < board[row].length; col++) {
        if (board[row][col] != board[row][col - 1]) {
            return false; // If any element in the row is different, return false
        }
    }
    return true; // All elements in the row are the same
    }

    // Check if the given column has a winning combination
    private static boolean isColWin(int col) {
    char first = board[0][col];
    if (first = '') return false;

    for (int row = 1; row < board.length; row++) {
        if (board[row][col] != first) {
            return false;
        }
    }
    return true;


    // Check if the first diagonal has a winning combination
    private static boolean isDiag1Win() {
    char first = board[0][0];
    if (first == ' ') return false;

    for (int i = 1; i < board.length; i++) {
        if (board[i][i] != first) {
            return false;
        }
    }
    return true;
}

    // Check if the second diagonal has a winning combination
    private static boolean isDiag2Win() {
    int n = board.length;
    char first = board[0][n - 1];
    if (first == ' ') return false;

    for (int i = 1; i < n; i++) {
        if (board[i][n - 1 - i] != first) {
            return false;
        }
    }
    return true;
}

    @Override
    public boolean checkDraw() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    Override
    public void updateBoard();

    @Override
    public boolean isValidMove(int row, int column) {
        return row >= 0 && row < SIZE && column >= 0 && column < SIZE && board[row][column] == ' ';
    }

}
