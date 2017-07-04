package model;

import java.util.Map;

import utilities.enumerations.CharacterCard;
import utilities.enumerations.TypeOfPlayer;

/**
 * Singleton that initializes a new game or load a previous one.
 */
public class GameInit {

    /**
     * Setups everything in order to start a new game.
     * 
     * @param players
     *            A map containing the list of players (each player represents a
     *            character) and the type of player (if it's controlled by a
     *            human or by an AI)
     * @return a model already initialized
     */
    public Model initGame(final Map<CharacterCard, TypeOfPlayer> players) {
        return null;
    }

    /**
     * Setups everything in order to load a previously saved game.
     * 
     * @param memento
     *            A partial snapshot of a Model's subclass previously saved
     *            internal state
     * @return a model already initialized
     */
    public Model loadGame(final ModelMemento memento) {
        return null;
    }
}
