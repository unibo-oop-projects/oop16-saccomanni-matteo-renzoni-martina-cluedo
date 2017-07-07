package model.board;

import utilities.enumerations.CellType;

/**
 * Cell containing a door.
 */
public class DoorCell extends CellDecorator {

    private final Position destination;

    /**
     * Creates a DoorCell.
     * 
     * @param destination
     *            where the door leads
     * @param decorated
     *            the simple cell to be decorated
     */
    protected DoorCell(final Position destination, final Cell decorated) {
        super(decorated);
        this.destination = destination;
    }

    @Override
    public CellType getType() {
        return CellType.DOOR;
    }

    /**
     * Returns where the door leads.
     * 
     * @return where the door leads
     */
    public Position getDestination() {
        return this.destination;
    }
}