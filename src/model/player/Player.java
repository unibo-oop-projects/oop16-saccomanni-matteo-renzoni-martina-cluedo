package model.player;

import java.util.Optional;
import java.util.Set;

import model.board.Cell;
import model.board.Position;
import model.cards.Card;
import model.cards.Solution;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.TypeOfPlayer;

/**
 * This interface represents a player of the game.
 */
public interface Player {

    /**
     * Adds a card to the player deck.
     * 
     * @param card
     *            the card to be added
     */
    void addCard(Card card);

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
     * Returns the current position of the player (X-Y coordinates) on the
     * board.
     * 
     * @return the current position of the player
     */
    Position getPosition();

    /**
     * Returns the cards of the player.
     * 
     * @return the cards of the player
     */
    Set<Card> getCards();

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

    /**
     * Changes player position.
     * 
     * @param newPosition
     *            the new player position.
     */
    void setPosition(Cell newPosition);
}
