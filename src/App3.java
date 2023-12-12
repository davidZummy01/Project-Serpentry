import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class App3 extends Application {


    public void start(Stage stage){
        try {
            Parent root = FXMLLoader.load(getClass().getResource("testgrid.fxml"));
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch(Exception e){
            e.printStackTrace();
        }
    }w

    public static void main(String[] args){
        launch(args);
    }


}

