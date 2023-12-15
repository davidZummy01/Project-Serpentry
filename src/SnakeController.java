
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.ToggleButton;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.util.Duration;

import java.util.concurrent.atomic.AtomicReference;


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

        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(200), event -> snakeBody.moveSnake()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }



  /*
    public Duration setMovementSpeed(){
        speedButton.setText("Normal");
        speedButton.setSelected(false);
        Duration normalSpeed = Duration.millis(150);
        Duration fastSpeed = Duration.millis(100);
        Duration slowSpeed = Duration.millis(200);
        speedButton.setOnAction(event -> {
            if (speedButton.isSelected()) {
                speedButton.setText("Fast");
                return fastSpeed;
            } else if (speedButton.isSelected()) {
                speedButton.setText("Slow");
                return slowSpeed;
            } else if (speedButton.isSelected()) {
                speedButton.setText("Normal");
                return normalSpeed;
            }else{
                speedButton.setText("Normal");
                return normalSpeed;
            }
    }
*/



    public void moveSnakeWhenKeyPressed (KeyCode code){
        System.out.println("Key pressed: "+ code);
        if(snakeBody.getCurrentDirection() == Direction.UP){
            switch (code) {
                case A -> snakeBody.setCurrentDirection(Direction.LEFT);
                case D -> snakeBody.setCurrentDirection(Direction.RIGHT);
                default -> snakeBody.setCurrentDirection(Direction.UP);
            }
        } else if(snakeBody.getCurrentDirection() == Direction.DOWN){
            switch (code) {
                case A -> snakeBody.setCurrentDirection(Direction.LEFT);
                case D -> snakeBody.setCurrentDirection(Direction.RIGHT);
                default -> snakeBody.setCurrentDirection(Direction.DOWN);
            }
        }else if (snakeBody.getCurrentDirection() == Direction.RIGHT){
            switch (code) {
                case W -> snakeBody.setCurrentDirection(Direction.UP);
                case S -> snakeBody.setCurrentDirection(Direction.DOWN);
                default -> snakeBody.setCurrentDirection(Direction.RIGHT);
            }
        }else{
            switch (code) {
                case W -> snakeBody.setCurrentDirection(Direction.UP);
                case S -> snakeBody.setCurrentDirection(Direction.DOWN);
                default -> snakeBody.setCurrentDirection(Direction.LEFT);
            }
        }

    }




}
