


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.layout.GridPane;
import javafx.scene.shape.Circle;

public class EdibleObjectController {

     
     @FXML
     
     public GridPane gridPane;
   
     @FXML
     public void spawnObject(ActionEvent event) {
          EdibleObject.spawnFruit(gridPane);
          
     }


}
