package model;

import java.util.List;

import model.player.Player;
import model.player.Position;
import utilities.enumerations.RoomCard;

/**
 * Model interface in MVC pattern. It contains the main methods of the logic of
 * the game.
 */
public interface Model {

    /**
     * Returns the current player (the one playing the current turn).
     * 
     * @return the current player.
     */
    Player getCurrentPlayer();

    /**
     * Returns all the players of the current game.
     * 
     * @return the players of the current game.
     */
    List<Player> getPlayers();

    /**
     * Ends a player turn and change the current player to the next one.
     */
    void endTurn();

    /**
     * Rolls the dices.
     * 
     * @return the result of the dices launch
     */
    int rollDices();

    /**
     * Returns a list of the reachable rooms from the current position.
     * 
     * @param steps
     *            the number of steps the player can do from his current
     *            position
     * @return a list of the reachable rooms from the current position.
     */
    List<RoomCard> getReachableRooms(int steps);

    /**
     * Moves the player into the desired room. If the player can't reach it, he
     * will be placed in the nearest cell on the board he could reach.
     * 
     * @param destinationRoom
     *            the room where the player want to reach
     * @return the new position of the player
     */
    Position movePlayer(RoomCard destinationRoom);

}
