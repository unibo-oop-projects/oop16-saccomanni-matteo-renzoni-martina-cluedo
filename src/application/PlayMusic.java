package application;

import application.BackgroundMusic.BackGroundMusic;

/**
 * Abstract Class that manage the volume of the music.
 */
public abstract class PlayMusic {
    private static boolean mute; //DI DEFAULT E' FALSE??
    private static BackGroundMusic backgroundMusic;
    /**
     * Constant for mute volume.
     */
    public static final float VOLUME_REDUCE = -18f;


    /**
     * Set mute if there's volume, set volume if it's mute.
     */
    public static void changeMute() {
        mute = !mute;
        getBackgroundMusic().mute(mute);
    }

    /**
     * Getter for backgroundMusic.
     * 
     * @return backgroundMusic
     */
    public static BackGroundMusic getBackgroundMusic() {
        return backgroundMusic;
    }

    /**
     * Setter for backgroundMusic.
     * 
     * @param backgroundMusic
     *            set the backgroundMusic.
     */
    public void setBackgroundMusic(final BackGroundMusic backgroundMusic) {
        PlayMusic.backgroundMusic = backgroundMusic;
    }

    /**
     * Returns if the music is activated or not.
     * 
     * @return true if it's muted, false otherwise
     */
    public static boolean isMute() {
        return mute;
    }

    /**
     * abstract method implemented in BackgroundMusic and SoundMusic which are
     * different.
     * 
     * @param fileName
     *            path of the soung or sound.
     */
    protected abstract void play(String fileName);
}