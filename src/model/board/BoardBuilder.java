package model.board;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import utilities.enumerations.CellType;
import utilities.enumerations.Room;

/**
 * This class implements a separated strategy for a step-by-step creation of a
 * Board object.
 */
public class BoardBuilder {

    private int height;
    private int width;
    private final Map<Room, Set<Cell>> rooms;
    private final Map<Position, Cell> board;

    /**
     * Creates a new BoardBuilder.
     */
    public BoardBuilder() {
        super();
        this.rooms = new HashMap<>();
        this.board = new HashMap<>();
    }

    /**
     * Sets the width of the board.
     * 
     * @param width
     *            the width of the board.
     * @return itself
     */
    public BoardBuilder setWidth(final int width) {
        this.width = width;
        return this;
    }

    /**
     * Sets the height of the board.
     * 
     * @param height
     *            the height of the board.
     * @return itself
     */
    public BoardBuilder setHeigth(final int height) {
        this.height = height;
        return this;
    }

    /**
     * Adds a room to the board.
     * 
     * @param room
     *            the room to add
     * @param cells
     *            the cells that form this room
     */
    public void addRoom(final Room room, final Set<Integer> cells) {
        if (rooms.containsKey(room)) {
            throw new IllegalArgumentException("IllegalArgumentException: room already present");
        }
        final Set<Position> pos = cells.stream().map(t -> convertToPosition(t)).collect(Collectors.toSet());
        final Set<Cell> roomCells = pos.stream().map(t -> new SimpleCell(t, room)).collect(Collectors.toSet());
        roomCells.forEach(t -> {
            if (board.containsKey(t.getPosition())) {
                throw new IllegalArgumentException("IllegalArgumentException: cell already present");
            }
            board.put(t.getPosition(), t);
        });
        rooms.put(room, roomCells);
    }

    /**
     * Adds a door (connects two cells that belongs to different rooms).
     * 
     * @param insideCell
     *            cell after the door
     * @param outsideCell
     *            cell before the door
     */
    public void addDoor(final int insideCell, final int outsideCell) {
        final Position startPosition = convertToPosition(insideCell);
        final Position destinationPosition = convertToPosition(outsideCell);
        if (!board.containsKey(startPosition) || !board.containsKey(destinationPosition)) {
            throw new IllegalArgumentException("Can't add door: cell not present");
        }

        final Cell simpleCell = board.get(startPosition);
        if (simpleCell.getType() != CellType.SIMPLE) {
            throw new IllegalArgumentException("Can't add door: wrong cell type");
        }
        if (simpleCell.getRoom() == board.get(destinationPosition).getRoom()) {
            throw new IllegalArgumentException("Can't add door: start and destination cell in the same room");
        }
        if (!checkContiguity(simpleCell, board.get(destinationPosition))) {
            throw new IllegalArgumentException("Can't add door: doesn't connect 2 adjacent cells");
        }

        final DoorCell doorCell = new DoorCell(board.get(destinationPosition), simpleCell);
        board.put(startPosition, doorCell);
        if (rooms.get(doorCell.getRoom()).remove(simpleCell)) {
            rooms.get(doorCell.getRoom()).add(doorCell);
        } else {
            throw new IllegalArgumentException("Can't add door: cell not present");
        }
    }

