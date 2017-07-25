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
    public CardType getCardType() {
        return CardType.CHARACTER;
    }

    /**
     * Method which return the path of the character cards images.
     * @return pathim
     *          path of the image
     */
    public String getImagePath() {
        String pathim = "/images/characters/" + this.name.replace('.', ' ') + ".png";
        pathim = pathim.replaceAll(" ", "");
        return pathim;
    }

    /**
     * Method which return the right pawn color acociate with the character.
     * @return pathpawn
     *          path of the pawn
     */
    public String getPawnPath() {
        String pathpawn = "/images/pawns/" + this.name.replace('.', ' ') + "pawn.png";
        pathpawn = pathpawn.replaceAll(" ", "");
        return pathpawn;
    }

    /**
     * Returns all character cards.
     * 
     * @return a list of character cards
     */
    public static List<CharacterCard> getCharacterCards() {
        return Arrays.asList(CharacterCard.values());
    }
}