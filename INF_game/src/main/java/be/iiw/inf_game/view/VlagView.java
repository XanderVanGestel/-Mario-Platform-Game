/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package be.iiw.inf_game.view;

import be.iiw.inf_game.model.Vlag;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
/**
 *
 * @author vange
 */
public class VlagView extends Region{
    private final Vlag model;
    private AnchorPane paneel;
    private AnchorPane paneel1;
    Rectangle vlag;
    Rectangle vlag1;
    
    public VlagView(Vlag model){
        this.model = model;
        teken();
        update();
    }
    
    public void teken(){
        paneel = new AnchorPane();
        
        Rectangle buis = new Rectangle();
        buis.setY(-150);
        buis.setWidth(10);
        buis.setHeight(150);
        buis.setFill(Color.ORANGE);
        
        
        vlag = new Rectangle();
        vlag.setY(-140);
        vlag.setWidth(60);
        vlag.setHeight(30);
        vlag.setFill(Color.BLACK);
        
        
        
        model.setCharWidth(10);
        model.setCharHeight(150);
        
        paneel.getChildren().addAll(vlag,buis);
    
        
    }
    public void vlagGeraakt(int vlagHoogte){              
        if (vlagHoogte == 0){
            vlag1 = new Rectangle();
        
            vlag1.setY(-140);
            vlag1.setX(10);
            vlag1.setWidth(60);
            vlag1.setHeight(30);
            vlag1.setFill(Color.RED);

 
            vlag.setVisible(false);
        
        model.setCharWidth(10);
        model.setCharHeight(150);
        
        paneel.getChildren().addAll(vlag1);
        }
        
        vlag1.setTranslateY(2*vlagHoogte);
    }
    public void update(){
        getChildren().clear();
        
        paneel.setTranslateX(model.getPosX());
        paneel.setTranslateY(model.getPosY());
        
        
        getChildren().addAll(paneel);       
    }
}
