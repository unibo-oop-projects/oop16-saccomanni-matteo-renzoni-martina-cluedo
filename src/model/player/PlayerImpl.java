package model.player;

import java.util.List;

import model.board.Cell;
import model.board.Position;
import model.cards.Card;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.TypeOfPlayer;

/**
 * The implementation of Player interface.
 */
public class PlayerImpl implements Player {

    private final CharacterCard name;
    private final TypeOfPlayer type;
    private Cell position;
    private final List<Card> cards;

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
     */
    public PlayerImpl(final CharacterCard name, final TypeOfPlayer type, final Cell initialPosition,
            final List<Card> cards) {
        super();
        this.name = name;
        this.type = type;
        this.position = initialPosition;
        this.cards = cards;
    }

    @Override
    public void addCard(final Card card) {
        this.cards.add(card);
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
    public Position getPosition() {
        return this.position.getPosition();
    }

    @Override
    public boolean holdsCard(final Card card) {
        return this.cards.contains(card);
    }

    @Override
    public void setPosition(final Cell newPosition) {
        this.position = newPosition;
    }
}