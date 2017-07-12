package model.player;

import java.util.Set;

import com.google.common.collect.ArrayTable;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Table;

import model.GameInit;
import model.board.Cell;
import model.cards.Card;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.HoldingStatus;
import utilities.enumerations.TypeOfPlayer;

/**
 * This class contains data structures and methods needed for a player driven by
 * an AI. It's an extension of HumanPlayer.
 */
public class AIPlayer extends HumanPlayer {

    private static final long serialVersionUID = -901089649425194890L;

    private final HashMultimap<Player, Card> possibileSharedCards;
    private final ArrayTable<Card, CharacterCard, HoldingStatus> decks;

    /**
     * Creates an instance of PlayerImpl.
     * 
     * @param name
     *            the name of the player (the character)
     * @param type
     *            the type of player (human or AI)
     * @param initialPosition
     *            the position of the player on the board
     * @param cards
     *            player cards deck
     * @param commonCards
     *            cards known to all players
     * @param players
     *            the list of all current game players
     */
    public AIPlayer(final CharacterCard name, final TypeOfPlayer type, final Cell initialPosition,
            final Set<Card> cards, final Set<Card> commonCards, final Set<CharacterCard> players) {
        super(name, type, initialPosition, cards, commonCards);
        this.possibileSharedCards = HashMultimap.create();
        this.decks = ArrayTable.create(GameInit.getAllCards(), players);
        this.decks.rowKeyList().forEach(r -> {
            this.decks.columnKeyList().forEach(c -> {
                if (holdsCard(r) && getName().equals(c)) {
                    this.decks.put(r, c, HoldingStatus.HAS);
                } else if (holdsCard(r)) {
                    this.decks.put(r, c, HoldingStatus.HASNOT);
                } else {
                    this.decks.put(r, c, HoldingStatus.MAYBE);
                }
            });
        });
    }

    /**
     * Returns the table of decks. Used by AI players.
     * 
     * @return the table of decks.
     */
    public Table<Card, CharacterCard, HoldingStatus> getDecks() {
        return this.decks;
    }
}