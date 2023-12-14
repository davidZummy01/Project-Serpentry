
import java.awt.*;
import java.awt.event.KeyEvent;

import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.scene.transform.Rotate;
import javafx.util.Duration;
import javafx.scene.shape.Rectangle;
import org.w3c.dom.css.Rect;
import java.util.LinkedList;
import java.util.Stack;



public class SnakeBody {

    int xCordOne = 5;
    int xCordTwo = 6;
    int headxCord = 7;
    final int yCord = 8;
    private GridPane gridPane;
    private LinkedList<StackPane> snakeBody;

    private Direction currentDirection;

    StackPane head = new StackPane();
    StackPane bodyPartTwo = new StackPane();
    StackPane bodyPartThree = new StackPane();


    boolean snakeCollided = false;
    boolean didSnakeEat = false;

    public SnakeBody(GridPane gridPane) {
        this.snakeBody = new LinkedList<>();
        this.gridPane = gridPane;
        this.currentDirection = Direction.RIGHT;
    }

    public Direction getCurrentDirection(){
        return this.currentDirection;
    }
    public void setCurrentDirection(Direction direction){
        this.currentDirection = direction;
    }

    public Duration setMovementSpeed(String speedType){
        Duration speed = Duration.millis(150);;
       if(speedType.equalsIgnoreCase("Fast")){
           speed = Duration.millis(100);
       }else if (speedType.equalsIgnoreCase("Normal")){
           speed = Duration.millis(150);
       }else if(speedType.equalsIgnoreCase("Slow")){
           speed = Duration.millis(300);
       }
       return speed;
    }


    public void moveSnake() {
        // we already know that 3 body parts exists, head is the first and so on ....
        int incrementX = 0;
        int incrementY = 0;

        switch(currentDirection){
            case UP -> incrementY = -1;
            case DOWN -> incrementY = 1;
            case LEFT -> incrementX = -1;
            case RIGHT -> incrementX = 1;
        }


        for(int i = snakeBody.size() -1; i > 0; i--){// a for-loop for testing how the movement mechanic should work

            StackPane snakeBackBodyPart = snakeBody.get(i);
            StackPane snakeFrontBodyPart = snakeBody.get(i-1);

            GridPane.setColumnIndex(snakeBackBodyPart, GridPane.getColumnIndex(snakeFrontBodyPart));
            GridPane.setRowIndex(snakeBackBodyPart, GridPane.getRowIndex(snakeFrontBodyPart));
        }

        StackPane snakeHead = snakeBody.getFirst();

        int currentRowIndex = GridPane.getRowIndex(snakeHead);
        int currentColumnIndex = GridPane.getColumnIndex(snakeHead);

        int newRowIndex = currentRowIndex + incrementY;
        int newColumnIndex = currentColumnIndex + incrementX;

        GridPane.setRowIndex(snakeHead, newRowIndex);
        GridPane.setColumnIndex(snakeHead, newColumnIndex);
        bodyDirection(snakeHead, currentDirection);
    }

    private void bodyDirection(StackPane snakeHead, Direction currentDirection){

        double angle = 0;
        switch(currentDirection){
            case UP -> angle = -90;
            case DOWN ->  angle = 90;
            case RIGHT -> angle = 0;
            case LEFT -> angle = 180;
        }
        snakeHead.getTransforms().clear();
        snakeHead.getTransforms().add(new Rotate(angle, snakeHead.getWidth()/2,snakeHead.getHeight()/2));
        bodyPartTwo.getTransforms().add(new Rotate(angle, snakeHead.getWidth()/2,snakeHead.getHeight()/2));
        bodyPartThree.getTransforms().add(new Rotate(angle, snakeHead.getWidth()/2,snakeHead.getHeight()/2));

    }


    public static Node getChild(GridPane gridPane,int row, int column){
        for (Node node : gridPane.getChildren()){
            if (node instanceof StackPane){
                int rowIndex = GridPane.getRowIndex(node);
                System.out.println("this is the rowIndex: " + rowIndex);
                int columnIndex = GridPane.getColumnIndex(node);
                System.out.println("this is the columnIndex: " + rowIndex);
                if (rowIndex == row && columnIndex == column){
                    return node;

                }

            }

        }
        System.out.print("No node found");
        return null;
    }



