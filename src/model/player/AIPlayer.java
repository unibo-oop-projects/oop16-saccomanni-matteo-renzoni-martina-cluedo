package model.player;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ArrayTable;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableTable;
import com.google.common.collect.Iterables;
import com.google.common.collect.ListMultimap;

import model.board.Cell;
import model.cards.Card;
import model.cards.Solution;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.HoldingStatus;
import utilities.enumerations.CardType;
import utilities.enumerations.PlayerType;

/**
 * This class contains data structures and methods needed for a player driven by
 * an AI. It's an extension of HumanPlayer.
 */
public class AIPlayer extends HumanPlayer {

    private static final long serialVersionUID = -901089649425194890L;

    private final HashMultimap<CharacterCard, Set<Card>> unknownClues;
    private final ArrayTable<Card, CharacterCard, HoldingStatus> decks;
    private final Map<CardType, Card> solution;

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
    public AIPlayer(final CharacterCard name, final PlayerType type, final Cell initialPosition, final Set<Card> cards,
            final Set<Card> commonCards, final Set<CharacterCard> players) {
        super(name, type, initialPosition, cards, commonCards);
        this.solution = new HashMap<>();
        this.unknownClues = HashMultimap.create();
        this.decks = ArrayTable.create(Card.getAllCards(), players);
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
            this.unknownClues.get(player).forEach(set -> {
                set.remove(card);
                if (set.isEmpty()) {
                    throw new IllegalStateException("It's impossibile that this set becomes empty!");
                }
            });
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

    /**
     * Returns true if the player knows the game solution.
     * 
     * @return true if the player knows the game solution
     */
    public boolean hasSolution() {
        updateClueData();
        return this.solution.keySet().containsAll(Arrays.asList(CardType.values()));
    }

    /**
     * Returns the found solution of the game.
     * 
     * @return the found solution of the game.
     */
    public Map<CardType, Card> getSolution() {
        return Collections.unmodifiableMap(this.solution);
    }

    /**
     * Returns a set of cards of a certain type that no other player owns.
     * 
     * @param type
     *            the type of card
     * @return a set of cards of a certain type that no other player owns
     */
    public Set<Card> getSafeCards(final CardType type) {
        final Set<Card> cards = this.getCards().stream().filter(c -> c.getCardType().equals(type))
                .collect(Collectors.toSet());
        if (this.solution.containsKey(type)) {
            cards.add(this.solution.get(type));
        }
        return cards;
    }

    /**
     * Returns a set of cards of a certain type whose holder is unknown yet.
     * 
     * @param type
     *            the type of card
     * @return a set of cards of a certain type whose holder is unknown yet
     */
    public Set<Card> getUnknownCards(final CardType type) {
        return getNotes().getX().entrySet().stream()
                .filter(entry -> entry.getKey().getCardType().equals(type) && !entry.getValue())
                .map(entry -> entry.getKey()).collect(Collectors.toSet());
    }

    /**
     * Processes the clues previously collected to make better decisions later.
     */
    public void updateClueData() {
        Boolean modified = false;
        for (final CharacterCard player : this.decks.columnKeyList()) {
            final Collection<HoldingStatus> playerValues = this.decks.column(player).values();
            final long hasCount = playerValues.stream().filter(v -> v.equals(HoldingStatus.HAS)).count();
            final long maybeCount = playerValues.stream().filter(v -> v.equals(HoldingStatus.MAYBE)).count();
            // Knowing the number of cards of each player, after having excluded
            // many possible cards, it's possible to identify other player cards
            if (maybeCount != 0 && hasCount + maybeCount == getCards().size()) {
                this.decks.rowKeyList().forEach(card -> {
                    if (this.decks.get(card, player).equals(HoldingStatus.MAYBE)) {
                        playerHasCard(card, player);
                    }
                });
                modified = true;
            }
        }
        updateHint();
        // Then checks if there's only one card for each type of cards that no
        // one still owns. If yes, that card is part of the solution
        final ListMultimap<CardType, Card> uknownCards = ArrayListMultimap.create();
        this.getNotes().getX().entrySet().stream().filter(entry -> entry.getValue().equals(false)).forEach(entry -> {
            uknownCards.put(entry.getKey().getCardType(), entry.getKey());
        });
        for (final CardType typeOfCard : uknownCards.keySet()) {
            final Card solutionCard = uknownCards.get(typeOfCard).get(0);
            if (uknownCards.get(typeOfCard).size() == 1
                    && this.decks.row(solutionCard).containsValue(HoldingStatus.MAYBE)) {
                this.decks.columnKeyList().forEach(player -> this.playerNoCard(solutionCard, player));
                modified = true;
            }
        }
        if (modified || updateUknownClues()) {
            updateClueData();
        }
    }

    private boolean updateUknownClues() {
        for (final Map.Entry<CharacterCard, Set<Card>> entry : this.unknownClues.entries()) {
            // The given clue isn't unknown anymore
            if (entry.getValue().size() == 1) {
                this.playerHasCard(Iterables.getLast(entry.getValue()), entry.getKey());
                return true;
            }
        }
        return false;
    }

    private void updateHint() {
        // It updates the hints map by marking true the cards that aren't
        // in the solution
        final Map<Card, Boolean> hints = new HashMap<>();
        this.decks.rowKeyList().forEach(card -> {
            if (this.decks.row(card).containsValue(HoldingStatus.HAS)) {
                hints.put(card, true);
            } else {
                hints.put(card, false);
                if (!this.decks.row(card).containsValue(HoldingStatus.MAYBE)) {
                    this.solution.put(card.getCardType(), card);
                }
            }
        });
        this.setNotes(hints, "");
    }

    @Override
    public String toString() {
        return "AIPlayer [" + super.toString() + ", unknownClues=" + unknownClues + ", decks=" + decks + ", solution="
                + solution + "]";
    }
}