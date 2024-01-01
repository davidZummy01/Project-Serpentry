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
import javafx.util.Duration;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;

//TODO: Fix the speed settings with radioButtons

//TODO: Fix bug where snake body moves ontop of head before death


import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;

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
    private Stage primaryStage;
    @FXML
    private Stage pauseStage;
    @FXML
    private Scene scene;
    @FXML
    private Parent root;
    @FXML
    private GridPane gridPane;

    private AudioEffect audioEffect;
    private SnakeBody snakeBody;


    private Timeline gameTimeline;

    private Leaderboard leaderboard;

    private boolean gamePaused = false;

    @FXML
    private Label currentScoreNumber;

    @FXML
    private Label highScoreNumber;
    @FXML
    private RadioButton slowSpeed;
    @FXML
    private RadioButton normalSpeed;
    @FXML
    private RadioButton fastSpeed;
    static double NORMAL_SPEED = 200;
    static double FAST_SPEED = 100;
    static double SLOW_SPEED = 300;
    static double snakeSpeed = NORMAL_SPEED;

    @FXML
    private ToggleGroup speedGroup = new ToggleGroup();


    @FXML
    public void slowSpeedSelected(){
        System.out.println("SPEED IS SLOW");
            snakeSpeed = SLOW_SPEED;
    }

    @FXML
    public void normalSpeedSelected(){
            snakeSpeed = NORMAL_SPEED;
    }

    @FXML
    public void fastSpeedSelected(){
        System.out.println("SPEED IS FAST");
            snakeSpeed = FAST_SPEED;
    }

    /*Should implement methods for the different labels in order to update their values later
    * See if you can break each of the switch methods into a common method that can be used in all of them*/

    /*-------------------------------------------------------------------------------------------------*/

    /*---------------------------------------Overloaded methods to get the appropriate stage---------------------------*/
    public void fetchStage(File fileName, ActionEvent event) throws IOException {//ActionEvent
        Parent root = FXMLLoader.load(getClass().getResource("/resources/" + String.valueOf(fileName)));
        primaryStage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public void fetchStage(File fileName, MouseEvent event) throws IOException {//MouseEvent
        Parent root = FXMLLoader.load(getClass().getResource("/resources/" + String.valueOf(fileName)));
        primaryStage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        primaryStage.setScene(scene);
        primaryStage.show();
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

    @FXML
    public void generateGrid(ActionEvent event) throws IOException{
        root = FXMLLoader.load(getClass().getResource("/resources/gameView.fxml"));
        scene = new Scene(root);
        primaryStage.setScene(scene);
        this.gridPane = (GridPane) root.lookup("#gridPane");
        runGame(this.gridPane);
        normalSpeed.setSelected(true);
        slowSpeed.setSelected(false);
        fastSpeed.setSelected(false);
        if(fastSpeed.isSelected()){
            fastSpeed.setSelected(true);
        }
        if(slowSpeed.isSelected()){
            fastSpeed.setSelected(true);
        }
        if(normalSpeed.isSelected()){
            normalSpeed.setSelected(true);
        }
    }

    public void endGame(KeyEvent e){
        if(e.getCode().equals(KeyCode.SPACE)){
            System.out.println("Yupp");
         Platform.exit();
        }
    }

    @FXML
    public void switchToMenu(ActionEvent event) throws IOException{
        fetchStage(new File("StartMenu.fxml"), event);

    }

    public Timeline getTimeline(){
        return gameTimeline;
    }

    @FXML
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

    public void switchToGameOverScene(ActionEvent event) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        fetchStage(new File("GameOver.fxml"), event);
        audioEffect = new AudioEffect(new File("noLuck.wav"));
        audioEffect.playEffect();
    }
    public void switchToGameplayScene(ActionEvent event) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        fetchStage(new File("gameView.fxml"), event);
        generateGrid(event);
        spawnObject();
        this.primaryStage.show();

        audioEffect = new AudioEffect(new File("buttonClick.wav"));
        audioEffect.playEffect();
        System.out.println("done switcg to gp scene");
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
     public void spawnObject() {
        EdibleObject.spawnFruit(this.gridPane);
     }

     @FXML
     public void deSpawnObject(ActionEvent event) {
          System.out.println("Attempting to despawn object");
          EdibleObject.deSpawnObject(this.gridPane);
     }

     /*--------------------------------------------------------pause screen---------------------------------------------- */

    public void pauseGame(ActionEvent event) throws IOException{//this method needs to stop the snake movement as well.
        System.out.println("PAUSED");
        root = FXMLLoader.load(getClass().getResource("/resources/pausedScreen.fxml"));
        primaryStage =(Stage)((Node)event.getSource()).getScene().getWindow();
        Scene pauseScene = new Scene(root);
        primaryStage.setScene(pauseScene);
        //primaryStage.initModality(Modality.APPLICATION_MODAL);
            gameTimeline.pause();
            gamePaused = true;
        //gameTimeline.setCycleCount(0);
        //pauseStage.initModality(Modality.APPLICATION_MODAL);
        primaryStage.show();
    }


    public void resumeGame (ActionEvent event) throws IOException {
        System.out.println("resumed");

        /*
        //will be done once merged with merging the grid
        root = FXMLLoader.load(getClass().getResource("/resources/gameView.fxml")); // change the fxml file to the fxml file running the code for the grid
        primaryStage =(Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        primaryStage.setScene(scene); //change the argument of this function to whatever the name of the grid scene is;
        primaryStage.show();

         */
    }




    public void runGame(GridPane gridPane){
        snakeBody = new SnakeBody(this);
        snakeBody.spawnSnakeBody(3, gridPane);
        gridPane.setFocusTraversable(true);
        snakeBody.setCurrentDirection(Direction.DOWN);
        gridPane.requestFocus();

        gameTimeline = new Timeline(new KeyFrame(Duration.millis(snakeSpeed), event -> {

            // game and collision logic goes here
            snakeBody.moveSnake(gridPane);
            gridPane.setOnKeyPressed(keyPressEvent -> moveSnakeWhenKeyPressed(keyPressEvent.getCode()));
            snakeBody.checkDeathCollision(gridPane);
        }));
        gameTimeline.setCycleCount(Timeline.INDEFINITE);
        gameTimeline.play();
    }


    public void stopTimeline(){
        gameTimeline.stop();
        System.out.println("THE SNAKE COLLIDED AND THE TIMELINE HAS STOPPED");
    }

    public void moveSnakeWhenKeyPressed (KeyCode code){
        System.out.println("Key pressed: "+ code);
        if(snakeBody.getCurrentDirection() == Direction.UP){
            switch (code) {
                case A -> snakeBody.setCurrentDirection(Direction.LEFT);
                case D -> snakeBody.setCurrentDirection(Direction.RIGHT);
                default -> snakeBody.setCurrentDirection(Direction.UP);
            }
        } else if(snakeBody.getCurrentDirection() == Direction.DOWN){
            switch (code) {
                case A -> snakeBody.setCurrentDirection(Direction.LEFT);
                case D -> snakeBody.setCurrentDirection(Direction.RIGHT);
                default -> snakeBody.setCurrentDirection(Direction.DOWN);
            }
        }else if (snakeBody.getCurrentDirection() == Direction.RIGHT){
            switch (code) {
                case W -> snakeBody.setCurrentDirection(Direction.UP);
                case S -> snakeBody.setCurrentDirection(Direction.DOWN);
                default -> snakeBody.setCurrentDirection(Direction.RIGHT);
            }
        }else{
            switch (code) {
                case W -> snakeBody.setCurrentDirection(Direction.UP);
                case S -> snakeBody.setCurrentDirection(Direction.DOWN);
                default -> snakeBody.setCurrentDirection(Direction.LEFT);
            }
        }
    }

    public void updateScoreLabel (){
            currentScoreNumber.setText(String.valueOf(Grid.getCurrentScore()));
            updateHighScore();
    }


    public void updateHighScore (){
        highScoreNumber.setText(String.valueOf(Grid.getHighScore()));
    }

    public boolean getGamePaused(){
        return gamePaused;
    }


}

















