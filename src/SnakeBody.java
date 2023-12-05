
import java.awt.event.KeyEvent;
import java.util.Random;

import javafx.scene.Node;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import java.util.LinkedList;


public class SnakeBody {
    private LinkedList<SnakePosition> snakeBody;

    boolean left = false;
    boolean right = false;
    boolean up = false;
    boolean down = false;

        public SnakeBody (){
            snakeBody = new LinkedList<>();
            snakeBody.add(new SnakePosition(0,0));
        }

        public void moveSnake(KeyEvent A){
            if(up = false){
                if(A.getKeyCode() == KeyEvent.VK_LEFT){

                    left = true;

                } else if(A.getKeyCode() == KeyEvent.VK_A){

                    left = true;

                } else{
                    left = false;
                }
            }


        }

































        public boolean growSnake(boolean foodCollision) {
            
            boolean snakeEat = false;
            SnakePosition currentLength = snakeBody.get();

            while() {

            }


            if( == ) {
                snakeEat = true;
                currentLength = snakeBody.add()
            }

            return snakeEat;
        }
    }

