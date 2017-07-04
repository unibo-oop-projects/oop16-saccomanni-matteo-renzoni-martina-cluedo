package model.board;

import java.util.Map;
import java.util.Set;

import utilities.enumerations.RoomCard;

/**
 * This class implements a separated strategy for a step-by-step creation of a
 * Board object.
 */
public class BoardBuilder {

    private int height;
    private int width;
    private Map<RoomCard, Set<Cell>> rooms;
    private Map<Position, Cell> board;

    /**
     * Sets the height of the board.
     * 
     * @param height
     *            the height of the board
     * @return itself
     */
    public BoardBuilder setHeigth(final int height) {
        this.height = height;
        return this;
    }

    /**
     * Sets the width of the board.
     * 
     * @param width
     *            the width of the board.
     * @return itself
     */
    public BoardBuilder setWidth(final int width) {
        this.width = width;
        return this;
    }

    /**
     * Adds a room to the board.
     * 
     * @param room
     *            the room to add
     * @param cells
     *            the cells that form this room
     */
    public void addRoom(final RoomCard room, final Set<Integer> cells) {

    }

    /**
     * Adds a door (connects two cells that belongs to different rooms).
     * 
     * @param insideCell
     *            cell after the door
     * @param outsideCell
     *            cell before the door
     */
    public void addDoor(final int insideCell, final int outsideCell) {

    }

    /**
     * Adds a trap-door (a link that teleport a player from one cell to another).
     * 
     * @param startCell
     *            starting trap-door
     * @param destinationCell
     *            destination trap-door
     */
    public void addTrapDoor(final int startCell, final int destinationCell) {

    }

    /**
     * Builds the BoardImpl object.
     * 
     * @return the new instance of BoardImpl already initialized.
     */
    public BoardImpl build() {
        return null;
    }
}
