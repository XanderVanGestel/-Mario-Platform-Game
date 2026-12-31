package be.iiw.inf_game;

import be.iiw.inf_game.model.Mario;
import be.iiw.inf_game.model.Vlag;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Text;

public class WinVensterFXMLController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ListView<String> highScoreLijst;

    @FXML
    private Button nameButton;
    
    @FXML
    private AnchorPane rootPane;

    @FXML
    private Text scoreText;
    
    private Mario marioModel;
    private Vlag vlagModel;
    private boolean buttonPressed;

    
    @FXML
    void initialize() {
            nameButton.setOnAction(this::showScores);
            
            highScoreLijst = new ListView<>();
            
            rootPane.getChildren().add(highScoreLijst);
            highScoreLijst.setTranslateX(525);
            highScoreLijst.setTranslateY(265);
            buttonPressed = false;
    }
    
    public void showScores(ActionEvent e) {
        if(!buttonPressed) {
            
            buttonPressed = true;
            System.out.println("button pressed");
            ArrayList<String> scores = displayHighScore();
            for (String s : scores) {
                highScoreLijst.getItems().add(0,s);
            }
        }
        
    }
    
    
    /**
     * de volgende functie is geschreven met behulp van instructies via 
     * https://www.youtube.com/watch?v=HSuVtkdej8Q
     * 
     * 
     * @return 
     */
    public ArrayList displayHighScore() {
        ArrayList<String> scoreList = new ArrayList(); 
        
        
        String pathStr = "src/main/java/be/iiw/inf_game/model/scores.json";
        File input = new File(pathStr);
        
        try {
            JsonElement fileElement = JsonParser.parseReader(new FileReader(input));
            JsonArray arrayOfScores = fileElement.getAsJsonArray();
           
           for (JsonElement j : arrayOfScores) {
                JsonObject scoreObject = j.getAsJsonObject();
                
                String scoreNaam = scoreObject.get("naam").getAsString();
                int actualScore = scoreObject.get("score").getAsInt();
                
                scoreList.add(actualScore+ " - "+scoreNaam);
            }
        }
        catch (JsonIOException | JsonSyntaxException | FileNotFoundException e) {
        }
        
        return scoreList;
    }


}