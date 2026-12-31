/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package be.iiw.inf_game.view;

import be.iiw.inf_game.model.Mario;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 *
 * @author theo
 */
public class MarioView extends Region {
    private final Mario model;
    private AnchorPane paneel;
    
   
    public MarioView(Mario model) {
        this.model = model;
        teken();
        update();
    }
    
    public void teken() {
        
        paneel = new AnchorPane();
                
        Rectangle body = new Rectangle();
        body.setWidth(20);
        body.setHeight(60);
        body.setFill(Color.BLUE);
        
        Rectangle hoed = new Rectangle();
        hoed.setWidth(20);
        hoed.setHeight(8);
        hoed.setFill(Color.RED);
        
        Rectangle pet = new Rectangle();
        pet.setY(6);
        pet.setWidth(30);
        pet.setHeight(6);
        pet.setFill(Color.RED);
        
        Rectangle schoenen = new Rectangle();
        schoenen.setY(50);
        schoenen.setWidth(20);
        schoenen.setHeight(10);
        schoenen.setFill(Color.BLACK);
        
        Rectangle hand = new Rectangle();
        hand.setX(20);
        hand.setY(30);
        hand.setWidth(10);
        hand.setHeight(10);
        hand.setFill(Color.BISQUE);
        
        Rectangle gezicht = new Rectangle();
        gezicht.setY(12);
        gezicht.setWidth(20);
        gezicht.setHeight(12);
        gezicht.setFill(Color.BISQUE);
        
        Rectangle oog = new Rectangle();
        oog.setX(14);
        oog.setY(16);
        oog.setWidth(4);
        oog.setHeight(4);
        oog.setFill(Color.BLACK);
        
        Rectangle mouw = new Rectangle();
        mouw.setX(14);
        mouw.setY(26);
        mouw.setWidth(6);
        mouw.setHeight(12);
        mouw.setFill(Color.RED);
        
        Rectangle hitbox = new Rectangle();
        hitbox.setWidth(20);
        hitbox.setHeight(60);
        Color hitboxColor = new Color(0, 0, 0, 0); 
        hitbox.setFill(hitboxColor);
        

        paneel.getChildren().addAll(hitbox,body,hoed,pet,schoenen,hand, gezicht,
                oog, mouw);
        model.setCharHeight(hitbox.getHeight());
        model.setCharWidth(hitbox.getWidth());
        model.resetPosition();
    }
    
    public void update() {
        getChildren().clear();
        
        paneel.setTranslateX(model.getPosX());
        paneel.setTranslateY(model.getPosY());
        
        getChildren().addAll(paneel);
        
    }
    
    public void getX(){
        model.getPosX();
    }
    public void getY(){
        model.getPosY();
    }
    
    public boolean isDood(){
        return model.getBeginX() == model.getPosX();
    }  
      
}
