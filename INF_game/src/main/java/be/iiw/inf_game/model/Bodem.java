
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package be.iiw.inf_game.model;

import java.util.ArrayList;
import javafx.scene.shape.Rectangle;

/**
 *
 * @author theo
 */
public class Bodem {
    private ArrayList<Rectangle> bodemLijst;
    private double vloerCoord;
    private double rightWall, leftWall;
    private double posX;
    
    private Rectangle bodemDeel0, bodemDeel99; //level boundaries
    
    private Rectangle bodemDeel1;
    private Rectangle bodemDeel2;
    private Rectangle bodemDeel3;
    private Rectangle bodemDeel4;
    private Rectangle bodemDeel5;
    private Rectangle bodemDeel6;
    
    
    
    private Rectangle buis1;
    
    private Rectangle currentRect; // De rectangle waarop speler zich bevindt
    private Rectangle rightRect; // De volgende rectangle naar rechts
    private Rectangle leftRect; // de volgende naar links.
    
    public Bodem() {
        posX = 0;
        bodemLijst = new ArrayList();
        createLevel();
        bodemLijst.add(bodemDeel0);
        bodemLijst.add(bodemDeel1);
        bodemLijst.add(bodemDeel2);
        bodemLijst.add(bodemDeel3);
        bodemLijst.add(buis1);
        bodemLijst.add(bodemDeel4);
        bodemLijst.add(bodemDeel5);
        bodemLijst.add(bodemDeel6);
        bodemLijst.add(bodemDeel99);
    }

    public ArrayList<Rectangle> getBodemLijst() {
        return bodemLijst;
    }
    
    
    public void createLevel() {
        
        bodemDeel0 = new Rectangle(-5,0,5,1300);            // linker rechthoek niet te zien
        bodemDeel1 = new Rectangle(0, 600, 400, 600);       // Eerste deel bodem
        bodemDeel2 = new Rectangle(400,550,50,2000);        // Rechthoek naar boden
        bodemDeel3 = new Rectangle(449, 630, 560, 600);     // Tweede deel rechthoek
        buis1 = new Rectangle(840 , 550 , 50 , 80);         // Invoegen van de buis
        bodemDeel4 = new Rectangle(890 , 630,121,600);
        bodemDeel5 = new Rectangle(1010, 600, 270, 600);    // Derde deel rechthoek
        bodemDeel6 = new Rectangle(1280,560,2000,500);
        bodemDeel99 = new Rectangle(2280,0,5,1300);         // Laatste rechthoek niet te zien rechterkant

    }
    
     public double getVloerCoord(double pos) {
     
        for (Rectangle r : bodemLijst) {
            double xEind = r.getX() + r.getWidth();
            if (xEind > pos && pos > r.getX() ) {
                vloerCoord = r.getY();
                return vloerCoord;
            } 
        }
        // Indien er geen vloercoord gevonden wordt valt mario in een gat
        return vloerCoord = 970;
    }
     
    public double getPosX() {
        return posX;
    }
     
    public void moveCamera() {
        posX -= 1.48;
        for (Rectangle r : bodemLijst) {
            r.setX(r.getX()-1.48);
        }
        
    }
    
    public void resetCamera() {
        
        for (Rectangle r : bodemLijst) {
            r.setX(r.getX()-posX);
        }
        posX = 0;
    
    }
    
    
    
    

    
    public void determinePosition(Karakter model) {
        double pos = model.getPosX();
        for (Rectangle r : bodemLijst) {
            double xEind = r.getX() + r.getWidth();
            if (xEind > pos && pos > r.getX() ) {
                currentRect = r;
                int index;
                index = bodemLijst.indexOf(r);
                if ((index-1)>=0) leftRect = bodemLijst.get(index-1);
                else leftRect = bodemDeel99;
                if ((index+1) < bodemLijst.size()) rightRect = bodemLijst.get(index+1);
                else rightRect = bodemDeel0;
            }
            if (rightRect != null) rightWall = rightRect.getX();
            if (leftRect != null) {
                leftWall = leftRect.getX() + leftRect.getWidth()+1.5;
            }
        }
    }
    
   
    
    
    public boolean collidesWith(Karakter model) {
        
        double rightX = model.getPosX() + model.getCharWidth();
        double leftX = model.getPosX();
        //double upY = model.getPosY();
        double downY = model.getPosY() + model.getCharHeight();
        
        determinePosition(model);               
        if (model.getVelocityX() < 0) {
            return (leftX <= leftWall && downY > leftRect.getY());
        }
        if (model.getVelocityX() > 0 ) {
            return (rightX >= rightWall && downY >rightRect.getY());
        }        
        return false;     
    }
    
    
    
}

