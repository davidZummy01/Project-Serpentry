
import java.awt.event.KeyEvent;
import java.util.Random;

import javafx.scene.Node;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import java.util.LinkedList;


public class SnakeBody {
    public GridPane gridPane;
    private LinkedList<BodyPartsPosition> snakeBody;

    boolean left = false;
    boolean right = false;
    boolean up = false;
    boolean down = false;
    boolean snakeCollided = false;
    boolean snakeEats = false;

    public SnakeBody() {
        snakeBody = new LinkedList<>();
        snakeBody.add(new BodyPartsPosition(0, 0));
    }


    public void moveSnake(KeyEvent A) {
        if (up = false) {
            if (A.getKeyCode() == KeyEvent.VK_LEFT) {

                left = true;

            } else if (A.getKeyCode() == KeyEvent.VK_A) {

                left = true;

            } else {
                left = false;
            }
        }
    }
































    public void growSnake(boolean foodCollision, SnakePosition foodPosition) {
            
            boolean snakeEat = false;
            int dex1 = 0;
            SnakePosition currentLength = snakeBody.add(dex1, 1);

            if( == ) {
                snakeEat = true;
                currentLength = snakeBody.add();
            }

    }

    public boolean checkCollision() {
        BodyPartsPosition head = snakeBody.getFirst();
        for (int i = 1; i < snakeBody.size(); i++) {
            if (head.equals(snakeBody.get(i))) {
                snakeCollided = true;
            } else {
                snakeCollided = false;
            }

        }
                return snakeCollided;
    }
}

