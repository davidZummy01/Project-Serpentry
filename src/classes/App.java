package classes;


import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;


public class App extends Application {

   //  Video by https://pixabay.com//?utm_source=link-attribution&utm_medium=referral&utm_campaign=video&utm_content=22126
    @Override
    public void start(Stage primaryStage) throws Exception, IOException {
        Parent root = FXMLLoader.load(getClass().getResource("/resources/startImage.fxml"));

        // Create a scene with the layout and set it on the stage
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        root.requestFocus();
        // Show the stage
        primaryStage.show();

        scene.setOnKeyPressed( e ->{
            if (e.getCode().equals(KeyCode.P)) {
                try{
                System.out.print("Hello there");

                Parent root1 = FXMLLoader.load(getClass().getResource("/resources/pausedScreen.fxml"));
                primaryStage.getScene().setRoot(root1);

                e.consume();
                // Scene scene1 = new Scene(root1);
                // primaryStage.setScene(scene1);
                // primaryStage.show();
                }
             catch(IOException exception){
                System.out.print("Hello there");
            }
        }
        });

        //open the exitConfirmation stage
        primaryStage.setOnCloseRequest(event -> {
            try {
                event.consume();
                exitConfirmation(primaryStage);// this method closes the primaryStage and open the secondaryStage where the exitConfirmation happens
            } catch (IOException | UnsupportedAudioFileException | LineUnavailableException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void exitConfirmation(Stage primaryStage) throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        //Set-up the second stage/window where the exit confirmation happens
        Parent secondaryRoot = FXMLLoader.load(getClass().getResource("/resources/exitConfirmationScene.fxml"));
        Stage secondaryStage = new Stage();
        Scene secondaryScene = new Scene(secondaryRoot);
        secondaryStage.setScene(secondaryScene);
        secondaryStage.show();

        //Stop any audio effects that were playing on the previous stage
//        AudioEffects.stopMusic();
        //close the previous stage so that we do not have two windows
        primaryStage.close();

        //open the exitConfirmation stage
        secondaryStage.setOnCloseRequest(event -> {//Call the method inside itself in order to view the confirmation window again on the secondaryStage
            try {
                event.consume();
                exitConfirmation(secondaryStage);// this method closes the primaryStage and open the secondaryStage where the exitConfirmation happens
            } catch (IOException e) {
                throw new RuntimeException(e);
            } catch (UnsupportedAudioFileException e) {//this catch was suggested but Intellij
                throw new RuntimeException(e);
            } catch (LineUnavailableException e) {//this catch was suggested but Intellij
                throw new RuntimeException(e);
            }
        });
    }

    public static void close(){
        Platform.exit();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

