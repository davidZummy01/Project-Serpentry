package main.java.com.example.snake;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.Initializable;
import javafx.scene.control.Slider;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
//Sound Effect by https://pixabay.com//?utm_source=link-attribution&utm_medium=referral&utm_campaign=music&utm_content=21468
public class AudioEffects{
    private static Media media;
    private static MediaPlayer mediaPlayer;
    private static File directory;
    private static File[] files;
    private static ArrayList<File> effects;
    private int effectNumber;
    private static Clip clip;

    /*----------------------CONSTRUCTOR---------------------------*/
    public AudioEffects(){

    }
    /*----------------------------------------GETTERS-------------------------------------------*/

    public File getDirectory() {
        return directory;
    }

    public int getEffectNumber() {
        return effectNumber;
    }

    public static Media getMedia() {
        return media;
    }

    public  MediaPlayer getMediaPlayer() {
        return mediaPlayer;
    }

    /*----------------------------------------SETTERS-------------------------------------------*/
    public void setDirectory(File directory) {
        this.directory = directory;
    }

    public void setEffectNumber(int effectNumber) {
        this.effectNumber = effectNumber;
    }

    /*----------------------------------------INITIALIZABLE METHOD-------------------------------------------*/
//    @Override
//    public  void initialize(URL url, ResourceBundle resourceBundle) {
//
//        effects = new ArrayList<File>();
//        directory = new File("C:\\Users\\arnao\\snake\\src\\main\\resources\\audioEffects");
//        files = directory.listFiles();
//        if (files != null){
//            for (File file : files){
//                effects.add(file);
//            }
//        }else {
//            System.out.println("Error");
//        }
//    }
/*-------------------------------------------------------------------------------------------------------------------*/
    public static void playEffect(String fileName) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        //Sound Effect from "https://pixabay.com/?utm_source=link-attribution&utm_medium=referral&utm_campaign=music&utm_content=14627"
        File file = new File("C:\\Users\\arnao\\snake\\src\\main\\resources\\audioEffects\\"+fileName);
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
        clip = AudioSystem.getClip();

        if (!(clip.isActive())){
            clip.open(audioStream);

        }
        clip.start();
    }
    public static void stopMusic(){
        clip.stop();
    }
    public static void playMusic(){
        if (!(clip.isActive())){
            clip.start();
        }
    }
    public static void playHissingSound() throws UnsupportedAudioFileException, LineUnavailableException, IOException {
        playEffect("snake-hissing.wav");
    }

    public static void playButtonClick() throws UnsupportedAudioFileException, LineUnavailableException, IOException {
        playEffect("click-button.wav");
    }

}
