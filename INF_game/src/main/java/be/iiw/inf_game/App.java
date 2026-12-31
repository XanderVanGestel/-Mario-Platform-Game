package be.iiw.inf_game;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * JavaFX App
 * 
 * Verdeling:
 * Thibo De Belie:      40%
 * Theo Dom:            40%
 * Xander Van Gestel:   20%
 * 
 * Bronvermelding staat in de code waar toepasselijk.
 * 
 * 
 */
public class App extends Application {

    private static Scene scene;
    private int screenWidth;
    private int screenHeight;
    
    @Override
    public void start(Stage stage) throws IOException {
        screenWidth = 1280;
        screenHeight = 720;
        scene = new Scene(loadFXML("StartVensterFXML"), screenWidth, screenHeight );
        /*scene = new Scene(loadFXML("primary"), 1280, 1000 );*/
        stage.setScene(scene);  
        stage.setTitle("Mario Game by Xander, Thibo & Theo");
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(loadFXML(fxml));
         
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
   
}