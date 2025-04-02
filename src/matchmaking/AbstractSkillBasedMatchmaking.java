package matchmaking;

import java.util.*;
import utilities.User;

public abstract class AbstractSkillBasedMatchmaking implements InterfaceSkillBasedMatchmaking {
    Queue<User> playerQueue;
    ArrayList<Match> findingOpponentMatches;
    GameType gameType;

    protected AbstractSkillBasedMatchmaking(Queue<User> playerQueue, ArrayList<Match> findingOpponentMatches, GameType gameType) {
        this.playerQueue = playerQueue;
        this.findingOpponentMatches = findingOpponentMatches;
        this.gameType = gameType;
    }

    // Basic functions

    public Queue<User> getPlayerQueue() {
        return this.playerQueue;
    }

    public void addPlayer(User player) {
        getPlayerQueue().add(player);
    }

    public User removePlayer() {
        return getPlayerQueue().remove();
    }

    public GameType getGameType() {
        return gameType;
    }

    public ArrayList<Match> getFindingOpponentMatches() {
        return findingOpponentMatches;
    }

    // The algorithm itself

    /**
     * Given a player that had been recently removed from the queue, find them a match within their ranking OR if none found,
     * create a match so that they can wait for an opponent.
     * TODO: Will be part of another method involving the queue
     *
     * @param player - player who will have been polled from queue
     * @return - whether a match was found or not
     */

    @Override
    public boolean findMatch(User player, int threshold) {
        for (Match match : findingOpponentMatches) {
            if (!match.isMatchFull() && match.getPlayerOne() != null
                    && getDifference(player, match.getPlayerOne()) <= threshold) {
                match.setPlayerTwo(player);
                match.setMatchFull(true);
                findingOpponentMatches.remove(match);
                return true;
            }
        }
        Match newMatch = new Match(player, null, false, getGameType());
        findingOpponentMatches.add(newMatch);
        return false;
    }

    /**
     * Every 10 milliseconds, release a player from the queue to cycle through the ArrayList. Ideally, 100 players are released every second
     * Timed releases should prevent multiple cycles from happening at once.
     *
     * TODO: Needs to be initiated at start.
     */
    public void releasePlayerFromQueue() {
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                if (!playerQueue.isEmpty()) {
                    findMatch(playerQueue.poll(), 100);
                }
                removeMatchesWithNoPlayers();
            }
        };

        Timer timer = new Timer();
        timer.scheduleAtFixedRate(task, 0, 10);

    }

    /**
     * This specific base case is probably the function GUI uses on initial ask
     * @param player - player who is searching through available matches again. (Player will be prompted after 60 seconds of waiting.)
     */
    public void searchAgainBaseCase(User player) {
        searchAgain(player, 100);
    }

    // TODO: Create a function that deletes the pending match "player" waits in while "player" searches for match again.
    public void searchAgain(User player, int threshold) {
        findingOpponentMatches.removeIf(match -> match.getPlayerOne() == player);
        boolean matchFound = findMatch(player, threshold);
        if (!matchFound && threshold <= 200) {
            searchAgain(player, threshold + 10);
        }
    }

    public void removeMatchesWithNoPlayers() {
        findingOpponentMatches.removeIf(match -> match.getPlayerOne() == null && match.getPlayerTwo() == null);
    }
}
