package model;

import java.util.List;
import java.util.Map;

import model.player.Player;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.TypeOfPlayer;

/**
 * Model interface in MVC pattern. It contains the main methods of the logic of
 * the game.
 */
public interface Model {

    /**
     * Setups everything in order to start a new game.
     * 
     * @param players
     *            A map containing the list of players (each player represents a
     *            character) and the type of player (if it's controlled by a
     *            human or by an AI)
     */
    void startGame(Map<CharacterCard, TypeOfPlayer> players);

    /**
     * Returns all the players of the current game.
     * 
     * @return the players of the current game.
     */
    List<Player> getPlayers();

}
