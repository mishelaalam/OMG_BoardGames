package matchmaking.leaderboard;
import java.util.*;
import matchmaking.eloranking.AbstractELORanking;

public class GlobalLeaderboard {
    private final PlayerData checkers_data;
    private final PlayerData connect_four_data;
    private final PlayerData tic_tac_toe_data;

    public GlobalLeaderboard(PlayerData checkers_data, PlayerData connect_four_data,
                             PlayerData tic_tac_toe_data) {
        this.checkers_data = checkers_data;
        this.connect_four_data = connect_four_data;
        this.tic_tac_toe_data = tic_tac_toe_data;
    }

    public Map<Integer, Double> GetGlobalScores() {
        Map<Integer,Double> global_scores = new HashMap<>();
        List<Integer> playersID = new ArrayList<>();

        for (Integer id : checkers_data.getAllPlayers().keySet()){
            if (!playersID.contains(id)){
                playersID.add(id);
            }
        }

        for (Integer id: connect_four_data.getAllPlayers().keySet()){
            if (!playersID.contains(id)){
                playersID.add(id);
            }
        }

        for (Integer id: tic_tac_toe_data.getAllPlayers().keySet()){
            if (!playersID.contains(id)){
                playersID.add(id);
            }
        }

        for (int id: playersID) {
            double checkers = checkers_data.getPlayer(id).getRank();
            double connects = connect_four_data.getPlayer(id).getRank();
            double tic_tac = tic_tac_toe_data.getPlayer(id).getRank();

            double global_score = (checkers + connects + tic_tac) / 3.0; // might will change the formula to calculate
                                                                        // the final global ranking score.

            global_scores.put(id, global_score);
        }

        return global_scores;
        }
    }