    /**
     * Adds a trap-door (a link that teleport a player from one cell to
     * another).
     * 
     * @param startCell
     *            starting trap-door
     * @param destinationCell
     *            destination trap-door
     */
    public void addTrapDoor(final int startCell, final int destinationCell) {
        final Position startPosition = convertToPosition(startCell);
        final Position destinationPosition = convertToPosition(destinationCell);
        if (!board.containsKey(startPosition) || !board.containsKey(destinationPosition)) {
            throw new IllegalArgumentException("Can't add trap-door: cell not present");
        }

        final Cell simpleCell = board.get(startPosition);
        if (simpleCell.getType() != CellType.SIMPLE) {
            throw new IllegalArgumentException("Can't add trap-door: wrong cell type");
        }
        if (simpleCell.getRoom() == board.get(destinationPosition).getRoom()) {
            throw new IllegalArgumentException("Can't add trap-door: start and destination cell in the same room");
        }

        final TrapDoorCell trapDoorCell = new TrapDoorCell(board.get(destinationPosition), simpleCell);
        board.put(startPosition, trapDoorCell);
        if (rooms.get(trapDoorCell.getRoom()).remove(simpleCell)) {
            rooms.get(trapDoorCell.getRoom()).add(trapDoorCell);
        } else {
            throw new IllegalArgumentException("Can't add trap-door: cell not present");
        }
    }

    /**
     * Builds the BoardImpl object.
     * 
     * @return the new instance of BoardImpl already initialized.
     */
    public BoardImpl build() {
        checkAllRoomsExistance();
        checkRoomsHaveDoor();
        rooms.forEach((k, v) -> {
            checkRoomStructure(v);
        });
        return new BoardImpl(this.height, this.width, this.rooms);
    }

    /**
     * Converts the position of the cell expressed as an absolute number into a
     * pair of X-Y coordinates.
     * 
     * @param cellNumber
     *            the position of the cell expressed as absolute number
     * @return the position of the cell as X-Y coordinates
     */
    private Position convertToPosition(final Integer cellNumber) {
        final int height = cellNumber / this.width;
        if (height >= this.height) {
            throw new IllegalArgumentException("IllegalArgumentException: cell out of board");
        }
        final int width = cellNumber % this.width;
        return new Position(height, width);
    }

    /**
     * Checks if 2 cells are adjacent.
     * 
     * @param first
     *            the first cell
     * @param second
     *            the second cell
     * @return true if adjacent, false otherwise
     */
    private boolean checkContiguity(final Cell first, final Cell second) {
        final int x1 = first.getPosition().getX();
        final int y1 = first.getPosition().getY();
        final int x2 = second.getPosition().getX();
        final int y2 = second.getPosition().getY();
        return ((x1 == x2 && (y2 == y1 + 1 || y2 == y1 - 1)) || (y1 == y2 && (x2 == x1 + 1 || x2 == x1 - 1)));
    }

    /**
     * Checks that all rooms are present.
     */
    private void checkAllRoomsExistance() {
        if (!rooms.keySet().containsAll(Room.getRooms())) {
            throw new IllegalStateException("IllegalStateException: some room missing");
        }
    }

    /**
     * Checks that every room has a at least 1 door
     */
    private void checkRoomsHaveDoor() {
        final List<Room> roomList = Room.getRooms();
        roomList.remove(Room.HALLWAY);
        for (final Room r : roomList) {
            if (rooms.get(r).stream().filter(c -> c.getType() == CellType.DOOR).collect(Collectors.toList())
                    .isEmpty()) {
                throw new IllegalStateException("IllegalStateException: room doesn't have door");
            }
        }
    }

    /**
     * Checks that all the cells of a room are adjacent.
     * 
     * @param cells
     *            the cells of the room
     */
    private void checkRoomStructure(final Set<Cell> cells) {
        final List<Cell> room = new ArrayList<>(cells);
        final List<Boolean> ok = new ArrayList<>(Arrays.asList(new Boolean[room.size()]));
        boolean modified;
        ok.set(0, true);
        do {
            modified = false;
            for (int i = 0; i < room.size() - 1; i++) {
                if (ok.get(i)) {
                    for (int j = i + 1; j < room.size(); j++) {
                        if (checkContiguity(room.get(i), room.get(j))) {
                            ok.set(j, true);
                            modified = true;
                        }
                    }
                }
            }
        } while (modified);
        if (ok.contains(false)) {
            throw new IllegalStateException("IllegalStateException: room structure isn't valid");
        }
    }
}