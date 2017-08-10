package application;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;

/**
 * Background music class, extends the abstract class Play Music. To play music
 * in loop.
 *
 */
public class BackgroundMusic extends PlayMusic {

    class BackGroundMusic extends Thread {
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

    @Override
    public void play(final String fileName) {
        if (!isMute()) {
            setBackgroundMusic(new BackGroundMusic(fileName));
            getBackgroundMusic().start();
        }
    }

}
