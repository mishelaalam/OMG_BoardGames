package matchmaking;

import matchmaking.eloranking.AbstractELORanking;
import matchmaking.eloranking.CheckersELORanking;
import matchmaking.eloranking.ConnectFourELORanking;
import matchmaking.eloranking.TicTacToeELORanking;

public class TestELO {
    public static void main(String[] args) {
        System.out.println("Test ELORanking");

        Checkers();
        ConnectFour();
        TicTacToe();
    }

    public static void Checkers() {
        CheckersELORanking player1 = new CheckersELORanking();
        CheckersELORanking player2 = new CheckersELORanking();
        Test("Checkers", player1, player2);
    }

    public static void ConnectFour() {
        ConnectFourELORanking player1 = new ConnectFourELORanking();
        ConnectFourELORanking player2 = new ConnectFourELORanking();
        Test("Connect Four", player1, player2);
    }

    public static void TicTacToe() {
        TicTacToeELORanking player1 = new TicTacToeELORanking();
        TicTacToeELORanking player2 = new TicTacToeELORanking();
        Test("Tic-Tac-Toe", player1, player2);
    }

    public static void Test(String gameName, AbstractELORanking player1, AbstractELORanking player2) {
        System.out.println("---------------------------------------");
        System.out.println("Before Match " + gameName + ": ");
        System.out.println("Player 1 ELO: " + player1.getRank());
        System.out.println("Player 2 ELO: " + player2.getRank());

        //player1.playerWin(player2);
        //player1.playerLose(player2);
        //player1.playerTie(player2);
        player2.playerWin(player1);

//        System.out.println("Player 1 Wins:");
//        System.out.println("Player 1 New ELO: " + player1.getRank());
//        System.out.println("Player 2 New ELO: " + player2.getRank());

        System.out.println("Player 2 Wins:");
        System.out.println("Player 2 New ELO: " + player2.getRank());
        System.out.println("Player 1 New ELO: " + player1.getRank());
    }
}
