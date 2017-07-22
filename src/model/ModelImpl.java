package model;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.Sets;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;


import model.board.Board;
import model.board.Cell;
import model.board.Position;
import model.board.TrapDoorCell;
import model.cards.Card;
import model.cards.Solution;
import model.player.Player;
import utilities.Pair;
import utilities.enumerations.CellType;
import utilities.enumerations.RoomCard;


/**
 * Implementation of Model interface.
 */
public class ModelImpl implements Model {

    private final Board gameBoard;
    private final List<Player> players;
    private final Solution solution;
    private int currentPlayer;
    private boolean gameOver;
    private final Random rand;

    private static final int MIN_DICE_RESULT = 2;
    private static final int MAX_DICE_RESULT = 12;

    /**
     * Creates the ModelImpl object.
     * 
     * @param gameBoard
     *            the board of the game
     * @param players
     *            the players of the game
     * @param solution
     *            the solution of the game
     * @param firstPlayer
     *            the player that begins the game
     */
    public ModelImpl(final Board gameBoard, final List<Player> players, final Solution solution,
            final int firstPlayer) {
        this.gameBoard = gameBoard;
        this.players = players;
        this.solution = solution;
        this.currentPlayer = firstPlayer;
        this.gameOver = false;
        this.rand = new Random();
        saveMemento();
    }

    @Override
    public Player getCurrentPlayer() {
        checkState();
        return this.players.get(this.currentPlayer);
    }

    @Override
    public List<Player> getPlayers() {
        return ImmutableList.copyOf(Iterables.filter(this.players, p -> !p.isOut()));
    }

    @Override
    public void nextTurn() {
        checkState();
        this.currentPlayer = (this.currentPlayer + 1) % players.size();
        if (getCurrentPlayer().isOut()) {
            nextTurn();
        }
        saveMemento();
    }

    @Override
    public int rollDices() {
        checkState();
        return MIN_DICE_RESULT + rand.nextInt(MAX_DICE_RESULT - MIN_DICE_RESULT + 1);
    }

    @Override
    public Set<RoomCard> getReachableRooms(final int steps) {
        Cell currentCell = getCurrentPlayer().getCell();
        int remainingSteps = steps;
        final Set<RoomCard> reachableRooms = new HashSet<>();
        if (currentCell.getRoom().isPresent()) {
            final RoomCard startRoom = currentCell.getRoom().get();
            reachableRooms.add(startRoom);
            final Optional<TrapDoorCell> trap = this.gameBoard.getTrapDoor(startRoom);
            if (trap.isPresent()) {
                reachableRooms.add(trap.get().getDestinationRoom());
            }
            currentCell = this.gameBoard.getDoor(startRoom).getDestination();
            remainingSteps--;
        }
        for (final RoomCard r : RoomCard.getRoomCards()) {
            final Cell d = this.gameBoard.getDoor(r);
            if (this.gameBoard.getDistance(currentCell.getPosition(), d.getPosition()) < remainingSteps) {
                reachableRooms.add(r);
            }
        }
        return ImmutableSet.copyOf(reachableRooms);
    }

    @Override
    public Position movePlayer(final RoomCard destinationRoom, final int steps) {
        final Cell playerCell = getCurrentPlayer().getCell();
        playerCell.setFree();
        Cell destination;
        if (getReachableRooms(steps).contains(destinationRoom)) {
            destination = this.gameBoard.getRoomCells(destinationRoom).stream()
                    .filter(cell -> cell.getType().equals(CellType.SIMPLE) && !cell.isOccupied()).iterator().next();
        } else {
            final Cell destinationDoor = this.gameBoard.getDoor(destinationRoom);
            final Set<Cell> rechableCells;
            if (playerCell.getRoom().isPresent()) {
                rechableCells = Sets.filter(this.gameBoard.getHallwayCells(),
                        cell -> !cell.isOccupied() && this.gameBoard.getDistance(destinationDoor.getPosition(),
                                this.gameBoard.getDoor(playerCell.getRoom().get()).getPosition()) <= steps - 1);
            } else {
                rechableCells = Sets.filter(this.gameBoard.getHallwayCells(),
                        cell -> !cell.isOccupied() && this.gameBoard.getDistance(destinationDoor.getPosition(),
                                playerCell.getPosition()) <= steps);
            }
            destination = rechableCells.iterator().next();
            int bestDistance = this.gameBoard.getDistance(destination.getPosition(), destinationDoor.getPosition());
            for (final Cell c : rechableCells) {
                final int distance = this.gameBoard.getDistance(c.getPosition(), destinationDoor.getPosition());
                if (distance < bestDistance) {
                    bestDistance = distance;
                    destination = c;
                }
            }
        }
        getCurrentPlayer().setCell(destination);
        destination.setOccupied();
        return destination.getPosition();
    }

    @Override
    public Optional<Pair<Player, Card>> disproveSuspect(final Solution suspect) {
        checkState();
        Preconditions.checkNotNull(suspect);
        Preconditions.checkState(getCurrentPlayer().canSuspect());
        Preconditions.checkState(suspect.getRoom().equals(getCurrentPlayer().getCell().getRoom().get()));
        getCurrentPlayer().setLastSuspectRoom(suspect.getRoom());
        final List<Player> activePlayers = getPlayers();
        final int startPos = activePlayers.indexOf(getCurrentPlayer());
        for (int i = startPos + 1; i == startPos; i = (i + 1) % activePlayers.size()) {
            final Optional<Card> result = this.players.get(i).showCard(getCurrentPlayer(), suspect);
            if (result.isPresent()) {
                return Optional.of(new Pair<>(this.players.get(i), result.get()));
            }
        }
        return Optional.absent();
    }

    @Override
    public boolean checkSolution(final Solution possibleSolution) {
        checkState();
        Preconditions.checkNotNull(possibleSolution);
        return possibleSolution.equals(this.solution);
    }

    @Override
    public void removePlayer(final Player player) {
        player.gameOver();
        getPlayers().forEach(p -> p.addPlayerCards(player));
    }

    @Override
    public void endGame() {
        this.gameOver = true;
        GameInit.getInstance().reset();
    }

    @Override
    public AIManagerInterface getAIManager() {
        checkState();
        return AIManager.getInstance();
    }

    private void checkState() {
        Preconditions.checkState(this.gameOver, "Game is over");
    }

    private void saveMemento() {
        CareMementoTaker.getInstance()
                .setMemento(new ModelMemento(this.gameBoard, this.players, this.solution, this.currentPlayer));
    }
}