package utilities.enumerations;

/**
 * Enumeration of the rooms.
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
    WINNER("winner"),
    /**
     * Dialog icon.
     */
    DIALOG("dialog");

    private final String name;

    IconType(final String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name;
    }

    /**
     * to take the icons path.
     * 
     * @return path the path of the icon.
     */
    public String getPath() {
        String path = "/icons/" + this.name.replace('.', ' ') + ".png";
        path = path.replaceAll(" ", "");
        return path;
    }

    /**
     * to take the background accociate to the type of icon and dialog.
     * 
     * @return path the path of the background.
     */
    public String getBackgound() {
        String path = "/icons/" + this.name.replace('.', ' ') + "Background.png";
        path = path.replaceAll(" ", "");
        return path;
    }

};