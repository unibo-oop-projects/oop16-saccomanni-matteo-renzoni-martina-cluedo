package application;

import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 * Abstract Class that manage the volume of the music.
 */
public final class PlayMusic {
    private static final float MAX = 30;
    private static final float MIN = 0;
    private static final float DEFAULT = 8;
    private static final float MUTE = -5;
    private boolean mute;
    private BackGroundMusic backgroundMusic;
    private static final PlayMusic SINGLETON = new PlayMusic();

    /**
     * Constructor.
     */
    private PlayMusic() {
        mute = false;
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
        if (!mute) {

            if (!loopBool)
                (new Thread() {
                    public void run() {
                        AudioInputStream is;
                        try {
                            is = AudioSystem.getAudioInputStream(new File(fileName));
                            final Clip clip = AudioSystem.getClip();
                            clip.open(is);
                            clip.start();

                        } catch (Exception e) {
                            // TODO Auto-generated catch block
                            e.printStackTrace();
                        }
                    }
                }).start();
            else {

                backgroundMusic = new BackGroundMusic(fileName);
                backgroundMusic.start();
            }
        }
    }

    public void changeMute() {
        this.mute = !this.mute;

        backgroundMusic.mute(this.mute);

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

    private class BackGroundMusic extends Thread {
        AudioInputStream is = null;
        Clip clip = null;

        BackGroundMusic(String fileName) {
            try {
                is = AudioSystem.getAudioInputStream(new File(fileName));
                clip = AudioSystem.getClip();
                clip.open(is);
                clip.loop(Clip.LOOP_CONTINUOUSLY);

            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        }

        public void mute(boolean mute) {
            if (mute) {
                clip.stop();
            } else {
                clip.start();
            }
        }

        public void run() {
            try {

                clip.start();
            } catch (Exception e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }

        }

    }
}
