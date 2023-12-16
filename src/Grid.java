//import java.util.ArrayList;
public class Grid {
    //static int currentScore = 0;
    static int highScore = 0;



    /*
    public void updateScore (){  //has to run every period or tick
      if (checkEatenFruit == true){
          currentScore++;
      }
    }

     */



    public static void setHighScore (int currentScore) { //if snake dies
        if (currentScore > highScore){
            highScore = currentScore;
        }
    }

    public static int getHighScore() {
        return highScore;
    }
}
