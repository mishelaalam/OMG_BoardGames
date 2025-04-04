package game;

public class Move {

    private final int goalRow;
    private final int goalColumn;
    public Move (int goalRow, int goalColumn) {
        this.goalRow = goalRow;
        this.goalColumn = goalColumn;
    }

    public int getGoalRow() {
        return goalRow;
    }

    public int getGoalColumn() {
        return goalColumn;
    }
}
