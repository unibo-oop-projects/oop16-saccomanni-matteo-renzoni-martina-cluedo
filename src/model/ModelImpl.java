package model;

import java.util.List;
import java.util.Optional;

import model.board.Board;
import model.board.Position;
import model.cards.Card;
import model.cards.Solution;
import model.player.Player;
import utilities.enumerations.RoomCard;

/**
 * Implementation of Model interface.
 */
public class ModelImpl implements Model {

    private final Board gameBoard;
    private final List<Player> players;
    private final Solution solution;
    private int currentPlayer;
    private boolean gameEnded;

    /**
     * Creates the ModelImpl object.
     * 
     * @param gameBoard
     *            the board of the game
     * @param players
     *            the players of the game
     * @param solution
     *            the solution of the game
     */
    public ModelImpl(final Board gameBoard, final List<Player> players, final Solution solution) {
        this.gameBoard = gameBoard;
        this.players = players;
        this.solution = solution;
        this.currentPlayer = 0;
        this.gameEnded = false;
    }

    @Override
    public Player getCurrentPlayer() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public List<Player> getPlayers() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void endTurn() {
        // TODO Auto-generated method stub

    }

    @Override
    public int rollDices() {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public List<RoomCard> getReachableRooms(final int steps) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Position movePlayer(final RoomCard destinationRoom) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Optional<Card> disproveSuspect(final Solution suspect) {
        // TODO Auto-generated method stub
        return Optional.empty();
    }

    @Override
    public boolean checkSolution(final Solution possibleSolution) {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public void endGame() {
        // TODO Auto-generated method stub

    }

    @Override
    public AIManagerInterface getAIManager() {
        // TODO Auto-generated method stub
        return null;
    }
}