package be.iiw.inf_game;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

public class StartVensterFXMLController {

    
    @FXML
    private ResourceBundle resources;
    

    @FXML
    private URL location;

    @FXML
    private TextField TitelVenster;

    @FXML
    private ImageView imageView;
    private ImageView imageViewTitel;

    @FXML
    private Button loadSecond;

    @FXML
    private AnchorPane rootPane;

    @FXML
    void loadSecond(ActionEvent event) throws IOException, InterruptedException {
        mediaPlayer.stop(); //stopt menu muziek
        startButtonSound(); // speelt geluid van een start knop af
        AnchorPane pane = FXMLLoader.load(getClass().getResource("MarioViewFXML.fxml"));
        rootPane.getChildren().setAll(pane);      
    }
    
    private static MediaPlayer mediaPlayer;
    
    @FXML
    void initialize() {
        speelMenuMuziek();
        
    }
    /* www.youtube.com/watch?v=1kUGOmETfSM
    bronvermelding : de hulp voor het openen van een tweede venster
    */
   
    /**
     * MUZIEK AFSPELEN
     */
    
    public void speelMenuMuziek(){
        URL musicResource = getClass().getResource("wii_menu_sound.mp3");
        Media media = new Media(musicResource.toString());
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.setAutoPlay(true);
    }
    
    public void startButtonSound() throws InterruptedException {
         URL bron = getClass().getResource("wii_button_press.mp3");
         Media media = new Media(bron.toString());
         mediaPlayer = new MediaPlayer(media);
         mediaPlayer.play(); 
    }
    
}

    
