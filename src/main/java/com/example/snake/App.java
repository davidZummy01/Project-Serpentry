package main.java.com.example.snake;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;


public class App extends Application {

   
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Create a label with some text
        //Label label = new Label("Hello, World!");

        Parent root = FXMLLoader.load(getClass().getResource("/hello-view.fxml"));
        // Create a layout and add the label to it
//        StackPane layout = new StackPane();
//        layout.getChildren().add(label);

        // Create a scene with the layout and set it on the stage
        Scene scene = new Scene(root);
        primaryStage.setScene(scene);

        // Show the stage
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

