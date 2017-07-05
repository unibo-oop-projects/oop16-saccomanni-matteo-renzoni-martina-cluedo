package model.board;

import java.util.Map;
import java.util.Set;
import utilities.enumerations.RoomCard;

/**
 * This class implements the Board interface. This class is immutable and a
 * BoardImpl object be generated using a BoardBuilder.
 */
public final class BoardImpl implements Board {

    private final int heigth;
    private final int width;
    private final Map<RoomCard, Set<Cell>> rooms;
    private final Map<Position, Cell> board;

    // package level access (visibility)
    BoardImpl(final int heigth, final int width, final Map<RoomCard, Set<Cell>> rooms,
            final Map<Position, Cell> board) {
        this.heigth = heigth;
        this.width = width;
        this.rooms = rooms;
        this.board = board;
    }
}