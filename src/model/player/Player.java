package model.player;

import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import model.board.Cell;
import model.cards.Card;
import model.cards.Solution;
import utilities.Pair;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.RoomCard;
import utilities.enumerations.TypeOfPlayer;

/**
 * This interface represents a player of the game.
 */
public interface Player extends Serializable {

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
    TypeOfPlayer getType();

    /**
     * Returns the cards of the player.
     * 
     * @return the cards of the player
     */
    Set<Card> getCards();

    /**
     * Adds the cards of the specified player to the player deck. This method is
     * called only when a player lose or retires.
     * 
     * @param player
     *            player that left the game
     */
    void addPlayerCards(Player player);

    /**
     * Returns the current position of the player on the board.
     * 
     * @return the current position of the player
     */
    Cell getPosition();

    /**
     * Changes player position.
     * 
     * @param newPosition
     *            the new player position.
     */
    void setPosition(Cell newPosition);

    /**
     * Returns true if the player can formulate a suspicion.
     * 
     * @return true if the player can formulate a suspicion
     */
    boolean canSuspect();

    /**
     * Sets the room where the player has formulated the last suspicion.
     * 
     * @param room
     *            the room where of player last suspicion
     */
    void setLastSuspectRoom(RoomCard room);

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

    /**
     * Called if the player lose the game, then the player is out.
     */
    void gameOver();

    /**
     * Returns true if the player holds the card into his deck.
     * 
     * @param card
     *            the card to be verified
     * @return true if the player holds the card into his deck, false otherwise
     */
    boolean holdsCard(Card card);

    /**
     * Returns one of the requested cards (if the player owns one).
     * 
     * @param opponent
     *            the player who asked to see a card
     * @param cards
     *            requested cards
     * @return one of the requested cards (if the player owns one)
     */
    Optional<Card> showCard(Player opponent, Solution cards);
}