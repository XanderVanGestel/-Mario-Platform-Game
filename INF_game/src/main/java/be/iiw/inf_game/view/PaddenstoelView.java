/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package be.iiw.inf_game.view;

import be.iiw.inf_game.model.Paddenstoel;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Region;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;

/**
 *
 * @author thibo
 */
public class PaddenstoelView extends Region{
    private final Paddenstoel model;
    private AnchorPane paneel;

    public PaddenstoelView(Paddenstoel model) {
        this.model = model;
        teken();
        update();
    }
    
    
    
    public void teken() {
        
        paneel = new AnchorPane();
        
        Image img = new Image("paddenstoel.png");
        ImagePattern map = new ImagePattern(img);
        
        Rectangle r = new Rectangle();
        r.setWidth(40);
        r.setHeight( 40);
        r.setFill(map);
        paneel.getChildren().addAll(r);
        
        model.setCharHeight(r.getHeight());
        model.setCharWidth(r.getWidth());
    }
    
    public void update() {
        getChildren().clear();
        
        paneel.setTranslateX(model.getPosX());
        paneel.setTranslateY(model.getPosY());
        
        getChildren().addAll(paneel);
    }
  
}


