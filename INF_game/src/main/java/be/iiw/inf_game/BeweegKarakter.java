/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package be.iiw.inf_game;

import be.iiw.inf_game.model.Karakter;
import java.util.TimerTask;
import javafx.application.Platform;
import javafx.scene.layout.Region;

/**
 *
 * @author theo
 */
public class BeweegKarakter extends TimerTask {
    private final Karakter model;
    private final MarioViewFXMLController controller;
    private final Region view;
    
    public BeweegKarakter(Karakter model, MarioViewFXMLController controller, Region view) {
        this.model = model;
        this.controller = controller;
        this.view = view;
    }
    
    
    public void run() {
        model.tick();
        Platform.runLater(controller::update);
    }
}
