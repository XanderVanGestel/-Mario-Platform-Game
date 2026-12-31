        /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package be.iiw.inf_game.model;


import javafx.scene.shape.Rectangle;

/**
 *
 * @author theo
 */
abstract public class Karakter {
    
    private double posX;
    private double posY;
    private final double BEGINX;
    private double BEGINY;
    private double velocityX;
    private double velocityY;
    private Bodem bodem;
    private double charHeight;
    private double charWidth;
    private int aantalLevens;
    
    private static boolean vlagGeraakt;
    private boolean interact;
    private static boolean cameraMoving;


    


    public Karakter(int BEGINX, double velocityX, double velocityY, Bodem bodem) {
        this.charHeight = 0;
        this.BEGINX = BEGINX;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.bodem = bodem;
        posX = this.BEGINX;
        vlagGeraakt = false;
        interact = false;
    } 
    
    // getters
    public double getPosX() {
        return posX;
    }
    public double getPosY() {
        return posY;
    }
    public double getBeginX(){
        return BEGINX;
    }
    public double getBeginY() {
        return BEGINY;
    }
    public double getVelocityX() {
        return velocityX;
    }
    public double getVelocityY() {
        return velocityY;
    }
    public Bodem getBodem() {
        return bodem;
    }
    public double getCharHeight() {
        return charHeight;
    }
    public double getCharWidth() {
        return charWidth;
    }
    public double getVloerCoord(double posX) {
        return bodem.getVloerCoord(posX)-charHeight;
    }
    public boolean getCameraMoving() {
        return cameraMoving;
    }
    public boolean getVlagGeraakt(){
        return vlagGeraakt;
    }

    
    // Setters
    public void setPosX(double posX) {
        this.posX = posX;
    }
    public void setPosY(double posX) {
        this.posY = posX;
    }
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
    public void setVelocityY(double velocityY) {
        this.velocityY = velocityY;
    }
    public void setBeginY(double BEGINY) {
        this.BEGINY = BEGINY;
    }
    public void setBodem(Bodem bodem) { //nodig indien level 2 en verder
        this.bodem = bodem;
    }
    public void setCharHeight(double charHeight) {
        this.charHeight = charHeight;
    }
    public void setCharWidth(double charWidth) {
        this.charWidth = charWidth;
    }
    public void setCameraMoving(boolean cameraMoving) {
        this.cameraMoving = cameraMoving;
    }
    
    public void resetPosition(){
        posX = BEGINX;
        BEGINY = getVloerCoord(BEGINX);
        posY = BEGINY;
        velocityX = 0;
        velocityY = 0;
        setCameraMoving(false);
    }
    public void resetPosition(int posX, int posY) { 
        // posX, posY zijn altijd double, maar hier wordt enkel int
        // geaccepteerd als input aangezien dit eenvoudiger is 
        // (positie 234.93 pixels is zinloos)
        this.posX = posX;
        if (posY < getVloerCoord(posX)) this.posY = posY;
        else this.posY = getVloerCoord(posX);
        velocityX = 0;
        velocityY = 0;
    }
    
    public void startY(double BEGINX) {
	setBeginY(getVloerCoord(BEGINX));
	setPosY(getBeginY());
}
   /** 
    * Functie om horizontaal te bewegen.
    * Heel simpel, dient als frame voor specifiekere
    * beweging per ervende klasse
    */
   public void beweegX() {
       posX += getVelocityX();
       }
   
   /**
    * Verticaal bewegen aka springen
    * Zwaartekracht e.d wordt in child geïmplementeerd
    */
   public void beweegY() {
       posY += getVelocityY();
   }
   
   public boolean getInteract(){
       return interact;
   }
   public boolean isVlagGeraakt(){
       return vlagGeraakt;
   }
   /**
    * BeweegKarakter (timertask) heeft tick functie nodig
    * elke ervende klasse heeft @Override tick()
    * 
     * @param view 
    */

   
   abstract public void tick();
   
   abstract public void cameraMove();
   
   abstract public void resetCameraMove();

    public boolean interact(Karakter... karakter){
        
       //Coordinaten voor hitbox van oproepend karakter (this puur voor duidelijkheid)
        double spelerPosX = this.getPosX(); 
        double spelerPosY = this.getPosY();
        double spelerWidth = this.getCharWidth();
        double spelerHeight = this.getCharHeight();

        boolean interact = false;

        Rectangle hitboxSpeler = new Rectangle(spelerPosX , spelerPosY , spelerWidth , spelerHeight);
        
        for (Karakter k : karakter) {
            double karakterPosX = k.getPosX();
            double karakterPosY = k.getPosY();
            double karakterWidth = k.getCharWidth();
            double karakterHeight = k.getCharHeight();
            Rectangle hitboxKarakter = new Rectangle(karakterPosX, karakterPosY , karakterWidth , karakterHeight);
            
            interact = hitboxSpeler.getBoundsInLocal().intersects(hitboxKarakter.getBoundsInLocal()); // rect aanpassen naar 
            if (interact == true ){
                if (k instanceof Vlag){
                    vlagGeraakt = true;
                    
                }
                else return true;
            }
        }
        return false;
    }
    
}
   

