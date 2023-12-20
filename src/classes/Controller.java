package classes;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.LinkedHashMap;

public class Controller{

    @FXML
    private TextField playerNameField;
    @FXML
    private RadioButton radioButton;
    @FXML
    private ToggleGroup speed;
    @FXML
    private ToggleGroup size;
    @FXML
    private  Label firstPlayerName;
    @FXML
    private  Label firstPlayerHighScore;
    @FXML
    private  Label secondPlayerName;
    @FXML
    private  Label secondPlayerHighScore;
    @FXML
    private  Label thirdPlayerName;
    @FXML
    private  Label thirdPlayerHighScore;
    @FXML
    private  Label fourthPlayerName;
    @FXML
    private  Label fourthPlayerHighScore;
    @FXML
    private  Label fifthPlayerName;
    @FXML
    private  Label fifthPlayerHighScore;
    @FXML
    private Stage stage;
    @FXML
    private Scene scene;
    @FXML
    private Parent root;
    @FXML
    private GridPane gridPane;

    private AudioEffect audioEffect;
    private EdibleObject edibleObject;

    private Leaderboard leaderboard;

    /*Should implement methods for the different labels in order to update their values later
    * See if you can break each of the switch methods into a common method that can be used in all of them*/

    /*-------------------------------------------------------------------------------------------------*/

    /*---------------------------------------Overloaded methods to get the appropriate stage---------------------------*/
    public void fetchStage(File fileName, ActionEvent event) throws IOException {//ActionEvent
        Parent root = FXMLLoader.load(getClass().getResource("/resources/" + String.valueOf(fileName)));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void fetchStage(File fileName, MouseEvent event) throws IOException {//MouseEvent
        Parent root = FXMLLoader.load(getClass().getResource("/resources/" + String.valueOf(fileName)));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    /*---------------------------------------------------------------------------------------------------*/

    /*-----------------------------------------SWITCH SCENES METHODS-------------------------------------*/
    public void switchToStartSceneMouse(MouseEvent event) throws IOException {
        fetchStage(new File("StartMenu.fxml"), event);
        audioEffect = new AudioEffect(new File("tooCrazy.wav"));
        audioEffect.playEffect();

}
    public void switchToStartSceneBtn(ActionEvent event) throws IOException {
        fetchStage(new File("StartMenu.fxml"), event);

        if (audioEffect ==  null){
            audioEffect = new AudioEffect(new File("tooCrazy.wav"));
            audioEffect.playEffect();
        }
        audioEffect = new AudioEffect(new File("buttonClick.wav"));
        audioEffect.playEffect();

    }

       
    public void generateGrid(ActionEvent event) throws IOException{
        root = FXMLLoader.load(getClass().getResource("/resources/gameView.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        gridPane = new GridPane();
        EdibleObject.spawnFruit(gridPane);
        
    
    }

    public void endGame(KeyEvent e){
        if(e.getCode().equals(KeyCode.SPACE)){
            System.out.println("Yupp");
         Platform.exit();
        }
    }

    @FXML
    public void switchToMenu(ActionEvent event){
        
    }


    public void switchToDifficultySettings(ActionEvent event) throws IOException {
        fetchStage(new File("difficultySettings.fxml"), event);
        audioEffect = new AudioEffect(new File("buttonClick.wav"));
        audioEffect.playEffect();
    }

    public void switchToNameScene(ActionEvent event) throws IOException {
        fetchStage(new File("playerName.fxml"), event);
        audioEffect = new AudioEffect(new File("buttonClick.wav"));
        audioEffect.playEffect();
    }

    public void switchToLeaderboardScene(ActionEvent event) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        fetchStage(new File("Leaderboard.fxml"), event);

        //audioEffect = new AudioEffect(new File("buttonClick.wav"));
        //audioEffect.playEffect();
    }

    public void switchToGameOverScene(MouseEvent event) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        fetchStage(new File("GameOver.fxml"), event);
        audioEffect = new AudioEffect(new File("noLuck.wav"));
        audioEffect.playEffect();
    }
    public void switchToGameplayScene(ActionEvent event) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        //fetchStage(new File("gameView.fxml"), event);

        generateGrid(event);
        spawnObject(event);
        audioEffect = new AudioEffect(new File("buttonClick.wav"));
        audioEffect.playEffect();
    }
    /*----------------------------------------------------------------------------------------------------*/

    public void resetChoices() throws MalformedURLException {// cancel button in the difficulty settings scene
        //audioEffect = new AudioEffect(new File("buttonClick.wav"));
        //audioEffect.playEffect();

        for (Toggle toggle : speed.getToggles()){
            RadioButton radioButton = (RadioButton) toggle;
            radioButton.setSelected(false);
        }
        for (Toggle toggle : size.getToggles()){
            RadioButton radioButton = (RadioButton) toggle;
            radioButton.setSelected(false);
        }
        
    }
    /*---------------------------------Exit Stage Controller Methods --------------------------------------*/
    public void exitButton(ActionEvent event) throws MalformedURLException {
        //audioEffect = new AudioEffect(new File("buttonClick.wav"));
        //audioEffect.playEffect();
        App.close();
    }
    /*---------------------------------------------------------------------------------------------------*/

    /*-----------------------------------Update Labels Method---------------------------------------------------*/

    // public void updateLabel(String playerName, LinkedHashMap<String, Integer> player, Label playerLabel){//should update labels in the Leaderboard

    //     //String playerScore = String.valueOf(player.get(playerName));
    //     //playerLabel.setText(playerScore);
    //     //playerLabel = new Label(String.valueOf(player.get(playerName)));
    // }

    public void updateLeaderboardStandingsLabels (){ //this method can be used to update the labels in the leaderboard, instead of updateLabel method above
        firstPlayerName.setText(leaderboard.getLeaderboard().get(0).getPlayerName());
        firstPlayerHighScore.setText(String.valueOf(leaderboard.getLeaderboard().get(0).getHighScore()));

        secondPlayerName.setText(leaderboard.getLeaderboard().get(1).getPlayerName());
        secondPlayerHighScore.setText(String.valueOf(leaderboard.getLeaderboard().get(1).getHighScore()));

        thirdPlayerName.setText(leaderboard.getLeaderboard().get(2).getPlayerName());
        thirdPlayerHighScore.setText(String.valueOf(leaderboard.getLeaderboard().get(2).getHighScore()));

        fourthPlayerName.setText(leaderboard.getLeaderboard().get(3).getPlayerName());
        fourthPlayerHighScore.setText(String.valueOf(leaderboard.getLeaderboard().get(3).getHighScore()));

        fifthPlayerName.setText(leaderboard.getLeaderboard().get(4).getPlayerName());
        fifthPlayerHighScore.setText(String.valueOf(leaderboard.getLeaderboard().get(4).getHighScore()));
    }

    public void readPlayerName(ActionEvent event){ //needs to be connected to next button or enter button on player name input screen that shows up before the actual grid.
        //Player player = new Player();
        leaderboard.createPlayer(String.valueOf(playerNameField));

    }

   
     @FXML
     public void spawnObject(ActionEvent event) {
          EdibleObject.spawnFruit(gridPane);
          EdibleObject fruit = new EdibleObject(gridPane);
          System.out.print(fruit.toString());
          
     }
     
     @FXML
     public void deSpawnObject(ActionEvent event) {
          System.out.println("Attempting to despawn object");
          EdibleObject.deSpawnObject(gridPane);
     }


}

















