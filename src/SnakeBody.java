
import java.util.Random;

import javafx.scene.Node;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import java.util.LinkedList;


public class SnakeBody {

        private LinkedList<SnakePosition> snakeBody;

        public SnakeBody (){
            snakeBody = new LinkedList<>();
            snakeBody.add(new SnakePosition(0,0));
        }
    }

