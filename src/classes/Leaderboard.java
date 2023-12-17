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

    public void sortLeaderboard(Player player){
        for (int i = 0; i < leaderboard.size(); i++ ){
            leaderboard.get(i).getHighScore()
        }
    }

}
