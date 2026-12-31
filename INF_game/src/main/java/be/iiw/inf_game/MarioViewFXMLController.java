package be.iiw.inf_game;

import be.iiw.inf_game.model.Bodem;
import be.iiw.inf_game.model.CountdownTimer;
import be.iiw.inf_game.model.Mario;
import be.iiw.inf_game.model.Paddenstoel;
import be.iiw.inf_game.model.Plant;
import be.iiw.inf_game.model.Vlag;
import be.iiw.inf_game.view.BodemView;
import be.iiw.inf_game.view.MarioView;
import be.iiw.inf_game.view.PaddenstoelView;
import be.iiw.inf_game.view.PlantView;
import java.io.IOException;
import be.iiw.inf_game.view.VlagView;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Timer;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import static javafx.scene.input.KeyCode.LEFT;
import static javafx.scene.input.KeyCode.RIGHT;
import static javafx.scene.input.KeyCode.UP;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.text.Text;

public class MarioViewFXMLController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private AnchorPane bodemPane;

    @FXML
    private Text countdown;
    
    @FXML
    private Text aantalLevensText;

    @FXML
    private AnchorPane marioPaneel;

    @FXML
    private AnchorPane rootPane2;

    
    private MarioView marioView;
    private Mario marioModel;
    
    private Paddenstoel paddenstoelModel;
    private PaddenstoelView paddenstoelView;
    
    private BodemView bodemView;
    private Bodem bodem;
    
    private Plant plantModel;
    private PlantView plantView;

    private Vlag vlagModel;
    private VlagView vlagView;
    
    private static MediaPlayer mediaPlayer;
    private CountdownTimer countdownTask;
    
    private Timer countdownTimer;
    private Timer paddenstoelTimer;    

    private Timer beweegTimer;
    private Timer plantTimer;
    


    @FXML
    void initialize() {
       
        bodem = new Bodem();
        bodemView = new BodemView(bodem, bodemPane);
        
        marioModel = new Mario(this , 200, bodem , 5);
        marioView = new MarioView(marioModel);
       
        paddenstoelModel = new Paddenstoel(450,800,0.75,bodem);
        paddenstoelView = new PaddenstoelView(paddenstoelModel);

        vlagModel = new Vlag(2200,bodem);
        vlagView = new VlagView(vlagModel);
 
        marioPaneel.getChildren().addAll(marioView );
        marioPaneel.getChildren().addAll(paddenstoelView);
        marioPaneel.getChildren().addAll(vlagView);
        
        marioPaneel.setOnKeyPressed(this::beweeg);
        marioPaneel.setOnKeyReleased(this::setRelease);
        marioPaneel.setFocusTraversable(true);
        start();
        speelOverworldMuziek();
        
        
        
    }
   
    public void start() {
       //TimerTask voor de beweging van Mario
        BeweegKarakter beweegTask = new BeweegKarakter(marioModel, this, marioView);
        beweegTimer = new Timer(true);
        beweegTimer.scheduleAtFixedRate(beweegTask, 0, 5);
        
        //TimerTask voor de aftelklok (die score bepaalt)
        countdownTask = new CountdownTimer(this,300);
        countdownTimer = new Timer(true);
        countdownTimer.scheduleAtFixedRate(countdownTask, 0, 1000);
        
        //TimerTask Paddenstoel
        BeweegKarakter paddenstoelTask = new BeweegKarakter(paddenstoelModel, this, paddenstoelView);
        paddenstoelTimer = new Timer(true);
        paddenstoelTimer.scheduleAtFixedRate(paddenstoelTask, 0, 10);
        
        plantModel = new Plant(845,bodem,0.5 , countdownTask);
        plantView = new PlantView(plantModel);
        
        //TimerTask Plant
        BeweegKarakter plantTask = new BeweegKarakter(plantModel , this, plantView);
        plantTimer = new Timer(true);
        plantTimer.scheduleAtFixedRate(plantTask, 0, 10);
        
        marioPaneel.getChildren().addAll(plantView); 
    }
   
    public void update() {
        
        //camera systeem
        if (marioModel.getCameraMoving()) {
            plantModel.cameraMove();
            paddenstoelModel.cameraMove();
            vlagModel.cameraMove();
        }
        
        marioView.update();
        paddenstoelView.update();
        plantView.update();
        vlagView.update();
        
        boolean interact = marioModel.interact(plantModel,paddenstoelModel , vlagModel);
        if (interact){
            reset();
            marioModel.aantalLevensMin();
            
        }
        aantalLevensText.setText(""+marioModel.getAantalLevens()); 
        eindeGame();
        

    }
    
    public void reset() {
        bodem.resetCamera();
        plantModel.resetCameraMove();
        vlagModel.resetCameraMove();
        marioModel.resetPosition();
        paddenstoelModel.resetCameraMove();
        mediaPlayer.stop();
        speelDoodMuziek();
        speelOverworldMuziek();
        update();
        
    }
    
   
   /**
    * Deze functie wordt opgeroepen wanneer een toets wordt ingedrukt en bepaalt
    * de beweging van een Karakter (mario).
    * @param e - KeyEvent (indrukken)
    */ 
    public void beweeg(KeyEvent e) {
        
        switch (e.getCode()) {
            case RIGHT:
                marioModel.setKeyPressedRight(true);
                marioModel.setVelocityX(1.5);
                break;
            case LEFT:
                marioModel.setKeyPressedLeft(true);
                marioModel.setVelocityX(-1.5);
                break;
            case UP: // eventueel een spatie later
                marioModel.setKeyPressedUp(true);
                if(marioModel.getPosY() >= marioModel.getVloerCoord(marioModel.getPosX())) marioModel.setVelocityY(-3.3333);
                // if statement behoed tegen oneindig hoog springen
                break;            
        }
        update();
    }
    /**
     * Deze functie zorgt voor een onderschijd tussen verschillende manieren van
     * toetsen in te drukken (pressed/released) en zorgt voor vlotte, niet haperende
     * beweging van karakters (mario).
     * @param e - KeyEvent (loslaten) 
     */
    public void setRelease(KeyEvent e){
        switch (e.getCode()){
            case RIGHT:
                marioModel.setKeyPressedRight(false);
                break;
            case LEFT:
                marioModel.setKeyPressedLeft(false);
                break;
            case UP:
                marioModel.setKeyPressedUp(false);
                break;
        }
        update();
    }
    
    public void setCountdown(String text) {
        countdown.setText(text);
    }
    public void setAantalLevens(String text){
        aantalLevensText.setText(text);
    }
     
       
    /*
     * MUZIEK EN GELUIDEN
     * 
     */
    
    public void speelOverworldMuziek(){
        URL musicResource = getClass().getResource("overworld.mp3");
        Media media = new Media(musicResource.toString());
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.setAutoPlay(true);
    }
    
    public void speelDoodMuziek(){
        URL musicResource = getClass().getResource("death_mario_song.mp3");
        Media media = new Media(musicResource.toString());
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.setAutoPlay(true);
    }  
    
    public void speelGameOver(){
        URL musicResource = getClass().getResource("death_mario_song.mp3");
        Media media = new Media(musicResource.toString());
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.setAutoPlay(true);
    }
    
    public void speelVictory(){
        URL musicResource = getClass().getResource("Mario's Victory Theme.mp3");
        Media media = new Media(musicResource.toString());
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.setAutoPlay(true);
    }
    
    public void eindeGame(){
        
        //System.out.println("einde game");
        if(marioModel.isVlagGeraakt() == true){
            marioModel.setVelocityX(0);
            marioModel.setVelocityY(0);
            marioModel.setKeyPressedLeft(false);
            marioModel.setKeyPressedUp(false);
            marioModel.setKeyPressedRight(false);
            countdownTimer.cancel();
            paddenstoelTimer.cancel();
            plantTimer.cancel();
            
            mediaPlayer.stop();
            speelVictory();
            int hoogte = vlagModel.getVlagHoogte();
            vlagView.vlagGeraakt(hoogte);
            if (hoogte < 55) {
                hoogte++;
            }
            vlagModel.setVlagHoogte(hoogte);
            if (hoogte ==55){
                beweegTimer.cancel();
                loadVictory();
            }
        }
        
        if(countdownTask.getTimeLeft() ==  0 || marioModel.getAantalLevens() == 0){
            marioModel.setVelocityX(0);
            marioModel.setVelocityY(0);
            marioModel.setKeyPressedLeft(false);
            marioModel.setKeyPressedUp(false);
            marioModel.setKeyPressedRight(false);
            countdownTimer.cancel();
            paddenstoelTimer.cancel();
            beweegTimer.cancel();
            plantTimer.cancel();
            loadGameOver();
        }
        
    }
        
    public void loadGameOver(){
        try{
            AnchorPane pane = FXMLLoader.load(getClass().getResource("GameOverVensterFXML.fxml"));
            rootPane2.getChildren().setAll(pane);
            mediaPlayer.stop();
            mediaPlayer.dispose();
        }
        catch(IOException e){
            
        }
        
    }
    
    public void loadVictory(){
        try{
            AnchorPane pane = FXMLLoader.load(getClass().getResource("WinVensterFXML.fxml"));
            rootPane2.getChildren().setAll(pane);
        }
        catch(IOException e){
        }
    }
} 