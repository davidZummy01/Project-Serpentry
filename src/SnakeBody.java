import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Rotate;

import java.util.*;
public class SnakeBody {
    private GridPane gridPane;
    private LinkedList<StackPane> snakeBody;
    private Direction currentDirection;
    boolean isSnakeDead = false;
    boolean isFruitEaten = false;
    StackPane bodyPartThree = new StackPane();
    StackPane bodyPartTwo = new StackPane();
    StackPane head = new StackPane();

    public SnakeBody(GridPane gridPane) {
        this.snakeBody = new LinkedList<>();
        this.gridPane = gridPane;
    }

    public Direction getCurrentDirection(){
        return this.currentDirection;
    }
    public void setCurrentDirection(Direction direction){
        this.currentDirection = direction;
    }

    public void moveSnake() {
        checkEatenFruit();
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



    public Rectangle drawBodyPartNode() {
        Rectangle snakeRectangle = new Rectangle(36, 36);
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
            //    gridPane.add(snakeRectangle, xCordThree, yCord); //adds third bodyPart to grid but NOT YET, this is just so line 72 can recognize that last node is the head and not the middle bodyPart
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



    public void growSnake(GridPane gridPane) {
        StackPane finalBodyPart = snakeBody.getLast();
        int row = GridPane.getRowIndex(finalBodyPart);
        int column = GridPane.getColumnIndex(finalBodyPart);

        // Create a new body part (rectangle) for the snake
        Rectangle newBodyPart = drawBodyPartNode();
        StackPane newStackPane = new StackPane();
        newStackPane.getChildren().addAll(newBodyPart);

        // Set the new body part position to the same as the final body part
        GridPane.setColumnIndex(newStackPane, column);
        GridPane.setRowIndex(newStackPane, row);

        // Add the new body part to the gridPane and the snakeBody list
        gridPane.add(newStackPane, column, row);
        snakeBody.add(newStackPane);
    }

    int[] headCoordinates = new int[2];
    public int[] getHeadCoordinates () {
        StackPane head = snakeBody.getFirst();
        int rowIndex = GridPane.getRowIndex(head);
        int columnIndex = GridPane.getColumnIndex(head);
        System.out.println("Head found at row " + rowIndex + " column " + columnIndex);
        headCoordinates[0] = rowIndex;
        headCoordinates [1] = columnIndex;
        return headCoordinates;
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
            isFruitEaten = false;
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

    public void deSpawnFruit(GridPane gridPane) {
        for (Node node : gridPane.getChildren()) {
            if (node instanceof Circle) {
                gridPane.getChildren().remove(node);
                growSnake(gridPane);

            }
        }
    }


    public boolean checkDeathCollision(GridPane gridPane) {
        StackPane head = snakeBody.getFirst();
        for (Node node : gridPane.getChildren()) { //to iterate
            if (node instanceof StackPane && node!= head) { //makes sure it does not iterate through head
                int row = GridPane.getRowIndex(node);
                int column = GridPane.getColumnIndex(node);
                int[] torsoCoordinates = new int[]{row,column};
                if(Arrays.equals(torsoCoordinates, getHeadCoordinates())){
                    isSnakeDead = true;
                    System.out.println("SELF-DEAD");
                    System.exit(1);
                }
                else {
                    isSnakeDead = false;
                }
            }
        }
        if(headCoordinates[0]<0 || headCoordinates[1]<0 || headCoordinates[0]>15 || headCoordinates[1]>14 ) {
            isSnakeDead = true;
            System.out.println("WALL-DEAD");
            System.exit(1);
        }
        return isSnakeDead;
    }






}

