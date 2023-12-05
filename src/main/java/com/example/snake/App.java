package main.java.com.example.snake;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

import java.io.IOException;


public class App extends Application {

   
    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/hello-view.fxml"));

        // Create a scene with the layout and set it on the stage
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);
        // Show the stage
        primaryStage.show();

        //open the exitConfirmation stage
        primaryStage.setOnCloseRequest(event -> {
            try {
                event.consume();
                exitConfirmation(primaryStage);// this method closes the primaryStage and open the secondaryStage where the exitConfirmation happens
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public void exitConfirmation(Stage primaryStage) throws IOException {
        //Experimenting with a second stage
        Parent secondaryRoot = FXMLLoader.load(getClass().getResource("/exitConfirmationScene.fxml"));
        Stage secondaryStage = new Stage();
        Scene secondaryScene = new Scene(secondaryRoot);
        secondaryStage.setScene(secondaryScene);
        secondaryStage.show();

        AudioEffects.stopMusic();
        primaryStage.close();
        
        //open the exitConfirmation stage
        secondaryStage.setOnCloseRequest(event -> {//Call the method inside itself in order to view the confirmation window again on the secondaryStage
            try {
                event.consume();
                exitConfirmation(secondaryStage);// this method closes the primaryStage and open the secondaryStage where the exitConfirmation happens
            } catch (IOException e) {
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

