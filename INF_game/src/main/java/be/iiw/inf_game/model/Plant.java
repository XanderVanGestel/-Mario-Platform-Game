
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package be.iiw.inf_game.model;

/**
 *
 * @author thibo
 */
public class Plant extends Karakter {
    private final double speed;
    private final double eindY;
    private final double startY;
    private final CountdownTimer timer;
    
    private int beginTime;
    private boolean magBewegen;
    private int tijd1;
     
    
        
    public Plant(int BEGINX, Bodem bodem , double speed  , CountdownTimer timer) {
        super(BEGINX, 0,0, bodem);
        setCharHeight(68);
        startY(BEGINX); // beginY gelijk aan vloercoord
        startY = getBeginY();
        this.speed = speed;
        setVelocityY(speed);
        eindY = startY - getCharHeight();
        this.timer = timer;
        setMagBewegen(true);
    }
    
    public boolean magBewegen(){
        return magBewegen;
    }
    public int getBeginTime(){
        if (magBewegen()){
            tijd1 = timer.getTimeLeft();
            setMagBewegen(false);
        }
        else if (tijd1-timer.getTimeLeft() >= 4) {
            magBewegen = true;
        }
        return tijd1;
    }
    
    public void definieerBeginTime(){
        beginTime = timer.getTimeLeft();
    }
    
    public void setBeginTime(int getal){
        beginTime = getal;
    }
    public void setMagBewegen(boolean waarde){
        magBewegen = waarde;
    }
    
    public void setDirection(){
        if (getPosY() >= startY && getVelocityY()>=0){
            setVelocityY(0);
            int tijd1 = getBeginTime(); // mag maar 1 keer gebeuren
            int tijd2 = timer.getTimeLeft(); // verandert elke tick
            int verschilTijd = tijd1 - tijd2 ;
            if (verschilTijd == 3){
                setVelocityY(-speed);
                setMagBewegen(true);
            }
        }
        else if (getPosY() <= eindY && getVelocityY()<=0){
            setVelocityY(0);
            int tijd1 = getBeginTime(); // mag maar 1 keer gebeuren
            int tijd2 = timer.getTimeLeft(); // verandert elke tick
            int verschilTijd = tijd1 - tijd2 ;
            if (verschilTijd == 3){
                setVelocityY(+speed);
                setMagBewegen(true);
            }
        }       
    }
    
    @Override
    public void tick(){       
        beweegY();
        setDirection();
    }
 
    public void cameraMove() {
        //setPosX(getPosX()-1.5);
        double newPos = getBodem().getPosX();
        setPosX(getBeginX()+newPos);
    }
    
    public void resetCameraMove() {
        cameraMove();
    }
}