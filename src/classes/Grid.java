package classes;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Grid{
    private final int TILE_SIZE;
    private final int GRID_SIZE;

    public Grid(){
        this.GRID_SIZE = 900;
        this.TILE_SIZE = 60;
    }

    public int getTILE_SIZE() {
        return TILE_SIZE;
    }

    public int getGRID_SIZE(){
        return GRID_SIZE;
    }

    
}
