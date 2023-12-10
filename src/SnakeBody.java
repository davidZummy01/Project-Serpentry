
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

import java.util.*;

import java.sql.SQLOutput;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;


public class SnakeBody {
    private GridPane gridPane;
    private LinkedList<StackPane> snakeBody;



    private Circle fruit;

    boolean left = false;
    boolean right = false;
    boolean up = false;
    boolean down = false;
    boolean isSnakeDead = false;
    boolean isFruitEaten = false;


    public SnakeBody(GridPane gridPane) {
        this.snakeBody = new LinkedList<>();
        this.gridPane = gridPane;
    }

//    public BodyPartsPosition createSnakeBodyPart() {
//        int xcord = 6;
//        int ycord = 7;
//        BodyPartsPosition snakeBodyPart2 = new BodyPartsPosition(xcord - 1, ycord);
//        return snakeBodyPart2;
//    }

//    public void moveSnake(GridPane gridPane) {
//        int xcord = 6;
//        int ycord = 7;
//        BodyPartsPosition anotherBodyPart = new BodyPartsPosition(xcord, ycord);
//        ;
//        BodyPartsPosition snakeBodyPart = new BodyPartsPosition(xcord, ycord);
//        BodyPartsPosition movingThingy = createSnakeBodyPart();
//        snakeBody.add(anotherBodyPart);
//        snakeBody.add(snakeBodyPart);
//        snakeBody.add(movingThingy);
//
//        for (int i = 0; i < 10; i++) {
//            BodyPartsPosition lastBodyPart = snakeBody.getLast();
//            snakeBody.removeLast();
//            snakeBody.addFirst(lastBodyPart);
//        }
//
//    }


//    public void growSnake(boolean foodCollision) {
//
//        int headX = snakeBody.getFirst().getXcoordinate(); //snake head's coordinates x and y before the movement
//        int headY = snakeBody.getFirst().getYcoordinate();
//
//        headX = headX + 1; //here is where the movement logic needs to be for all possible directional cases
//        headY = headY + 1; //automation, collision, and growth scenarios
//
//        BodyPartsPosition newHead = new BodyPartsPosition(headX, headY);
//        snakeBody.addFirst(newHead);
//
//        if (checkEdibleObjectCollision() == false) {
//            snakeBody.removeLast(); //if snake does not grow continue removing last to ensure snake movement cycle continues
//        }
//    }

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

    public void moveSnake(int deltaX, int deltaY) {
        // Iterate through the snake body in reverse to update positions from tail to head
        for (int i = snakeBody.size() - 1; i > 0; i--) {
            StackPane currentPart = snakeBody.get(i);
            StackPane nextPart = snakeBody.get(i - 1);

            // Update the position of the current part to match the position of the next part
            GridPane.setColumnIndex(currentPart, GridPane.getColumnIndex(nextPart));
            GridPane.setRowIndex(currentPart, GridPane.getRowIndex(nextPart));
        }

        // Update the position of the head based on the movement delta
        StackPane head = snakeBody.getFirst();
        int currentRowIndex = GridPane.getRowIndex(head);
        int currentColIndex = GridPane.getColumnIndex(head);

        int newRowIndex = currentRowIndex + deltaY;
        int newColIndex = currentColIndex + deltaX;

        // Update the position of the head
        GridPane.setRowIndex(head, newRowIndex);
        GridPane.setColumnIndex(head, newColIndex);
    }

    public void spawnSnakeBody(int snakeLength, GridPane gridPane) {
        int xCordOne = 5;
        int xCordTwo = 6;
        int xCordThree = 7;
        final int yCord = 8;
        for (int i = 0; i < snakeLength; i++) {
            Rectangle snakeRectangle = drawBodyPartNode(); //CREATE the rectangle for each bodyPart (3 times)
            //StackPane bodyPart = new StackPane(); //create the bodypart (3 times)
            //bodyPart.getChildren().addAll(snakeRectangle);
        //    snakeBody.add(bodyPartOne); //add the body part to the LinkedList (3 times)
            if (i == 2) {
                StackPane bodyPartThree = new StackPane();
                bodyPartThree.getChildren().addAll(snakeRectangle);
                gridPane.add(bodyPartThree, xCordOne, yCord); //adds first bodyPart to grid
                snakeBody.add(bodyPartThree);
            }
            if (i == 1) {
                StackPane bodyPartTwo = new StackPane();
                bodyPartTwo.getChildren().addAll(snakeRectangle);
                gridPane.add(bodyPartTwo, xCordTwo, yCord); //adds second bodyPart to grid
                snakeBody.add(bodyPartTwo);
            }
            if (i == 0) {
            //    gridPane.add(snakeRectangle, xCordThree, yCord); //adds third bodyPart to grid but NOT YET, this is just so line 72 can recognize that last node is the head and not the middle bodyPart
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
                gridPane.add(head, xCordThree, yCord);
                snakeBody.add(head);
            }

        }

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



    public int[] getHeadCoordinates () {
        StackPane head = snakeBody.getFirst();
        int rowIndex = GridPane.getRowIndex(head);
        int columnIndex = GridPane.getColumnIndex(head);
        return new int [] {rowIndex,columnIndex};
        }



    public int[] getFruitCoordinates(GridPane gridPane) {
        for (Node node : gridPane.getChildren()) {
            if (node instanceof Circle) {
                int row = GridPane.getRowIndex(node);
                int column = GridPane.getColumnIndex(node);
                System.out.println("Fruit found at row " + row + " column " + column);
                return new int[]{row, column};
            }

        }
        System.out.println("No objectCoords found");
        return null;
    }


    public boolean checkEatenFruit() {
        if (Arrays.equals(getFruitCoordinates(gridPane), getHeadCoordinates())) {
            isFruitEaten = true;
            System.out.println("Collided!");

        } else {
            System.out.println("Not collided!");
        }
        return isFruitEaten;

    }



    public Circle drawFruitNode() {
        Circle fruitCircle = new Circle(13, Color.DARKCYAN);
        return fruitCircle;
    }


    public void spawnFruit(GridPane gridPane) {
        int columnIndex = 8;
        int rowIndex = 7;
        Circle fruit = drawFruitNode();
        GridPane.setColumnIndex(fruit, columnIndex);
        GridPane.setRowIndex(fruit, rowIndex);
        gridPane.add(fruit, rowIndex, columnIndex);
        System.out.println("Circle added to row " + rowIndex + "and Column " + columnIndex);
    }

    public boolean checkDeathCollision(GridPane gridPane) {
        StackPane head = snakeBody.getFirst();
        for (Node node : gridPane.getChildren()) { //to iterate
            if (node instanceof StackPane && node!= head) { //makes sure it does not iterate through head
                int row = GridPane.getRowIndex(node);
                int column = GridPane.getColumnIndex(node);
                int[] torsoCoordinates = new int[]{row,column};
                if(!Arrays.equals(torsoCoordinates, getHeadCoordinates())){
                    isSnakeDead = false;
                }
                else {
                    isSnakeDead = true;
                }
            }
        }
        return isSnakeDead;
    }



     }

