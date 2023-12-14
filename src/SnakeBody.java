
import java.awt.event.KeyEvent;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.util.Duration;
import javafx.scene.shape.Rectangle;
import org.w3c.dom.css.Rect;
import java.util.LinkedList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;


public class SnakeBody {
    private GridPane gridPane;
    private LinkedList<BodyPartsPosition> snakeBody;

    boolean left = false;
    boolean right = false;
    boolean up = false;
    boolean down = false;
    boolean snakeCollided = false;
    boolean didSnakeEat = false;

    public SnakeBody(GridPane gridPane) {
        snakeBody = new LinkedList<>();
        snakeBody.add(new BodyPartsPosition(0, 0));
        this.gridPane = gridPane;
        this.snakeBody = new LinkedList<>();
        this.gridPane = gridPane;
        spawnSnakeBody(3, gridPane);
    }

    public BodyPartsPosition createSnakeBodyPart(){
        int xcord = 6;
        int ycord = 7;
        BodyPartsPosition snakeBodyPart2 = new BodyPartsPosition(xcord-1,ycord);
        return snakeBodyPart2;
    }

    public void moveSnake() {
        int xcord = 6;
        int ycord = 7;
        BodyPartsPosition anotherBodyPart = new BodyPartsPosition(xcord,ycord);;
        BodyPartsPosition snakeBodyPart = new BodyPartsPosition(xcord,ycord);
        BodyPartsPosition movingThingy = createSnakeBodyPart();
        snakeBody.add(anotherBodyPart);
        snakeBody.add(snakeBodyPart);
        snakeBody.add(movingThingy);

        for(int i = 0; i < 10; i++){
            BodyPartsPosition lastBodyPart = snakeBody.getLast();
            snakeBody.removeLast();
            snakeBody.addFirst(lastBodyPart);
        }





    }


    public void growSnake() {

        StackPane oldSnakeTailPane = snakeBody.getLast();

        int oldTailRowIndex = GridPane.getRowIndex(oldSnakeTailPane); //find and assign old tail coordinates
        int oldTailColumnIndex = GridPane.getColumnIndex(oldSnakeTailPane);
        
        Rectangle newSnakeTailElement = new Rectangle();
        newSnakeTailElement = drawBodyPartNode(); //create and assign dimensions and color to new snake rectanlge bodypart

        StackPane newSnakeTailPane = new StackPane();
        newSnakeTailPane.getChildren().addAll(newSnakeTailElement);
        newSnakeTailPane.setRotate(oldSnakeTailPane.getRotate()); //this re-orientates the added snake bodypart to the rest of the snake body

        gridPane.add(newSnakeTailPane, oldTailColumnIndex, oldTailRowIndex); //add these new aspects to the gridpane

        snakeBody.add(newSnakeTailPane); //adding the new element to the snakeBody LinkedList
    }

    

   /* public boolean checkCollision() {
        BodyPartsPosition head = snakeBody.getFirst();
        for (int i = 1; i < snakeBody.size(); i++) {
            if (head.equals(snakeBody.get(i))) {
                snakeCollided = true;
            } else {
                snakeCollided = false; */


                public Rectangle drawBodyPartNode () {
                    Rectangle snakeRectangle = new Rectangle(37, 27);
                    snakeRectangle.setFill(Color.BLUE);
                    return snakeRectangle;
                }

                public void spawnSnakeBody ( int snakeLength, GridPane gridPane){

                    for (int i = 0; i <= snakeLength; i++) {
                        Rectangle snakeRectangle = drawBodyPartNode(); //CREATE the rectangle (3 times)
                        BodyPartsPosition snakeBodyPart = new BodyPartsPosition(i, 0); //create the bodypart (3 times)
                        snakeBody.add(snakeBodyPart); //add the body part to the linkedlist (3 times)
                        if (i == 0) {
                            gridPane.add(snakeRectangle, 5, 8); //adds first bodyPart to grid
                        }
                        if (i == 1) {
                            gridPane.add(snakeRectangle, 6, 8); //adds second bodyPart to grid
                        }
                        if (i == 2) {
                            gridPane.add(snakeRectangle, 7, 8); //adds third bodyPart to grid but NOT YET, this is just so line 72 can recognize that last node is the head and not the middle bodyPart
                                StackPane head = new StackPane();
                                Circle eyeOne = new Circle();
                                Circle eyeTwo = new Circle();
                                Circle eyeBallOne = new Circle();
                                Circle eyeBallTwo = new Circle();
                                Arc tongue = new Arc(0, 0, 13, 10, -90, 180); //Parameters centerX, centerY, radiusX, radiusY, startAngle, length
                                tongue.setType(ArcType.ROUND);
                                tongue.setFill(Color.RED);
                                eyeOne.setFill(Color.WHITE);
                                eyeBallOne.setFill(Color.BLACK);
                                eyeTwo.setFill(Color.WHITE);
                                eyeBallTwo.setFill(Color.BLACK);
                                eyeOne.setRadius(5);
                                eyeBallOne.setRadius(2);
                                eyeTwo.setRadius(5);
                                eyeBallTwo.setRadius(2);
                                head.getChildren().addAll(snakeRectangle, eyeOne, eyeTwo, eyeBallOne, eyeBallTwo, tongue);
                                StackPane.setMargin(eyeOne, new Insets(-12, -4, 0, 0)); //Parameters are double top, double right, double bottom, double left
                                StackPane.setMargin(eyeTwo, new Insets(0, -4, -12, 0));
                                StackPane.setMargin(eyeBallOne, new Insets(-12, -7, 0, 0));
                                StackPane.setMargin(eyeBallTwo, new Insets(0, -7, -12, 0));
                                StackPane.setMargin(tongue, new Insets(-6, -39, -6, 0));
                                gridPane.add(head, 7, 8); //this is to change the x radius of the last body part
                            }

                        }

                        // for(Node: node)


//    public boolean checkCollision() {
//        BodyPartsPosition head = snakeBody.getFirst();
//        for (int i = 1; i < snakeBody.size(); i++) {
//            if (head.equals(snakeBody.get(i))) {
//                snakeCollided = true;
//            } else {
//                snakeCollided = false;
//            }
//
//        }
//                return snakeCollided;
//    }

                        // public boolean checkEatenFruit(BodyPartsPosition headCoordinates){
                        //     BodyPartsPosition head = snakeBody.getFirst();
                        //     if(head.equals(getHeadCoordinates())){
                        //         didSnakeEat= true;
                        //
                        //     }
                        //
                        // }
                }
     }

