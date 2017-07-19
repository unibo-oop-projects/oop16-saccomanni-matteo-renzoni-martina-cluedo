package tests.model;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.junit.Assert;
import org.junit.Test;

import model.board.Board;
import model.board.BoardFactory;
import model.board.Cell;
import utilities.enumerations.BoardType;

/**
 * Tests BoardImpl class. This class has to achieve success in all its tests.
 */
public class BoardTest {

    /**
     * Tests the board correctness (if it's a legal configuration to play).
     */
    @Test
    public void testBoardCorrectness() {
        try {
            final Board board = new BoardFactory().createBoard(BoardType.DEFAULT_BOARD);
        } catch (IOException e) {
            Assert.fail("Board initialization failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // IllegalArgumentException: room already present
    // IllegalArgumentException: cell already present
    // IllegalArgumentException("Can't add door: cell not present")
    // IllegalArgumentException("Can't add door: wrong cell type")
    // IllegalArgumentException("Can't add door: start and destination cell in
    // the same room")
    // IllegalArgumentException("Can't add door: must connect room to hallway")
    // IllegalArgumentException("Can't add door: doesn't connect 2 adjacent
    // cells")
    // IllegalArgumentException("Can't add trap-door: cell not present")
    // IllegalArgumentException("Can't add trap-door: wrong cell type")
    // IllegalArgumentException("Can't add trap-door: start and destination cell
    // in the same room")
    // IllegalArgumentException("Can't add trap-door: can't be in hallway")
    // IllegalArgumentException("IllegalArgumentException: cell out of board")

    /**
     * Checks if 2 cells are adjacent.
     * 
     * @param first
     *            the first cell
     * @param second
     *            the second cell
     * @return true if adjacent, false otherwise
     *//*
    private boolean checkContiguity(final Cell first, final Cell second) {
        final int x1 = first.getPosition().getX();
        final int y1 = first.getPosition().getY();
        final int x2 = second.getPosition().getX();
        final int y2 = second.getPosition().getY();
        return ((x1 == x2 && (y2 == y1 + 1 || y2 == y1 - 1)) || (y1 == y2 && (x2 == x1 + 1 || x2 == x1 - 1)));
    }

    *//**
     * Checks that all rooms are present.
     *//*
    private void checkAllRoomsExistance() {
        if (!rooms.keySet().containsAll(Room.getRooms())) {
            throw new IllegalStateException("IllegalStateException: some room missing");
        }
    }

    *//**
     * Checks that every room has a at least 1 door
     *//*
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

    *//**
     * Checks that all the cells of a room are adjacent.
     * 
     * @param cells
     *            the cells of the room
     *//*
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
    }*/
}