import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.util.Duration;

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
    public void spawnSnake(ActionEvent event) {
        snakeBody = new SnakeBody(gridPane);
        snakeBody.spawnSnakeBody(3, gridPane);
    }

    @FXML
    public void spawnFruit(ActionEvent event) {
        snakeBody.spawnFruit(gridPane);
    }

    public void initialize(){
        gridPane.setFocusTraversable(true);
        gridPane.setOnKeyPressed(event -> moveSnakeWhenKeyPressed(event.getCode()));
        gridPane.requestFocus();


        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(140), event -> {
            snakeBody.moveSnake();
            if(snakeBody.isFruitEaten){
                snakeBody.deSpawnFruit(gridPane);
                snakeBody.isFruitEaten = false;
            }
                snakeBody.checkDeathCollision(gridPane);


        }));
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
