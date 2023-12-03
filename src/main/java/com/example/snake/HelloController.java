package main.java.com.example.snake;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;
import javax.sound.sampled.*;

public class HelloController{
    private MediaPlayer mediaPlayer;
    @FXML
    private Label welcomeText;
    @FXML
    private ImageView logo;
@FXML
    private Stage stage;
@FXML
    private Scene scene;


    /*----------------------------------Experimenting with AudioEffects ------------------------------------*/
//    AudioEffects audioEffect = new AudioEffects();
//    private  Media media;
//   // private  MediaPlayer mediaPlayer;
//    private File directory;
//    private File[] files;
//    private ArrayList<File> effects;
//    private int effectNumber;

//    public void onStartImage(){
//        //Sound Effect by https://pixabay.com//?utm_source=link-attribution&utm_medium=referral&utm_campaign=music&utm_content=21468
//    }
//
//    @Override
//    public void initialize(URL url, ResourceBundle resourceBundle) {
//
//        effects = new ArrayList<File>();
//        directory = new File("C:\\Users\\arnao\\Desktop\\University Software Engineering\\Mini Project\\tutorial\\src\\main\\resources\\audioEffects");
//        files = directory.listFiles();
//        if (files != null){
//            for (File file: files){
//                effects.add(file);
//            }
//        }else {
//            System.out.println("Error");
//        }
//        playSound(effectNumber);
//    }
//    public void playSound(int effectNumber){
//        media = new Media(effects.get(effectNumber).toURI().toString());
//        mediaPlayer = new MediaPlayer(media);
//        mediaPlayer.play();
//    }

//    public void playSoundEffect(String fileName){
//        String path = "src/main/resources/audioEffects";
//        System.out.println(path);
//
//        Media media = new Media(new File(path).toURI().toString());
//        mediaPlayer = new MediaPlayer(media);
//        mediaPlayer.play();
//    }



    /*-------------------------------------------------------------------------------------------------*/
@FXML
    public void switchToStartSceneMouse(MouseEvent event) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        Parent gameStart = FXMLLoader.load(getClass().getResource("/GameStart.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(gameStart);
        stage.setScene(scene);
        stage.show();
        AudioEffects.playMusic("too crazy.wav");
}
    @FXML
    public void switchToStartSceneBtn(ActionEvent event) throws IOException {
        Parent gameStart = FXMLLoader.load(getClass().getResource("/GameStart.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(gameStart);
        stage.setScene(scene);
        stage.show();
    }
@FXML
    public void switchToLeaderboardScene(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/Leaderboard.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void switchToGameOverScene(MouseEvent event) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        Parent root = FXMLLoader.load(getClass().getResource("/GameOver.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();

        AudioEffects.stopMusic();
        AudioEffects.playMusic("no luck.wav");
    }

    @FXML
    public void switchToGameScene(ActionEvent event) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        Parent root = FXMLLoader.load(getClass().getResource("/GameScene.fxml"));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
        AudioEffects.stopMusic();
        AudioEffects.playMusic("heroic-intro.wav");
    }
    @FXML
    protected void onHelloButtonClick() {

        welcomeText.setText("Welcome to JavaFX Application!");
    }

    public void showImage(ActionEvent actionEvent) {
        logo.setVisible(true);
        System.out.println("ImageView visibility: " + logo.isVisible());

        welcomeText.setText("Image button is working!");

    }


//    public void playButton(ActionEvent event) throws IOException {
//    switchToStartSceneBtn(event);
//    //playSoundEffect("SpotifyMate.com - All of the Stars - Ed Sheeran.mp3");
//    }
}