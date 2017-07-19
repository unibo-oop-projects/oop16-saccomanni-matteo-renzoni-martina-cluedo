package model.board;

import com.google.common.base.Optional;

import utilities.enumerations.CellType;
import utilities.enumerations.RoomCard;

/**
 * The implementation of the interface Cell.
 */
public class SimpleCell implements Cell {

    private static final long serialVersionUID = 8633241883126089505L;
    private final Position coords;
    private final Optional<RoomCard> room;
    private boolean occupaied;

    /**
     * Creates an instance of SimpleCell.
     * 
     * @param coords
     *            the coordinates of the cell
     * @param room
     *            the room the cell belongs to
     */
    public SimpleCell(final Position coords, final Optional<RoomCard> room) {
        this.coords = coords;
        this.room = room;
        this.occupaied = false;
    }

    @Override
    public Position getPosition() {
        return this.coords;
    }

    @Override
    public Optional<RoomCard> getRoom() {
        return this.room;
    }

    @Override
    public boolean isOccupied() {
        return this.occupaied;
    }

    @Override
    public CellType getType() {
        return CellType.SIMPLE;
    }

    @Override
    public void setOccupied() {
        this.occupaied = true;
    }

    @Override
    public void setFree() {
        this.occupaied = false;
    }
}