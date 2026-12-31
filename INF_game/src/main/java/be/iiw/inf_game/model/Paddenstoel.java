/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package be.iiw.inf_game.model;

/**
 *
 * @author thibo
 */
public class Paddenstoel extends Karakter{
    // extends Karakter
        
    private double startX; 
    private double eindX;
    private final double speed;
    private boolean facingRight;
    private final double actualStartX, actualEindX;
    
    public Paddenstoel(int startPos, double eindPos,double speed, Bodem bodem) {
        super(startPos, 0,0,bodem);
        setCharHeight(40);
        startX = startPos;
        eindX = eindPos;
        actualStartX = startPos;
        actualEindX = eindPos;
        if (speed > 0){
            setPosX(startX);
            facingRight = true;
        }
        else if (speed < 0) {
            setPosX(eindX);
            facingRight = false;
        }
        this.speed = speed;
        setVelocityX(speed);
        startY(startX);

    }

    public void setDirection(){
        if (super.getCameraMoving()){

            cameraMove();
        }
        else {
            if (facingRight) setVelocityX(speed);
            else setVelocityX(-speed);
            
            if(getPosX() <= startX && !facingRight) {
                setVelocityX(speed); 
                facingRight = true;

            }
            else if (getPosX() >=  eindX && facingRight) {
                setVelocityX(-speed);
                facingRight = false;

            }
        }
        
    }
    
    
    
    @Override
    public void tick() {

        setDirection(); 
        beweegX();
        
    }
    
    @Override
    public void cameraMove() {
        double bodemPos = getBodem().getPosX();
        startX = actualStartX + bodemPos;
        eindX =  actualEindX +  bodemPos;
        if (facingRight) {
            setVelocityX(-0.75);
            if (getPosX() > eindX) {
                facingRight = false;
                setVelocityX(-2.25);
            }
        }
        else if (!facingRight) {
            setVelocityX(-1.5);
            if (getPosX() < startX) {
                facingRight = true;
                setVelocityX(-0.75);
            }
        }
    }

    @Override
    public void resetCameraMove() {
        startX = actualStartX;
        eindX = actualEindX;
        setPosX(startX);
        facingRight = true;
        setVelocityX(+speed);
    }
}
