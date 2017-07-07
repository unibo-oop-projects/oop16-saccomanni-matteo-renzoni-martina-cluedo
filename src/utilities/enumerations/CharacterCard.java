package utilities.enumerations;

import java.util.Arrays;
import java.util.List;

import model.cards.Card;

/**
 * Enumeration of the characters cards.
 */
public enum CharacterCard implements Card {

    /**
     * Rev. Green card.
     */
    GREEN("Rev. Green"),

    /**
     * Mrs. Peacock card.
     */
    PEACOCK("Mrs. Peacock"),

    /**
     * Professor Plum card.
     */
    PLUM("Professor Plum"),

    /**
     * Miss Scarlett card.
     */
    SCARLETT("Miss Scarlett"),

    /**
     * Colonel Mustard card.
     */
    MUSTARD("Colonel Mustard"),

    /**
     * Mrs. White card.
     */
    WHITE("Mrs. White");

    private final String name;

    CharacterCard(final String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name;
    }

    @Override
    public TypesOfCard getCardType() {
        return TypesOfCard.CHARACTER;
    }

    /**
     * Returns all the character cards.
     * 
     * @return a list of the character cards.
     */
    public static List<CharacterCard> getCharacterCards() {
        return Arrays.asList(CharacterCard.values());
    }
}