package model;

import java.io.Serializable;
import java.util.List;

import model.board.Board;
import model.cards.Solution;
import model.player.Player;

/**
 * Captures and externalize a partial snapshot of a Model's subclass internal
 * state, so that the subclass can be serialized or loaded from a file.
 */
public class ModelMemento implements Serializable {

    private static final long serialVersionUID = 8739632931438392614L;

    private final Board gameBoard;
    private final List<Player> players;
    private final Solution solution;
    private final int currentPlayer;

    /**
     * Creates an instance of ModelMemento.
     * 
     * @param gameBoard
     *            the game board
     * @param players
     *            the players of the game
     * @param solution
     *            the solution of the game
     * @param currentPlayer
     *            the current player
     */
    public ModelMemento(final Board gameBoard, final List<Player> players, final Solution solution,
            final int currentPlayer) {
        this.gameBoard = gameBoard;
        this.players = players;
        this.solution = solution;
        this.currentPlayer = currentPlayer;
    }

    /**
     * Returns the game board.
     * 
     * @return the game board
     */
    public Board getGameBoard() {
        return gameBoard;
    }

    /**
     * Returns the list of players.
     * 
     * @return the list of players
     */
    public List<Player> getPlayers() {
        return players;
    }

    /**
     * Returns the solution of the game.
     * 
     * @return the solution of the game
     */
    public Solution getSolution() {
        return solution;
    }

    /**
     * Returns the current player.
     * 
     * @return the current player
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }
}
>>>>>>> develop