    public boolean checkEdibleObjectCollision() {

        //add edible object collision logic

        return false;
    }



    public Rectangle drawBodyPartNode() {
        Rectangle snakeRectangle = new Rectangle(37, 22);
        Color randomBodyColor = getRandomColors();
        snakeRectangle.setFill(randomBodyColor);
        return snakeRectangle;
    }

    public Color getRandomColors() { //This is to make the snakeBody rainbow
        double green = Math.random();
        double red = Math.random();
        double blue = Math.random();
        return new Color(red, green, blue, 1.0);
    }

    public void spawnSnakeBody(int snakeLength, GridPane gridPane) {
        for (int i = 0; i < snakeLength; i++) {
            Rectangle snakeRectangle = drawBodyPartNode(); //CREATE the rectangle for each bodyPart (3 times)
            //StackPane bodyPart = new StackPane(); //create the bodypart (3 times)
            //bodyPart.getChildren().addAll(snakeRectangle);
            //    snakeBody.add(bodyPartOne); //add the body part to the LinkedList (3 times)
            if (i == 2) {
                bodyPartThree.getChildren().addAll(snakeRectangle);
                gridPane.add(bodyPartThree, xCordOne, yCord); //adds first bodyPart to grid
                snakeBody.add(bodyPartThree);
            }
            if (i == 1) {
                bodyPartTwo.getChildren().addAll(snakeRectangle);
                gridPane.add(bodyPartTwo, xCordTwo, yCord); //adds second bodyPart to grid
                snakeBody.add(bodyPartTwo);
            }
            if (i == 0) {
                //    gridPane.add(snakeRectangle, headxCord, yCord); //adds third bodyPart to grid but NOT YET, this is just so line 72 can recognize that last node is the head and not the middle bodyPart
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
                gridPane.add(head, headxCord, yCord);
                snakeBody.add(head);
            }

        }

    }


    public int[] getHeadCoordinates () {
        StackPane head = snakeBody.getFirst();
        int rowIndex = GridPane.getRowIndex(head);
        int columnIndex = GridPane.getColumnIndex(head);
        return new int [] {rowIndex,columnIndex};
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


/*

            StackPane lastBodyPart = snakeBody.getLast();       // creating a reference for the last body part
            snakeBody.removeLast();
            Node nodeTail = getChild(gridPane,yCord,xCordOne);
            if(nodeTail instanceof StackPane){
                gridPane.getChildren().remove(nodeTail);
            }                                                   // Until line 58 we are removing the last body part of the snake and the very node that is positioned at the tail of the snake
            snakeBody.add(1, lastBodyPart);
            gridPane.add(bodyPartThree,yCord,xCordTwo);
            StackPane snakeHead = snakeBody.get(1);
            snakeBody.remove(snakeHead);
            Node nodeHead = getChild(gridPane,yCord,xCordTwo);
            if(nodeHead instanceof StackPane){
                gridPane.getChildren().remove(nodeHead);
            }
            snakeBody.addFirst(snakeHead);
            gridPane.add(bodyPartThree,yCord,headxCord+1);
             */

            /*
            StackPane lastBodyPart = snakeBody.getLast();    // snake movement method for moving head forward then adding tail to the heads previous position
            StackPane head = snakeBody.getFirst();
            Node nodeHead = getChild(gridPane,yCord,headxCord);
            if(nodeHead instanceof StackPane){
                gridPane.getChildren().remove(nodeHead);
            }
            gridPane.add(head,headxCord + 1,yCord);
            Node nodeTail = getChild(gridPane,yCord,xCordOne);
            if(nodeTail instanceof StackPane){
                gridPane.getChildren().remove(nodeTail);
            }
            snakeBody.removeLast();
            gridPane.add(lastBodyPart,headxCord, yCord);
            snakeBody.add(1,lastBodyPart);

             */

