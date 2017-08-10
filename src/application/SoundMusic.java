package application;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 * Sound Music class, extends the abstract class Play Music. To play sounds only
 * once.
 *
 */
public class SoundMusic extends PlayMusic {


    @Override
    public void play(final String fileName) {
        if (!isMute()) {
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
        }
    }
}
