package classes;

import java.util.ArrayList;


public class Leaderboard {

    private ArrayList <Player> leaderboard;

    public Leaderboard() {

        this.leaderboard = new ArrayList<>();
    }
    public void createPlayer(String playerName){
        Player player = new Player(playerName);
        leaderboard.add(player);
    }

    public void sortLeaderboard() {
        for (int i = 0; i < (leaderboard.size() - 1); i++) {
            for (i = 0; i < (leaderboard.size() - 1); i++) {
                if (leaderboard.get(i).getHighScore() < leaderboard.get(i + 1).getHighScore()) {
                    leaderboard.set(i + 1, leaderboard.get(i));
                }
            }
        }
    }

}
