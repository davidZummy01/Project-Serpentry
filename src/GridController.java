import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;

import java.io.IOException;

public class GridController {

    private Stage stage;
    private Scene scene;

    private Parent root;

    public void resumeGame (ActionEvent event) throws IOException {
        System.out.println("resumed");


        //will be done once merged with merging the grid
        root = FXMLLoader.load(getClass().getResource("testgrid.fxml")); // change the fxml file to the fxml file running the code for the grid
        stage =(Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene); //change the argument of this function to whatever the name of the grid scene is
        stage.show();
    }

    public void pauseGame (ActionEvent event) throws IOException {
        System.out.println("paused");


        //will be done once merged with merging the grid
        root = FXMLLoader.load(getClass().getResource("pausedScreen.fxml")); // change the fxml file to the fxml file running the code for the grid
        stage =(Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene); //change the argument of this function to whatever the name of the grid scene is
        stage.show();
    }

    public boolean goToMenu (ActionEvent event){
        System.out.println("menu");

        /*
        //will be done once merged with merging the grid
        root = FXMLLoader.load(getClass().getResource("pausedScreen.fxml")); // change the fxml file to the fxml file running the code for the menu
        stage =(Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(pausedScene); //change the argument of this function to whatever the name of the menu scene is
        stage.show();

         */
        return true;
    }
}
