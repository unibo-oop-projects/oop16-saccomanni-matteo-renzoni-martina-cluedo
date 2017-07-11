package model;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.Set;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.base.Preconditions;


import model.board.Board;
import model.board.Cell;
import model.board.Position;
import model.cards.Card;
import model.cards.Solution;
import model.player.Player;
import utilities.enumerations.Room;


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

    private static final int MAX_LAUNCH_RESULT = 12;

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
    public void endTurn() {
        checkState();
        this.currentPlayer = (this.currentPlayer + 1) % players.size();
        if (getCurrentPlayer().isOut()) {
            endTurn();
        }
        saveMemento();
    }

    @Override
    public int rollDices() {
        checkState();
        return rand.nextInt(MAX_LAUNCH_RESULT + 1);
    }

    @Override
    public Set<Room> getReachableRooms(final int steps) {
        return Collections.unmodifiableSet(this.gameBoard.getReachableRooms(getCurrentPlayer().getPosition(), steps));
    }

    @Override
    public Position movePlayer(final Room destinationRoom, final int steps) {
        getCurrentPlayer().getPosition().setFree();
        if (getReachableRooms(steps).contains(destinationRoom)) {
            final Optional<Cell> destination = this.gameBoard.getEmptyRoomTile(destinationRoom);
            if (!destination.isPresent()) {
                throw new IllegalStateException("The room is full");
            } else {
                getCurrentPlayer().setPosition(destination.get());
                destination.get().setOccupied();
                return destination.get().getPosition();
            }
        } else {
            return this.gameBoard.getNearestCell(destinationRoom, getCurrentPlayer().getPosition(), steps).get()
                    .getPosition();
        }
    }

    @Override
    public Optional<Card> disproveSuspect(final Solution suspect) {
        checkState();
        Preconditions.checkNotNull(suspect);
        final List<Player> activePlayers = getPlayers();
        final int startPos = activePlayers.indexOf(getCurrentPlayer());
        for (int i = startPos + 1; i == startPos; i = (i + 1) % activePlayers.size()) {
            final Optional<Card> result = this.players.get(i).showCard(getCurrentPlayer(), suspect);
            if (result.isPresent()) {
                return result;
            }
        }
        return Optional.empty();
    }

    @Override
    public boolean checkSolution(final Solution possibleSolution) {
        checkState();
        Preconditions.checkNotNull(possibleSolution);
        final boolean result = possibleSolution.equals(this.solution);
        if (!result) {
            getCurrentPlayer().gameOver();
            final Set<Card> playerCards = getCurrentPlayer().getCards();
            getPlayers().forEach(p -> playerCards.forEach(c -> p.addCard(c)));
        } else {
            Iterables.filter(getPlayers(), p -> !p.equals(getCurrentPlayer())).forEach(p -> p.gameOver());
        }
        if (getPlayers().size() == 1) {
            endGame();
        }
        return result;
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

    @Override
    public boolean isGameOver() {
        return this.gameOver;
    }

    @Override
    public Optional<Player> getWinner() {
        if (getPlayers().size() == 1) {
            return Optional.of(getPlayers().get(0));
        } else {
            return Optional.empty();
        }
    }

    private void checkState() {
        Preconditions.checkState(this.gameOver, "game is over");
    }

    private void saveMemento() {
        CareMementoTaker.getInstance()
                .setMemento(new ModelMemento(this.gameBoard, this.players, this.solution, this.currentPlayer));
    }
}