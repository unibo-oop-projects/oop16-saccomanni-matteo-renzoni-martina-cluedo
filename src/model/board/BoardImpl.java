package model.board;

import java.util.Map;
import java.util.Set;
import utilities.enumerations.RoomCard;

/**
 * This class represents the game board. A board is composed of rooms, and both
 * are a set of cells.
 */
public final class BoardImpl implements Board {

    private final Map<RoomCard, Set<Cell>> rooms;
    private final Map<Position, Cell> board;

    //package level access (visibility)
    BoardImpl(final Map<RoomCard, Set<Cell>> rooms, final Map<Position, Cell> board) {
        this.rooms = rooms;
        this.board = board;
    }

    /**
     * Creates an immutable instance of BoardImpl. It uses Builder template.
     */
    public static class Builder {

        private Map<RoomCard, Set<Cell>> rooms;
        private Map<Position, Cell> board;

        /**
         * Builds the BoardImpl object.
         * 
         * @return the new instance of BoardImpl already initialized.
         */
        public BoardImpl build() {
            return null;
        }
    }
}