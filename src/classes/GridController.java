package classes;

import java.io.IOException;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.Node;

public class GridController{
    
    private Stage stage;
    private Scene scene;
    private Parent root;

    @FXML
    private GridPane gridPane;

    @FXML
    public void generateGrid(ActionEvent event) throws IOException{
        root = FXMLLoader.load(getClass().getResource("/resources/gameView.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
    }

    public void endGame(KeyEvent e){
        if(e.getCode().equals(KeyCode.SPACE)){
            System.out.println("Yupp");
         Platform.exit();
        }
    }

    @FXML
    public void switchToMenu(ActionEvent event){
        
    }

}