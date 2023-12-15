
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;

public class EdibleObjectController {

     
     @FXML
     
     public GridPane gridPane;
   
     @FXML
     public void spawnObject(ActionEvent event) {
          EdibleObject.spawnFruit(gridPane);
          EdibleObject fruit = new EdibleObject(gridPane);
          System.out.print(fruit.toString());
          
     }
     
     @FXML
     public void deSpawnObject(ActionEvent event) {
          System.out.println("Attempting to despawn object");
          EdibleObject.deSpawnObject(gridPane);
     }


}
