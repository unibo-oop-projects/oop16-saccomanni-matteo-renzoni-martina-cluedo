package model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Random;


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
    private Random rand;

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
     */
    public ModelImpl(final Board gameBoard, final List<Player> players, final Solution solution) {
        this.gameBoard = gameBoard;
        this.players = players;
        this.solution = solution;
        this.currentPlayer = 0;
        this.gameEnded = false;
        this.rand = new Random();
    }

    @Override
    public Player getCurrentPlayer() {
        return this.players.get(this.currentPlayer);
    }

    @Override
    public List<Player> getPlayers() {
        return Collections.unmodifiableList(this.players);
    }

    @Override
    public void endTurn() {
        this.currentPlayer = (this.currentPlayer + 1) % players.size();
        // TODO ALTRO? Memorizzare taccuino???
    }

    @Override
    public int rollDices() {
        return rand.nextInt(MAX_LAUNCH_RESULT + 1);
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
        /*
        for (int i = this.currentPlayer + 1; i == this.currentPlayer; i++) {
            final List<Card> rejectedCards = new ArrayList<>();
            suspect.getCards().forEach(c -> {
                final Integer j = new Integer(i);
                if (this.players.get(i).holdsCard(c)) {
                    rejectedCards.add(c);
                }
            });
            if (!rejectedCards.isEmpty()) {

            }
            if (i == this.players.size()) {
                i = 0;
            }
        }*/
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