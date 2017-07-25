package application;

import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

import sun.audio.AudioPlayer;
import sun.audio.AudioStream;

/**
 * Abstract Class that manage the volume of the music.
 */
public final class PlayMusic {
    private static final float MAX = 30;
    private static final float MIN = 0;
    private static final float DEFAULT = 8;
    private static final float MUTE = -5;

    private static final PlayMusic SINGLETON = new PlayMusic();

    /**
     * Constructor.
     */
    private PlayMusic() {

    }

    /**
     * Method that return the only one instance of PlayMusic.
     * 
     * @return instance of PlayMusic.
     */
    public static PlayMusic getInstance() {
        return SINGLETON;
    }

    /**
     * Play the music or the sound using thread.
     * 
     * @param fileName
     *            name of the file to play.
     * @param loopBool
     *            boolean control if it has to play loop.
     */
    public void play(final String fileName, final boolean loopBool) {
        final AudioPlayer MGP = AudioPlayer.player;
        final AudioStream BGM;

        (new Thread() {
            public void run() {
                AudioInputStream is;
                try {
                    is = AudioSystem.getAudioInputStream(new File(fileName));
                    final Clip clip = AudioSystem.getClip();
                    clip.open(is);
                    clip.loop(Clip.LOOP_CONTINUOUSLY);
                    while (true) {
                        clip.start();
                    }
                } catch (Exception e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
        }).start();
    }

    /**
     * Stop music.
     */
    public void stop() {

    }

    /**
     * Min volume of the background music.
     * 
     * @return min volume
     */
    public float getMinimum() {
        return MIN;
    }

    /**
     * Max volume of the background music.
     * 
     * @return max volume
     */
    public float getMaximum() {
        return MAX;
    }

    /**
     * Current volume.
     * 
     * @return current volume
     */
    // public float getCurrent(){}

    /**
     * Default volume of music.
     * 
     * @return default volume
     */
    public float getDefault() {
        return DEFAULT;
    }

    /**
     * Mute volume of music.
     * 
     * @return mute volume
     */
    public float getMute() {
        return MUTE;
    }

    /**
     * Sets the volume of music.
     * 
     * @param volume
     *            the volume to set
     */
    public void setVolume(final float volume) {

    }
}
