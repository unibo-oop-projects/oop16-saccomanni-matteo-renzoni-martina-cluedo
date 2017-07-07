package utilities.enumerations;

import java.util.Arrays;
import java.util.List;

/**
 * Enumeration of the rooms.
 */
public enum Room {

    /**
     * Study.
     */
    STUDY("Study"),

    /**
     * Kitchen.
     */
    KITCHEN("Kitchen"),

    /**
     * Hall.
     */
    HALL("Hall"),

    /**
     * Greenhouse.
     */
    GREENHOUSE("Greenhouse"),

    /**
     * Lounge.
     */
    LOUNGE("Lounge"),

    /**
     * Ballroom.
     */
    BALLROOM("Ballroom"),

    /**
     * Dining room.
     */
    DINING_ROOM("Dining Room"),

    /**
     * Library.
     */
    LIBRARY("Library"),

    /**
     * Billiard room.
     */
    BILLIARD_ROOM("Billiard Room"),

    /**
     * Hallway.
     */
    HALLWAY("Hallway");

    private final String name;

    Room(final String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name;
    }

    /**
     * Returns all the room.
     * 
     * @return a list of the room.
     */
    public static List<Room> getRooms() {
        return Arrays.asList(Room.values());
    }
}
