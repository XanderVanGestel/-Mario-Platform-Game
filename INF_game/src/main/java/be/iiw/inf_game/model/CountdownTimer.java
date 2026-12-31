/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package be.iiw.inf_game.model;

import be.iiw.inf_game.MarioViewFXMLController;
import java.util.Timer;
import java.util.TimerTask;

/**
 *
 * @author vange
 */
public class CountdownTimer extends TimerTask {
    private final Timer timer;
    private int timeLeft;    
    private Mario modelMario;
    private Vlag modelVlag;
    private int score;
    private final MarioViewFXMLController controller;
    
    public CountdownTimer(MarioViewFXMLController controller,int time) {
    timer = new Timer(true);
    timeLeft = time;
    this.controller = controller;
    controller.setCountdown(""+timeLeft);
    }
    
    public int getTimeLeft(){
        return timeLeft;
    }

    public void graphicalUpdate(int timeLeft) {
        if (timeLeft > 0) controller.setCountdown(""+timeLeft);
        else controller.setCountdown("GAME OVER TIME'S UP!");
    }
    
    public void score(){
        if (modelMario.getPosX() == modelVlag.getPosX()){
            score = timeLeft;
        }
        else score = 0;
    }
    
    public String scoreToString(){
        return ""+ score ; 
    }

    @Override
    public void run() {
        graphicalUpdate(timeLeft);
        if (timeLeft > 0) {
            timeLeft--;
            return;
        }
        else if (score != 0){
            timer.cancel();
        }
        timer.cancel();
    }
}
