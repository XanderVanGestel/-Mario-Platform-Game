/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package be.iiw.inf_game.model;

/**
 *
 * @author vange
 */

public class Vlag extends Karakter{
    private int vlagHoogte;
    
    public Vlag(int BEGINX, Bodem bodem) {
        super(BEGINX, 0,0, bodem);
        startY(BEGINX);
    }
        
    public int getVlagHoogte(){
        return vlagHoogte;
    }
    
    public void setVlagHoogte(int vlaghoogte){
        this.vlagHoogte = vlaghoogte;
    }
    
    @Override
    public void tick(){
        
    }
    
    public void cameraMove() {
        double newPos = getBodem().getPosX();
        setPosX(getBeginX()+newPos);
    }
    
    public void resetCameraMove() {
        cameraMove();
    }
}
