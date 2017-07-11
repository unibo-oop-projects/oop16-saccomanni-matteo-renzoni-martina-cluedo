package model.board;

import java.io.Serializable;

/**
 * This class represents a position in the form of X-Y coordinates.
 */
public class Position implements Serializable {

    private static final long serialVersionUID = -4037504735369247635L;
    private final int x;
    private final int y;

    /**
     * Creates an instance of Position.
     * 
     * @param x
     *            X coordinate
     * @param y
     *            Y coordinate
     */
    public Position(final int x, final int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Returns the coordinate X.
     * 
     * @return the coordinate X
     */
    public int getX() {
        return this.x;
    }

    /**
     * Returns the coordinate Y.
     * 
     * @return the coordinate Y
     */
    public int getY() {
        return y;
    }
}