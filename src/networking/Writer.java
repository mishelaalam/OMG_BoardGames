package networking;

import utilities.User;
import java.io.IOException;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.HashMap;

public class Writer {
    private static final String FILE_NAME = "Server_data.csv"; // Final path for data to be saved to

    public static void writeToFile(Data data) {
        try (FileWriter filewriter = new FileWriter(FILE_NAME)) {
            // Initialize csv header
            filewriter.write("Username,Email,Connect4Rank,TicTacToeRank,CheckersRank,Friends,FriendRequests\n");

            /**
            for (String username : data.database.keySet()) {
                HashMap<String, Object> userData = data.database.get(username);
                String email = (String) userData.get("Email");
                int connect4Rank = (int) userData.get("Connect4Rank");
                int ticTacToeRank = (int) userData.get("TicTacToeRank");
                int checkersRank = (int) userData.get("CheckersRank");
            **/

            for (String username : data.getDatabase().keySet()) {
                HashMap<String, Object> userData = data.getDatabase().get(username);
                String email = (String) userData.get("Email");
                int connect4Rank = (int) userData.get("Connect4Rank");
                int ticTacToeRank = (int) userData.get("TicTacToeRank");
                int checkersRank = (int) userData.get("CheckersRank");

                // reformat friend list and requests to a csv suitable format
                // may need to ensure correct casting, however we can predetermine list type when created
                ArrayList<User> friendList = (ArrayList<User>) userData.get("Friends");
                ArrayList<User> friendRequestList = (ArrayList) userData.get("FriendRequests");

                String friends = writeToCSV(friendList);
                String friendRequests = writeToCSV(friendRequestList);

                // format the data row given the CSV header
                filewriter.write(String.format("%s,%s,%d,%d,%d,%s,%s\n", username, email, connect4Rank, ticTacToeRank, checkersRank, friends, friendRequests));
            }
            System.out.println("Data successfully written to file path:" + FILE_NAME);
        } catch (IOException e) {
            // return specific error message upon writing error
            System.err.println("System error occurred while attempting to write to file:" + e.getMessage());
        }
    }
    public static String writeToCSV(ArrayList<User> list) {
        if (list == null || list.isEmpty())
            return "";
        ArrayList<String> names = new ArrayList<>();
        for (User user : list) {
            names.add(user.getUsername());// retrieves the username of current user
        }
        // separate by delimiter to reduce syntax conflicts
        return String.join(";", names);
    }

}
