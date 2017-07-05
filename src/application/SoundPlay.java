package application;

/**
 * Manage the sounds over the background music.
 * 
 */
public class SoundPlay extends AbstractMusic implements Runnable {


    /**
     * Constructor.
     */
    public SoundPlay() {

    }


    @Override
/*When an object implementing interface Runnable is used to create a thread, starting the 
 * thread causes the object's run method to be called in that separately executing thread.
 * The general contract of the method run is that it may take any action whatsoever.*/
    public void run() {
        
    }

    @Override
    public void stop() {
      
    }

    @Override
    public float getCurrent() {
        return 0;
        
    }

    @Override
    public void setVolume(final float volume) {
        
    }

    /** Start the clip.
     * @param path
     *          the path of clip to open
     * @param volume
     *          the current volume of music
     */
    public synchronized void start(final String path, final float volume) {
        
    }

}
