package model.player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.Sets;
import com.google.common.base.Preconditions;

import model.GameInit;
import model.board.Cell;
import model.cards.Card;
import model.cards.Solution;
import utilities.Pair;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.Room;
import utilities.enumerations.RoomCard;
import utilities.enumerations.TypeOfPlayer;

/**
 * The implementation of Player interface. This class represents a Human player.
 */
public class HumanPlayer implements Player {

    private static final long serialVersionUID = 4720872327788276724L;

    private final CharacterCard name;
    private final TypeOfPlayer type;
    private Cell position;
    private final ImmutableSet<Card> cards;
    private final Set<Card> commonCards;
    private final Map<Card, Boolean> hints;
    private String notes;
    private Room lastSuspectRoom;
    private final List<String> history;
    private boolean outOfGame;

    private final HashMultimap<CharacterCard, Card> shownCards;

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
    public HumanPlayer(final CharacterCard name, final TypeOfPlayer type, final Cell initialPosition,
            final Set<Card> cards, final Set<Card> commonCards) {
        this.name = name;
        this.type = type;
        this.position = initialPosition;
        this.cards = ImmutableSet.copyOf(cards);
        this.commonCards = Sets.newHashSet(commonCards);
        this.notes = "";
        this.history = new ArrayList<>();
        this.lastSuspectRoom = Room.HALLWAY;

        this.hints = new HashMap<>();
        final List<Card> allCards = GameInit.getAllCards();
        allCards.forEach(c -> this.hints.put(c, false));
        this.cards.forEach(c -> this.hints.put(c, true));
        this.commonCards.forEach(c -> this.hints.put(c, true));

        this.outOfGame = false;
        this.shownCards = HashMultimap.create();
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
    public Set<Card> getCards() {
        return Sets.union(this.cards, this.commonCards);
    }

    @Override
    public void addPlayerCards(final Player player) {
        Preconditions.checkState(player.isOut(), "Player doesn't left the game");
        this.commonCards.addAll(player.getCards());
        player.getCards().forEach(c -> this.hints.put(c, true));
    }

    @Override
    public Cell getPosition() {
        return this.position;
    }

    @Override
    public void setPosition(final Cell newPosition) {
        this.position = newPosition;
    }

    @Override
    public boolean canSuspect() {
        return !this.getPosition().getRoom().equals(this.lastSuspectRoom)
                && !this.getPosition().getRoom().equals(Room.HALLWAY);
    }

    @Override
    public void setLastSuspectRoom(final RoomCard room) {
        this.lastSuspectRoom = Room.valueOf(room.name());
    }

    @Override
    public Pair<Map<Card, Boolean>, String> getNotes() {
        return new Pair<>(Collections.unmodifiableMap(this.hints), this.notes);
    }

    @Override
    public void setNotes(final Map<Card, Boolean> hints, final String notes) {
        hints.forEach((k, v) -> this.hints.put(k, v));
        this.notes = notes;
    }

    @Override
    public List<String> getHistory() {
        return Collections.unmodifiableList(history);
    }

    @Override
    public void addHistoryEvent(final String description) {
        this.history.add(description);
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
    public boolean holdsCard(final Card card) {
        return this.cards.contains(card) || this.commonCards.contains(card);
    }

    @Override
    public Optional<Card> showCard(final Player opponent, final Solution reqCards) {
        final Set<Card> availableCards = Sets
                .newHashSet(Iterables.filter(this.cards, c -> reqCards.getCards().contains(c)));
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
}