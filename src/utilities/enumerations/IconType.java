package utilities.enumerations;

/**
 * Enumeration of the icons.
 */
public enum IconType {
    /**
     * Info icon.
     */
    INFO("info"),

    /**
     * Error icon.
     */
    ERROR("error"),

    /**
     * Yes icon.
     */
    YES("yes"),

    /**
     * Game Over icon.
     */
    GAMEOVER("game over"),

    /**
     * Winner icon.
     */
    WINNER("winner");

    private final String name;

    IconType(final String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name;
    }

    /**
     * Returns the icon image path.
     * 
     * @return the icon image path
     */
    public String getIconPath() {
        final String path = "/icons/" + this.name.replace('.', ' ') + ".png";
        return path.replaceAll(" ", "");
    }

    /**
     * Returns the background image of the dialog associated to the icon.
     * 
     * @return the background image path
     */
    public String getBackgound() {
        final String path = "/icons/" + this.name.replace('.', ' ') + "Background.png";
        return path.replaceAll(" ", "");
    }
};