package model.board;

import utilities.enumerations.CellType;
import utilities.enumerations.RoomCard;

/**
 * This interface represents a cell of the game board.
 */
public interface Cell {

    /**
     * Returns the coordinates of the cell.
     * 
     * @return the coordinates of the cell
     */
    Position getPosition();

    /**
     * Returns the room the cell belongs to.
     * 
     * @return the room the cell belongs to
     */
    RoomCard getRoom();

    /**
     * Returns the type of the cell.
     * 
     * @return the type of the cell
     */
    CellType getType();

    /**
     * Returns true if the cell is occupied by a player, false otherwise.
     * 
     * @return true if the cell is occupied by a player
     */
    boolean isOccupied();

    /**
     * Sets the cell occupied.
     */
    void setOccupied();

    /**
     * Sets the cell free.
     */
    void setFree();
}