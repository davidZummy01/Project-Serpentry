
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
































    public void growSnake(boolean foodCollision) {

        int headX = snakeBody.getFirst().getXcoordinate(); //snake head's coordinates x and y before the movement
        int headY = snakeBody.getFirst().getYcoordinate();

        headX = headX + 1; //here is where the movement logic needs to be for all possible directional cases
        headY = headY + 1; //automation, collision, and growth scenarios

        BodyPartsPosition newHead = new BodyPartsPosition(headX, headY);
        snakeBody.addFirst(newHead);
        
        if(checkEdibleObjectCollision() == false) {
            snakeBody.removeLast(); //if snake does not grow continue removing last to ensure snake movement cycle continues
        }
    }

    public boolean checkEdibleObjectCollision() {

        //add edible object collision logic

        return false;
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

