package model.board;

import utilities.enumerations.CellType;

/**
 * Cell containing a trap-door.
 */
public class TrapDoorCell extends CellDecorator {

    private static final long serialVersionUID = -4904068235258806258L;
    private final Cell destination;

    /**
     * Creates a TrapDoorCell.
     * 
     * @param destination
     *            where the trap-door leads
     * @param decorated
     *            the simple cell to be decorated
     */
    protected TrapDoorCell(final Cell destination, final Cell decorated) {
        super(decorated);
        this.destination = destination;
    }

    @Override
    public CellType getType() {
        return CellType.TRAP_DOOR;
    }

    /**
     * Returns where the trap-door leads.
     * 
     * @return where the trap-door leads
     */
    public Cell getDestination() {
        return this.destination;
    }
}
