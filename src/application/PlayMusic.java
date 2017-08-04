package application;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

/**
 * Abstract Class that manage the volume of the music.
 */
public final class PlayMusic {
    private boolean mute;
    private BackGroundMusic backgroundMusic;
    private static final PlayMusic SINGLETON = new PlayMusic();
    private static final float VOLUME_REDUCE = -18f;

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
            if (!loopBool) {
                (new Thread() {
                    public void run() {
                        AudioInputStream is;
                        try {
                            is = AudioSystem.getAudioInputStream(PlayMusic.class.getResource(fileName));
                            final Clip clip = AudioSystem.getClip();
                            clip.open(is);
                            clip.start();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }).start();
            } else {
                backgroundMusic = new BackGroundMusic(fileName);
                backgroundMusic.start();
            }
        }
    }

    /**
     * Set mute if there's volume, set volume if it's mute.
     */
    public void changeMute() {
        this.mute = !this.mute;
        backgroundMusic.mute(this.mute);
    }

    /**
     * Returns if the music is activated or not.
     * 
     * @return true if it's muted, false otherwise
     */
    public boolean isMute() {
        return this.mute;
    }

    private class BackGroundMusic extends Thread {
        private AudioInputStream is;
        private Clip clip;

        BackGroundMusic(final String fileName) {
            try {
                is = AudioSystem.getAudioInputStream(PlayMusic.class.getResource(fileName));
                clip = AudioSystem.getClip();
                clip.open(is);
                final FloatControl volume = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                volume.setValue(VOLUME_REDUCE);
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public void mute(final boolean mute) {
            if (mute) {
                clip.stop();
            } else {
                clip.loop(Clip.LOOP_CONTINUOUSLY);
            }
        }

        public void run() {
            try {
                clip.start();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}