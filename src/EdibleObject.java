

import java.util.Random;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class EdibleObject {

     
     @FXML
     
     private GridPane gridPane;
   
     @FXML
     public void spawnObject(ActionEvent event) {
          Circle fruit = createCircle();
          
          Random random = new Random();
          

          int randomRow = random.nextInt(14);
          int randomColumn = random.nextInt(14);
          
          Boolean circleFound = false;
          for (Node node : gridPane.getChildren()){
               if (node instanceof Circle){
                    circleFound = true;
                    break;
               }    
          }
          
          if(!circleFound){
               gridPane.add(fruit, randomColumn, randomRow);   
          }
          
     }

   
     public int[] getObjectCoordinates(){
          for(Node node : gridPane.getChildren()){
               if (node instanceof Circle){
                    int row = GridPane.getRowIndex(node);
                    int column = GridPane.getColumnIndex(node);
                    return new int[]{row, column};
               }

          }
          return null;
     }


     private Circle createCircle(){
          Circle circle = new Circle(25, Color.GREEN);
          circle.setTranslateX(7.5);
          return circle;
     }


}
