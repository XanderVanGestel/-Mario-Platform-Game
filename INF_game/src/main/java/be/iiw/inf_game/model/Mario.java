/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package be.iiw.inf_game.model;


import be.iiw.inf_game.MarioViewFXMLController;

/**
 *
 * @author thibo
 */
public class Mario extends Karakter {
    
    private boolean keyPressedRight;
    private boolean keyPressedLeft;
    private boolean keyPressedUp;
    private int aantalLevens;
    
    private MarioViewFXMLController controller;

    
    public Mario( MarioViewFXMLController controller, int BEGINX,Bodem bodem , int aantalLevens) {
        super(BEGINX,0,0,bodem);
        startY(BEGINX);
        this.aantalLevens = aantalLevens;
        this.controller = controller;

    }

    public boolean isKeyPressedRight() {
        return keyPressedRight;
    }
    public boolean isKeyPressedLeft() {
        return keyPressedLeft;
    }
    public boolean isKeyPressedUp() {
        return keyPressedUp;
    }
    public void setKeyPressedRight(boolean keyPressedRight) {
        this.keyPressedRight = keyPressedRight;
    }
    public void setKeyPressedLeft(boolean keyPressedLeft) {
        this.keyPressedLeft = keyPressedLeft;
    }
    public void setKeyPressedUp(boolean keyPressedUp) {
        this.keyPressedUp = keyPressedUp;
    }
    
    public int getAantalLevens(){
        return aantalLevens;
    }
    public void aantalLevensMin(){
        aantalLevens--;
    }
    
    
    public void cameraMove() {
        setPosX(getPosX()-1.5);
    }
    
    public void resetCameraMove() {
        
    }
    
    @Override
    public void beweegX() {
        if (isKeyPressedLeft() || isKeyPressedRight()){
            super.beweegX();

        }
        else{
            super.beweegX();
            double vx = getVelocityX();
            if (vx > 0) setVelocityX(vx-0.2);
            if (vx < 0) setVelocityX(vx+0.2);
            if ((double)Math.abs(vx) < 0.02) {
                setVelocityX(0);
                setCameraMoving(false);
            }
        }
        
    }
    
    @Override
    public void beweegY() {
        super.beweegY();
        if (getVelocityY() <= 0) setVelocityY(getVelocityY() +0.05);
        else if (getVelocityY()> 0) setVelocityY(getVelocityY()+0.02);
        double vloer = getVloerCoord(getPosX());
        if (getPosY() >= vloer) {
           setVelocityY(0);
           setPosY(vloer);
       }  
    }
    

       

    
    
    

    @Override
    public void tick() {
            
            double vx = getVelocityX();
            double vy = getVelocityY();
            //beweegCamera();
            boolean intersect = getBodem().collidesWith(this);
            if (getPosX() > 700 && isKeyPressedRight() && !intersect) {
            setVelocityX(0.02);
            setCameraMoving(true);
            getBodem().moveCamera();
            }
           
            if (getVloerCoord(getPosX()) > getPosY() || vy != 0) beweegY();
            if (!intersect && vx != 0) beweegX();
    }
    

    
}
