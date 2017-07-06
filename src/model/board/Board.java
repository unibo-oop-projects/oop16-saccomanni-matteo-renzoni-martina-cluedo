package model.board;

import java.util.Optional;

import utilities.enumerations.Room;

/**
 * This is the interface of the game board. A board is composed of rooms, and
 * both are a set of cells. This interface offers different methods to access
 * the various fields of the class.
 */
public interface Board {

    /**
     * Returns the height of the board.
     * 
     * @return the height of the board
     */
    int getHeight();

    /**
     * Returns the width of the board.
     * 
     * @return the width of the board
     */
    int getWidth();

    /**
     * Returns (if available) an empty tile in the specified room.
     * 
     * @param room
     *            the room
     * @return an empty tile in the specified rooms
     */
    Optional<Cell> getEmptyRoomTile(Room room);

}