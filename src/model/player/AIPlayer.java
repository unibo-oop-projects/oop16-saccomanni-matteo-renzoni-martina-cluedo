package model.player;

import java.util.HashSet;
import java.util.Set;

import com.google.common.collect.ArrayTable;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableTable;

import model.GameInit;
import model.board.Cell;
import model.cards.Card;
import model.cards.Solution;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.HoldingStatus;
import utilities.enumerations.TypeOfPlayer;

/**
 * This class contains data structures and methods needed for a player driven by
 * an AI. It's an extension of HumanPlayer.
 */
public class AIPlayer extends HumanPlayer {

    private static final long serialVersionUID = -901089649425194890L;

    private final HashMultimap<CharacterCard, Set<Card>> unknownClues;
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
        this.unknownClues = HashMultimap.create();
        this.decks = ArrayTable.create(GameInit.getAllCards(), players);
        this.decks.rowKeyList().forEach(card -> {
            this.decks.columnKeyList().forEach(player -> this.decks.put(card, player, HoldingStatus.MAYBE));
            if (holdsCard(card)) {
                playerHasCard(card, name);
            } else {
                playerNoCard(card, name);
            }
        });
    }

    @Override
    public void addPlayerCards(final Player player) {
        super.addPlayerCards(player);
        player.getCards().forEach(c -> playerHasCard(c, getName()));
        this.decks.column(player.getName()).forEach((card, value) -> {
            if (value.equals(HoldingStatus.MAYBE)) {
                playerNoCard(card, player.getName());
            }
        });
        this.unknownClues.removeAll(player.getName());
    }

    /**
     * Returns the table of decks. Used by AI players.
     * 
     * @return the table of decks.
     */
    public ImmutableTable<Card, CharacterCard, HoldingStatus> getDecks() {
        return ImmutableTable.copyOf(this.decks);
    }

    /**
     * This method is called when the player discovers a card of another player.
     * 
     * @param card
     *            the card discovered
     * @param player
     *            the player that owns the card
     */
    public final void playerHasCard(final Card card, final CharacterCard player) {
        this.decks.row(card).forEach((p, v) -> {
            if (p.equals(player) && v.equals(HoldingStatus.HASNOT)) {
                throw new IllegalStateException("The player was previously marked to not have this card!");
            } else if (p.equals(player)) {
                v = HoldingStatus.HAS;
                this.unknownClues.get(p).removeIf(set -> set.contains(card));
            } else {
                playerNoCard(card, p);
            }
        });
    }

    /**
     * This method is called when the player finds that another player doesn't
     * have a certain card.
     * 
     * @param card
     *            the card
     * @param player
     *            the player that doesn't own the card
     */
    public final void playerNoCard(final Card card, final CharacterCard player) {
        if (this.decks.get(card, player).equals(HoldingStatus.MAYBE)) {
            this.decks.put(card, player, HoldingStatus.HASNOT);
            this.unknownClues.get(player).forEach(set -> set.remove(card));
        } else if (this.decks.get(card, player).equals(HoldingStatus.HAS)) {
            throw new IllegalStateException("The player was previously marked to have this card!");
        }
    }

    /**
     * Adds an unknown clue: the specified player has one of the cards contained
     * in suspect, but the player doesn't know which one at the moment.
     * 
     * @param player
     *            the player that owns one of the cards into suspect
     * @param suspect
     *            the suspect (a triple of cards)
     */
    public void addUnknownClue(final Player player, final Solution suspect) {
        final Set<Card> cards = new HashSet<>();
        suspect.getCards().forEach(c -> {
            if (this.decks.get(c, player.getName()).equals(HoldingStatus.MAYBE)) {
                cards.add(c);
            } else if (this.decks.get(c, player.getName()).equals(HoldingStatus.HAS)) {
                return;
            }
        });
        this.unknownClues.put(player.getName(), cards);
    }
}