package main.java.com.example.snake;

import javafx.fxml.Initializable;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import javax.sound.sampled.*;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class AudioEffects implements Initializable {

    private static Media media;
    private static MediaPlayer mediaPlayer;
    private static File directory;
    private static File[] files;
    private static ArrayList<File> effects;
    private int effectNumber;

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

    public void onStartImage(){
        //Sound Effect by https://pixabay.com//?utm_source=link-attribution&utm_medium=referral&utm_campaign=music&utm_content=21468
    }
    /*----------------------------------------INITIALIZABLE METHOD-------------------------------------------*/
    @Override
    public  void initialize(URL url, ResourceBundle resourceBundle) {

        effects = new ArrayList<File>();
        directory = new File("C:\\Users\\arnao\\Desktop\\University Software Engineering\\Mini Project\\tutorial\\src\\main\\resources\\audioEffects");
        files = directory.listFiles();

        if (files != null){
            for (File file : files){
                effects.add(file);
            }
        }else {
            System.out.println("Error");
        }
        playEffect(effectNumber);
    }

    public static void getEffect(int effectNumber){
        media = new Media(effects.get(effectNumber).toURI().toString());
        mediaPlayer = new MediaPlayer(getMedia());
    }
    public static void playEffect(int effectNumber){
        getEffect(effectNumber);
        mediaPlayer.play();
    }


    private static Clip clip;
    public static void playMusic(String fileName) throws UnsupportedAudioFileException, IOException, LineUnavailableException {

        //Sound Effect from <a href="https://pixabay.com/?utm_source=link-attribution&utm_medium=referral&utm_campaign=music&utm_content=14627">Pixabay</a>
        File file = new File("C:\\Users\\arnao\\Desktop\\University Software Engineering\\Mini Project\\tutorial\\src\\main\\resources\\audioEffects\\"+fileName);
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
        clip = AudioSystem.getClip();
        clip.open(audioStream);
        clip.start();
    }

    public static void stopMusic(){
        clip.stop();
    }

//    public AudioInputStream getAudioFile(String fileName) throws UnsupportedAudioFileException, IOException {
//        File file = new File("C:\\Users\\arnao\\Desktop\\University Software Engineering\\Mini Project\\tutorial\\src\\main\\resources\\audioEffects\\"+fileName);
//        AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
//        return audioStream;
//    }
}
