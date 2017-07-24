package model.player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.Sets;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;

import model.board.Cell;
import model.board.Position;
import model.cards.Card;
import model.cards.Solution;
import utilities.Pair;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.RoomCard;
import utilities.enumerations.PlayerType;

/**
 * The implementation of Player interface. This class represents a Human player.
 */
public class HumanPlayer implements Player {

    private static final long serialVersionUID = 4720872327788276724L;

    private final CharacterCard name;
    private final PlayerType type;
    private Cell occupiedCell;
    private final ImmutableSet<Card> cards;
    private final Map<Card, Boolean> hints;
    private String notes;
    private Optional<RoomCard> lastSuspectRoom;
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
    public HumanPlayer(final CharacterCard name, final PlayerType type, final Cell initialPosition,
            final Set<Card> cards, final Set<Card> commonCards) {
        this.name = name;
        this.type = type;
        this.occupiedCell = initialPosition;
        this.occupiedCell.setOccupied();
        this.cards = ImmutableSet.copyOf(cards);
        this.notes = "";
        this.history = new ArrayList<>();
        this.lastSuspectRoom = Optional.absent();
        this.hints = new HashMap<>();
        final List<Card> allCards = Card.getAllCards();
        allCards.forEach(c -> this.hints.put(c, false));
        this.cards.forEach(c -> this.hints.put(c, true));
        commonCards.forEach(c -> this.hints.put(c, true));
        this.outOfGame = false;
        this.shownCards = HashMultimap.create();
    }

    @Override
    public CharacterCard getName() {
        return this.name;
    }

    @Override
    public PlayerType getType() {
        return this.type;
    }

    @Override
    public Set<Card> getCards() {
        return ImmutableSet.copyOf(this.cards);
    }

    @Override
    public void registerPlayerCards(final PlayerInfo player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkState(player.isOut(), "Player doesn't left the game");
        player.getCards().forEach(c -> this.hints.put(c, true));
    }

    @Override
    public void setCell(final Cell destinationCell) {
        Preconditions.checkNotNull(destinationCell);
        Preconditions.checkState(!destinationCell.isOccupied());
        this.occupiedCell.setFree();
        this.occupiedCell = destinationCell;
        this.occupiedCell.setOccupied();
    }

    @Override
    public Optional<RoomCard> getRoom() {
        return this.occupiedCell.getRoom();
    }

    @Override
    public Position getPosition() {
        return this.occupiedCell.getPosition();
    }

    @Override
    public boolean canSuspect() {
        return !getRoom().equals(this.lastSuspectRoom) && getRoom().isPresent();
    }

    @Override
    public void setLastSuspectRoom(final RoomCard room) {
        this.lastSuspectRoom = Optional.of(room);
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
    public Optional<Card> showCard(final PlayerInfo opponent, final Solution reqCards) {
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
        return Optional.absent();
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        return result;
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final HumanPlayer other = (HumanPlayer) obj;
        return name == other.name;
    }

    @Override
    public String toString() {
        return "HumanPlayer [name=" + name + ", type=" + type + ", position=" + occupiedCell + ", cards=" + cards
                + ", hints=" + hints + ", notes=" + notes + ", lastSuspectRoom=" + lastSuspectRoom + ", history="
                + history + ", outOfGame=" + outOfGame + ", shownCards=" + shownCards + "]";
    }
}