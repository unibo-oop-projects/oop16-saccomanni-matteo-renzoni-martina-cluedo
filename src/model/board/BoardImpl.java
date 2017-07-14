package model.board;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.Sets;

import utilities.enumerations.CellType;
import utilities.enumerations.Room;

/**
 * This class implements the Board interface. This class is immutable and a
 * BoardImpl object be generated using a BoardBuilder.
 */
public final class BoardImpl implements Board {

    private static final long serialVersionUID = -6359597920098113420L;
    private final int height;
    private final int width;
    private final Map<Room, Set<Cell>> rooms;

    // package level access (visibility)
    BoardImpl(final int height, final int width, final Map<Room, Set<Cell>> rooms) {
        this.height = height;
        this.width = width;
        this.rooms = rooms;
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

    @Override
    public Set<Room> getReachableRooms(final Cell start, final int steps) {
        Cell position = start;
        int remainingSteps = steps;
        final Set<Room> reachableRooms = new HashSet<>();
        reachableRooms.add(start.getRoom());
        if (!start.getRoom().equals(Room.HALLWAY)) {
            getTrapDoors(start.getRoom()) // Get directly connected rooms
                    .forEach(t -> reachableRooms.add(((TrapDoorCell) t).getDestination().getRoom()));
            for (final Cell d : getDoors(start.getRoom())) {
                final Cell destination = ((DoorCell) d).getDestination();
                if (destination.getRoom().equals(Room.HALLWAY)) {
                    position = destination;
                }
                reachableRooms.add(destination.getRoom());
            }
            remainingSteps--; // Exit from room
        }
        for (final Room r : rooms.keySet()) {
            for (final Cell d : getDoors(r)) {
                if (distance(position.getPosition(), d.getPosition()) <= remainingSteps) {
                    reachableRooms.add(r);
                }
            }
        }
        reachableRooms.remove(Room.HALLWAY);
        return reachableRooms;
    }

    private int distance(final Position a, final Position b) {
        return Math.abs(a.getX() - b.getX()) + Math.abs(a.getY() - b.getY());
    }

    private Set<Cell> getDoors(final Room room) {
        return ImmutableSet.copyOf(Iterables.filter(this.rooms.get(room), r -> r.getType().equals(CellType.DOOR)));
    }

    private Set<Cell> getTrapDoors(final Room room) {
        return ImmutableSet.copyOf(Iterables.filter(this.rooms.get(room), r -> r.getType().equals(CellType.TRAP_DOOR)));
    }

    @Override
    public Optional<Cell> getNearestCell(final Room room, final Cell start, final int steps) {
        Cell currentPosition = start;
        final Set<Cell> destination = Sets.newHashSet(
                Iterables.filter(getDoors(room), d -> ((DoorCell) d).getDestination().getRoom().equals(Room.HALLWAY)));
        final Cell destionationCell = Iterables.getLast(destination);
        if (!start.getRoom().equals(Room.HALLWAY)) {
            currentPosition = Iterables.getLast(Iterables.filter(getDoors(room),
                    d -> ((DoorCell) d).getDestination().getRoom().equals(Room.HALLWAY)));
        }
        final Cell finalPosition = currentPosition;
        final Set<Cell> rechableCells = Sets
                .newHashSet(Iterables.filter(this.rooms.get(Room.HALLWAY), c -> !c.isOccupied()
                        && distance(destionationCell.getPosition(), finalPosition.getPosition()) <= steps));
        Cell nearestCell = null;
        int bestDistance = Integer.MAX_VALUE;
        for (final Cell c : rechableCells) {
            if (distance(c.getPosition(), finalPosition.getPosition()) < bestDistance) {
                bestDistance = distance(c.getPosition(), finalPosition.getPosition());
                nearestCell = c;
            }
        }
        return Optional.ofNullable(nearestCell);
    }
}