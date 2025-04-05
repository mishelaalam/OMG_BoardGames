package game;


public abstract class Board {
    private final int rows; // Number of rows for the board
    private final int columns; // Number of columns for the board
    private Piece[][] grid;
    /**
     * Removes a user from the database
     * @param rows  for size of board
     * @param columns for size of board
     */
    public Board(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        this.grid = new Piece[rows][columns];
        for (int i = rows - 1; i >= 0; i--) {
            for (int j = columns - 1; j >=0; j--) {
                this.grid[i][j] = new NullPiece();
            }
        }
    }
    /**
     * get row count for the board
     *
     */
    public int getRows() {
        return this.rows;
    }

    /**
     * get column count for the board
     *
     */
    public int getCols() {
        return this.columns;
    }
    /**
     * get grid
     *
     */
//    public Piece[][] getGrid() {return this.grid;}
    /**
     * set grid
     *
     */

    @Override
    public String toString() {
        String output = "";
        for(Piece[] rowpieces: grid){
            for(Piece colpiece: rowpieces){
                output = output + colpiece.toString();
            }
            output = output + "\n";
        }
        return output;
    }

    /**
     * Modifies the grid of the board to reflect a change in the position of a given piece
     * @param move The move made from a player, which contains the desired coordinates of a piece
     * @param piece The piece we want to move
     */
    public void updateBoard(Move move, Piece piece) {
        setPieceAt(move.getGoalRow(), move.getGoalColumn(), piece);
    }

    // overloading method for checkers move specifically?
    //public void updateBoardCheckers(CheckersMove move) {
        // calls getPieceAt and setPieceAt
    //}

    /**
     * Retrieves the piece at a given coordinate
     * @param row The row coordinate of the piece we want to get
     * @param column The column coordinate of the piece we want to get
     * @return The piece at the specified position
     */
    public Piece getPieceAt(int row, int column) {
        return this.grid[row][column];
    }

    /**
     * Sets the piece at a given coordinate
     * @param row The row coordinate which we want to set the piece at
     * @param column The column coordinate which we want to set the piece at
     * @param piece The piece we want to set at the specified position
     */
    public void setPieceAt(int row, int column, Piece piece) {
        this.grid[row][column] = piece;
    }

}
