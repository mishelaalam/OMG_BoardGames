package game;

import utilities.User;

public class LocalGameController extends AbstractGameController{
    public LocalGameController(User user, int gameNo, int rows, int columns) {
        super(user, null, gameNo, rows, columns); // OPEN ISSUE: NULL USER?
    }
}
