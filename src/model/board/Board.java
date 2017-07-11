package model.board;

import java.io.Serializable;
import java.util.Optional;
import java.util.Set;

import utilities.enumerations.Room;

/**
 * This is the interface of the game board. A board is composed of rooms, and
 * both are a set of cells. This interface offers different methods to access
 * the various fields of the class.
 */
public interface Board extends Serializable {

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

    /**
     * Returns a list of reachable rooms with the specified number of steps from
     * the start position.
     * 
     * @param start
     *            the start position
     * @param steps
     *            number of steps allowed to reach the destination room
     * @return the list of reachable rooms from current position
     */
    Set<Room> getReachableRooms(Cell start, int steps);

    /**
     * Returns the cell closest to the desired room that the player can reach.
     * 
     * @param room
     *            the room to get close
     * @param start
     *            the start position
     * @param steps
     *            number of steps allowed
     * @return the cell closest to the desired room that the player can reach
     */
    Optional<Cell> getNearestCell(Room room, Cell start, int steps);
}