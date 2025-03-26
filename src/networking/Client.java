package networking;

import matchmaking.TemporaryPlayerClass;

public class Client {
    private final int playerId; // the networking team agreed on String as "playerID" or username but since matchmaking uses int this will be int for now
    private final Network network;
    private final Database database;
}