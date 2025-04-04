package networking;
import matchmaking.MatchRequest;
import matchmaking.eloranking.*;
import utilities.*;
import java.io.*;
import java.util.*;

public class Reader {
    private static final String FILE_NAME = "Server_data.csv";

    public static Data readFromFile() {
        Data data = new Data();
        ArrayList<String[]> lines = new ArrayList<>();
        HashMap<String, MatchRequest> matchRequest = new HashMap<>(); // made a match request hashmap here since loading player from data shouldn't include match request? unless im understanding it wrong

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            br.readLine(); // skip the header line

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",", -1); // split all the fields from the file including ""

                if (values.length < 7) {
                    continue;
                }

                // load the string data from csv to a list
                lines.add(values);
                String username = values[0];
                String email = values[1];
                int connect4Rank = parseRank(values[2]);
                int ticTacToeRank = parseRank(values[3]);
                int checkersRank = parseRank(values[4]);

                // set the default values for missing params
                String password = "testPassword";
                String profile = "testUserName";
                String serverIP = "127.0.0.1";
                int port = 1234;

                // get the elo ranking list to be added to user data
                ArrayList<AbstractELORanking> rankingList = readAbstractELORankings(checkersRank, ticTacToeRank, connect4Rank);

                // create the user with data loaded from the file
                User user = new User(username, email, password, serverIP, port   , rankingList, matchRequest);

                // put the friend and friend requests data as usernames before making them an object
                HashMap<String, Object> tempUserData = new HashMap<>();
                tempUserData.put("User", user);
                tempUserData.put("Friends", parseUsernames(values[5]));
                tempUserData.put("FriendRequests", parseUsernames(values[6]));
                data.getDatabase().put(username, tempUserData);
            }

            // handle the relationships between user and their friends as objects instead of just string username
            resolveFriendsAndRequests(data, lines);

            System.out.println("data loaded from " + FILE_NAME + " successfully");
        }
        catch (IOException e) {
            System.err.println("error!\n" + e.getMessage());
        }
        return data;
    }

    /**
     * helper function to set the user ELO ranking based on the csv file
     *
     * @param checkersRank - ranking for checkers game
     * @param ticTacToeRank - ranking for ticTacToe game
     * @param connect4Rank - ranking for connect4 game
     * @return - returns the ranking list to be added to user data
     */
    private static ArrayList<AbstractELORanking> readAbstractELORankings(int checkersRank, int ticTacToeRank, int connect4Rank) {
        ArrayList<AbstractELORanking> rankingList = new ArrayList<>();
        CheckersELORanking checkers = new CheckersELORanking(); // for now this is how matchmaking stores it (probably changed by now)
        checkers.setRank(checkersRank);
        TicTacToeELORanking ticTacToe = new TicTacToeELORanking(); // for now this is how matchmaking stores it (probably changed by now)
        ticTacToe.setRank(ticTacToeRank);
        ConnectFourELORanking connect4 = new ConnectFourELORanking(); // for now this is how matchmaking stores it (probably changed by now)
        connect4.setRank(connect4Rank);
        rankingList.add(checkers);
        rankingList.add(ticTacToe);
        rankingList.add(connect4);
        return rankingList;
    }

    /**
     * reads the rank value (string) from the csv file, while defaulting to 1000 (based on matchmaking code) if rank is not detected
     *
     * @param rankStr - The string containing the rank value from csv file
     * @return user ranking or 1000 if rank isn't detected
     */
    private static int parseRank(String rankStr) {
        try {
            return Integer.parseInt(rankStr.trim());
        }
        catch (NumberFormatException e) {
            return 1000; // default rank
        }
    }

    /**
     * reads usernames from the csv seperated by semicolon into a list (mostly for friends of player)
     *
     * @param csvString - The username string from csv file
     * @return a list of usernames read from the csv or an empty list if there is none
     */
    private static ArrayList<String> parseUsernames(String csvString) {
        if (csvString == null || csvString.isEmpty()) {
            return new ArrayList<>(); // return an empty list if there is none
        }
        return new ArrayList<>(Arrays.asList(csvString.split(";")));
    }

    /**
     * function to handle the friend and friend request lists for loaded user, which will replace the friend username with the friend's user object
     *
     * @param data  the user data object
     * @param lines the data from the csv file used to temporarily populate the database
     */
    private static void resolveFriendsAndRequests(Data data, ArrayList<String[]> lines) {
        for (String[] values : lines) {
            String username = values[0];
            HashMap<String, Object> userData = data.getDatabase().get(username);
            if (userData == null) continue;

            User currentUser = (User) userData.get("User");
            ArrayList<String> friendUsernames = (ArrayList<String>) userData.get("Friends");
            ArrayList<String> requestUsernames = (ArrayList<String>) userData.get("FriendRequests");

            // handle user friend connections
            ArrayList<User> friends = new ArrayList<>();
            for (String friendUsername : friendUsernames) {
                HashMap<String, Object> friendData = data.getDatabase().get(friendUsername);
                if (friendData != null) {
                    friends.add((User) friendData.get("User"));
                }
            }
            userData.put("Friends", friends);

            // handle user friend request connections
            ArrayList<User> requests = new ArrayList<>();
            for (String requestUsername : requestUsernames) {
                HashMap<String, Object> requestData = data.getDatabase().get(requestUsername);
                if (requestData != null) {
                    requests.add((User) requestData.get("User"));
                }
            }
            userData.put("FriendRequests", requests);
        }
    }
}