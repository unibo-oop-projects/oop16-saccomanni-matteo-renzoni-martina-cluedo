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
    *  Dice icon.
    */
    DICE("dice"),
    /**
     * Dialog icon.
     */
    DIALOG("dialog");

    private final String name;

    void Icon(final String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return this.name;
    }
    /**
     * to take the icons path.
     * @return path
     *          the path of the icon.
     */
    public String getPath() {
        String path = "/icons/" + this.name.replace('.', ' ') + ".png";
        path = path.replaceAll(" ", "");
        return path;
    }
    /** 
     * to take the background accociate to the type of icon and dialog.
     * @return path
     *          the path of the background.
     */
    public String getBackgound() {
        String path = "/icons/" + this.name.replace('.', ' ') + "Background.png";
        path = path.replaceAll(" ", "");
        return path;
    }

}