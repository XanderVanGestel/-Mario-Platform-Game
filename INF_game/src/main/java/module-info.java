module be.iiw.inf_game {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens be.iiw.inf_game to javafx.fxml;
    exports be.iiw.inf_game;
    requires javafx.media;  
    
    requires com.google.gson;
    opens be.iiw.inf_game.model to com.google.gson;
    
    
}
