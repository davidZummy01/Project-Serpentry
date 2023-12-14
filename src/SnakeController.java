
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;


public class SnakeController {

    @FXML
    private GridPane gridPane;

    private SnakeBody snakeBody ;

    public void initialize(){
        snakeBody = new SnakeBody(gridPane);
        snakeBody.spawnSnakeBody(3, gridPane);

        gridPane.setFocusTraversable(true);
        gridPane.setOnKeyPressed(event -> moveSnakeWhenKeyPressed(event.getCode()));
        gridPane.requestFocus();

        Timeline timeline = new Timeline(new KeyFrame(snakeBody.setMovementSpeed("fast"), event -> snakeBody.moveSnake()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }


    public void moveSnakeWhenKeyPressed (KeyCode code){
        System.out.println("Key pressed: "+ code);
        switch (code) {
            case W -> snakeBody.setCurrentDirection(Direction.UP);
            case S -> snakeBody.setCurrentDirection(Direction.DOWN);
            case A -> snakeBody.setCurrentDirection(Direction.LEFT);
            case D -> snakeBody.setCurrentDirection(Direction.RIGHT);
        }
    }




}
