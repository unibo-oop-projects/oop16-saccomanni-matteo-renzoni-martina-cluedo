package application;


/**
 * Class Controller.
 * This class use Singleton pattern.
 *
 */
public final class Controller implements ViewObserver {
    private static final Controller SINGLETON = new Controller();
    
    /**
     * Constructor.
     */
    private Controller() {
        
    }
    
    /**
     * Method that return the only one instance of Controller.
     * @return instance of Controller.
     */
    public static Controller getController() {
        return SINGLETON;
    }

    @Override
    public void rollDice() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void chooseRoom() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void quit() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void endTurn() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void accuse() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void guess() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void saveNotes() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void startMusic() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void stopMusic() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void setVolume(final float volume) {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void gameFinished() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void start() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void resume() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void giveUp() {
        // TODO Auto-generated method stub
        
    }
   

}
