package application;

/**
 * Abstract Class that manage the volume of the music.
 */
public abstract class AbstractMusic {
    private static final float MAX = 30;
    private static final float MIN = 0;
    private static final float DEFAULT = 8;
    private static final float MUTE = -5;

    /**
     * Stop music.
     */
    public abstract void stop();

    /**
     * Min volume of the background music.
     * @return min volume
     */
    public float getMinimum() {
        return MIN;
    }

    /**
     * Max volume of the background music.
     * @return max volume
     */
    public float getMaximum() {
        return MAX;
    }

    /**
     * Current volume.
     * @return current volume
     */
    public abstract float getCurrent();

    /**
     * Default volume of music.
     * @return default volume
     */
    public float getDefault() {
        return DEFAULT;
    }

    /**
     * Mute volume of music.
     * @return mute volume
     */
    public float getMute() {
        return MUTE;
    }

    /**
     * Sets the volume of music.
     * @param volume
     *          the volume to set
     */
    public abstract void setVolume(float volume);
}
