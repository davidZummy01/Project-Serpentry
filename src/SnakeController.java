
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class SnakeController {

    @FXML
    private GridPane gridPane;

    private SnakeBody snakeBody;
    public void moveSnake(){

        snakeBody = new SnakeBody(gridPane);

        snakeBody.moveSnake();

    }

    @FXML
    private Button spawnSnake;

    @FXML
    public void spawnSnake(ActionEvent event){
        snakeBody = new SnakeBody(gridPane);
        snakeBody.spawnSnakeBody(3, gridPane);
    }

}
