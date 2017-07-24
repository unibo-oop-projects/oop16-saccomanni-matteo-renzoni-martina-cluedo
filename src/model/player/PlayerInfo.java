package model.player;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.google.common.base.Optional;

import model.board.Position;
import model.cards.Card;
import utilities.Pair;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.PlayerType;
import utilities.enumerations.RoomCard;

/**
 * This interface offers limited access to the player. It only shows the methods
 * that the Controller can use.
 */
public interface PlayerInfo extends Serializable {
    /**
     * Returns player name (character).
     * 
     * @return player name
     */
    CharacterCard getName();

    /**
     * Returns the type of player (human or AI).
     * 
     * @return the type of player
     */
    PlayerType getType();

    /**
     * Returns the cards of the player.
     * 
     * @return the cards of the player
     */
    Set<Card> getCards();

    /**
     * Returns the current room of the player.
     * 
     * @return an optional containing the current room of the player. It's empty
     *         if the player is in the hallway.
     */
    Optional<RoomCard> getRoom();

    /**
     * Returns the current position of the player.
     * 
     * @return the current position of the player
     */
    Position getPosition();

    /**
     * Returns true if the player can formulate a suspicion.
     * 
     * @return true if the player can formulate a suspicion
     */
    boolean canSuspect();

    /**
     * Returns a pair containing the player annotations (the map containing the
     * clues about the cards and the notes).
     * 
     * @return a pair containing the player annotations
     */
    Pair<Map<Card, Boolean>, String> getNotes();

    /**
     * Updates player annotations.
     * 
     * @param hints
     *            the map containing the clues about the cards
     * @param notes
     *            the player notes
     */
    void setNotes(Map<Card, Boolean> hints, String notes);

    /**
     * Returns the event history of the player.
     * 
     * @return the event history of the player
     */
    List<String> getHistory();

    /**
     * Adds an event to the player history.
     * 
     * @param description
     *            the description of the event
     */
    void addHistoryEvent(String description);

    /**
     * Returns true if the player is out of the game.
     * 
     * @return true if the player is out of the game, false otherwise
     */
    boolean isOut();
}