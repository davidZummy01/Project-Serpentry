import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Controller {

    @FXML

    private Circle fruit;
    private Color color = Color.RED;

   public void spawnFruit(ActionEvent event) {
        fruit.setFill(color);
   }


}
