module classes {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;
    requires java.desktop;

    opens classes to javafx.fxml;
    exports classes;

    //--module-path
    //"C:\openjfx-21.0.1_windows-x64_bin-sdk\javafx-sdk-21.0.1\lib"
    //--add-modules
    //javafx.controls
}