package model.player;

import java.util.Collections;
import java.util.Optional;
import java.util.Set;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.SetMultimap;
import com.google.common.collect.Sets;

import model.board.Cell;
import model.cards.Card;
import model.cards.Solution;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.TypeOfPlayer;

/**
 * The implementation of Player interface.
 */
public class PlayerImpl implements Player {

    private static final long serialVersionUID = 4720872327788276724L;
    private final CharacterCard name;
    private final TypeOfPlayer type;
    private Cell position;
    private final ImmutableSet<Card> cards;
    private final Set<Card> commonCards;
    private final SetMultimap<CharacterCard, Card> shownCards;
    private boolean outOfGame;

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
     */
    public PlayerImpl(final CharacterCard name, final TypeOfPlayer type, final Cell initialPosition,
            final Set<Card> cards, final Set<Card> commonCards) {
        super();
        this.name = name;
        this.type = type;
        this.position = initialPosition;
        this.cards = ImmutableSet.copyOf(cards);
        this.commonCards = Sets.newHashSet(commonCards);
        this.outOfGame = false;
        this.shownCards = HashMultimap.create();
    }

    @Override
    public void addCard(final Card card) {
        this.commonCards.add(card);
    }

    @Override
    public CharacterCard getName() {
        return this.name;
    }

    @Override
    public TypeOfPlayer getType() {
        return this.type;
    }

    @Override
    public Cell getPosition() {
        return this.position;
    }

    @Override
    public boolean holdsCard(final Card card) {
        return this.cards.contains(card);
    }

    @Override
    public void setPosition(final Cell newPosition) {
        this.position = newPosition;
    }

    @Override
    public Optional<Card> showCard(final Player opponent, final Solution reqCards) {
        final Set<Card> availableCards = Sets.intersection(this.cards, this.shownCards.get(opponent.getName()));
        final Set<Card> oldCards = Sets.intersection(availableCards, this.shownCards.get(opponent.getName()));
        if (!oldCards.isEmpty()) {
            return Optional.of(Iterables.getLast(oldCards));
        }
        if (!availableCards.isEmpty()) {
            this.shownCards.put(opponent.getName(), Iterables.getLast(availableCards));
            return Optional.of(Iterables.getLast(availableCards));
        }
        return Optional.empty();
    }

    @Override
    public boolean isOut() {
        return this.outOfGame;
    }

    @Override
    public void gameOver() {
        this.outOfGame = true;
    }

    @Override
    public Set<Card> getCards() {
        return Collections.unmodifiableSet(this.cards);
    }
}