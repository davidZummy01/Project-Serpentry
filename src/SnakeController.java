
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;

public class SnakeController {

    @FXML
    private GridPane gridPane;

    @FXML
    private Button moveSnake;

    @FXML
    private Button spawnFruit;

    @FXML
    private Button spawnSnake;

    private SnakeBody snakeBody;



    @FXML
    public void spawnSnake(ActionEvent event){
        snakeBody = new SnakeBody(gridPane);
        snakeBody.spawnSnakeBody(3, gridPane);
    }

    @FXML
    public void spawnFruit(ActionEvent event){
        snakeBody.spawnFruit(gridPane);
        snakeBody.checkEatenFruit();
    }

}
