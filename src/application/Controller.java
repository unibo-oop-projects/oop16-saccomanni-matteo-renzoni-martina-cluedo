package application;

import java.io.IOException;
import java.util.Optional;
//import utilities.UserLogin;
//import utilities.enumeration.AudioTrack;
//import utilities.enumeration.Turn;
//import model.Model;
//import model.ModelImpl;
//import view.View;
//import view.ViewImpl;

/**
 * Class Controller.
 * This class use Singleton pattern.
 *
 */
public final class Controller {

    private static final Controller SINGLETON = new Controller();
    private boolean control;
    private final BackgroundMusic playSong;
    //private static final String DOOR = "./res/door.wav";      servirà per i suoni del gioco
    

    
    /**
     * Constructor.
     */
    private Controller() {
        this.playSong = new BackgroundMusic();

    }


    /**
     * Method that return an instance of Controller.
     * @return instance of Controller.
     */
    public static Controller getController() {
        return SINGLETON;
    }


    public void rollDice() {   
    }
    
    
    public void quit() {
    }

    
    public void restart() {
       
    }

    public void resume() {
       
    }

    public void play() {
       
    }


    public void giveUp() {
        
    }


    public void startMusic() {
       
    }

    public void stopMusic() {
        
    }


    public void setVolume() {
        
    }


    public void gameFinished(){
        
    }

    
    public void changeMusic() {
        
    }


    /**
     * Start the view.
     */
    public void start() {
        /*this.control = true;
        this.view.start();*/
    }


}
