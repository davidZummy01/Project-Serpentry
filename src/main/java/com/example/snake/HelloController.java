package main.java.com.example.snake;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

import javax.sound.sampled.*;

public class HelloController{
    @FXML
    public CheckBox muteCheck;
    private MediaPlayer mediaPlayer;
    @FXML
    private Label welcomeText;
    @FXML
    private ImageView logo;
    @FXML
    private Stage stage;
    @FXML
    private Scene scene;

    /*Should implement methods for the different labels in order to update their values later
    * See if you can break each of the switch methods into a common method that can be used in all of them*/

    /*-------------------------------------------------------------------------------------------------*/

    /*---------------------------------------Overloaded methods to get the appropriate stage---------------------------*/
    public void fetchStage(File fileName, ActionEvent event) throws IOException {//ActionEvent
        Parent root = FXMLLoader.load(getClass().getResource("/"+fileName));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    public void fetchStage(File fileName, MouseEvent event) throws IOException {//MouseEvent
        Parent root = FXMLLoader.load(getClass().getResource("/"+fileName));
        stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    /*---------------------------------------------------------------------------------------------------*/

    /*-----------------------------------------SWITCH SCENES METHODS-------------------------------------*/
@FXML
    public void switchToStartSceneMouse(MouseEvent event) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        fetchStage(new File("GameStart.fxml"), event);
        AudioEffects.playEffect("too-crazy.wav");
}
    @FXML
    public void switchToStartSceneBtn(ActionEvent event) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        fetchStage(new File("GameStart.fxml"), event);

        AudioEffects.stopMusic();
        AudioEffects.playEffect("too-crazy.wav");
        AudioEffects.playButtonClick();
    }

@FXML
    public void switchToLeaderboardScene(ActionEvent event) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        fetchStage(new File("Leaderboard.fxml"), event);

        AudioEffects.stopMusic();
        AudioEffects.playButtonClick();
    }

    @FXML
    public void switchToGameOverScene(MouseEvent event) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        fetchStage(new File("GameOver.fxml"), event);

        AudioEffects.stopMusic();
        AudioEffects.playEffect("no luck.wav");
    }
    @FXML
    public void switchToGameplayScene(ActionEvent event) throws IOException, UnsupportedAudioFileException, LineUnavailableException {

        fetchStage(new File("GameScene.fxml"), event);

        //stop any previous sound tracks and play the new one
        AudioEffects.stopMusic();
        AudioEffects.playButtonClick();
        AudioEffects.playHissingSound();//just experimenting with this track. It should be connected to the EdibleObjects later
    }
    /*----------------------------------------------------------------------------------------------------*/
    /*-----------------------------------Audio Methods----------------------------------------------------*/
    @FXML
    public void setMute(){
        if (muteCheck.isSelected()){
            AudioEffects.stopMusic();
        }else{
            AudioEffects.playMusic();
        }
    }
    /*---------------------------------Exit Stage Controller Methods --------------------------------------*/
    @FXML
    public void exitButton(ActionEvent event){
        App.close();
    }
    /*---------------------------------------------------------------------------------------------------*/
}