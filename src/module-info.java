module snake {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires java.desktop;

    opens main.java.com.example.snake to javafx.fxml;
    exports main.java.com.example.snake;

    //--module-path
    //"C:\openjfx-21.0.1_windows-x64_bin-sdk\javafx-sdk-21.0.1\lib"
    //--add-modules
    //javafx.controls
}