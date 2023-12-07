import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;

public class GridController{
    
    private Stage stage;
    private Scene scene;
    private Parent root;

    public void generateGrid(ActionEvent event) throws IOException{
        root = FXMLLoader.load(getClass().getResource("resources/gameView.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
    }

    public void switchToMenu(ActionEvent event){
        
    }

}