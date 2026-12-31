/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package be.iiw.inf_game.view;

import be.iiw.inf_game.model.Bodem;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;

/**
 *
 * @author theo
 */
public class BodemView extends Region {
    private final Bodem model;
    private final AnchorPane paneel;
    
    public BodemView(Bodem model, AnchorPane bodemPane) {
        this.model = model;
        paneel = bodemPane;
        teken();
        update();
    }
 
    public void teken(){
        int i = 0;
        while (i < model.getBodemLijst().size()) {
            if(i == 4){
                model.getBodemLijst().get(i).setFill(Color.RED);
                paneel.getChildren().add(model.getBodemLijst().get(i));
                i++;
            }
            
            else if (i == model.getBodemLijst().size()-1) {
                model.getBodemLijst().get(i).setFill(new Color(0,0,0,0));
                paneel.getChildren().add(model.getBodemLijst().get(i));
                i++;
            }

            else{ 
                model.getBodemLijst().get(i).setFill(Color.DARKSEAGREEN);
                paneel.getChildren().add(model.getBodemLijst().get(i));
                i++;
            }
        }
        
    }     
    public void update() {
        paneel.getChildren().clear();
        
        paneel.setTranslateX(model.getPosX());
        //paneel.setTranslateX(1);
        
        teken();
    } 
}
