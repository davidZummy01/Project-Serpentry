import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;

public class SnakeController {

    @FXML
    private GridPane gridPane;

    private SnakeBody snakeBody;
    public void moveSnake(){

        snakeBody = new SnakeBody(gridPane);

        snakeBody.moveSnake();

    }

}


