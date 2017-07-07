package model.board;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import utilities.enumerations.CellType;
import utilities.enumerations.Room;

/**
 * This class implements the Board interface. This class is immutable and a
 * BoardImpl object be generated using a BoardBuilder.
 */
public final class BoardImpl implements Board {

    private final int height;
    private final int width;
    private final Map<Room, Set<Cell>> rooms;
    private final Map<Position, Cell> board;

    // package level access (visibility)
    BoardImpl(final int height, final int width, final Map<Room, Set<Cell>> rooms, final Map<Position, Cell> board) {
        this.height = height;
        this.width = width;
        this.rooms = rooms;
        this.board = board;
    }

    @Override
    public int getHeight() {
        return this.height;
    }

    @Override
    public int getWidth() {
        return this.width;
    }

    @Override
    public Optional<Cell> getEmptyRoomTile(final Room room) {
        final List<Cell> cells = rooms.get(room).stream()
                .filter(t -> (t.getType() == CellType.SIMPLE && !t.isOccupied())).collect(Collectors.toList());
        if (!cells.isEmpty()) {
            Collections.shuffle(cells);
            return Optional.of(cells.get(0));
        } else {
            return Optional.empty();
        }
    }
}