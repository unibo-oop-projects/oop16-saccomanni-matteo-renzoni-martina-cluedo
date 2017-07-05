package utilities.enumerations;

import java.util.Arrays;
import java.util.List;

import model.cards.Card;

/**
 * Enumeration of the weapons cards.
 */
public enum WeaponCard implements Card {

    /**
     * Candlestick card.
     */
    CANDLESTICK("Candlestick"),

    /**
     * Knife card.
     */
    KNIFE("Knife"),

    /**
     * Lead Pipe card.
     */
    LEAD_PIPE("Lead Pipe"),

    /**
     * Revolver card.
     */
    REVOLVER("Revolver"),

    /**
     * Rope card.
     */
    ROPE("Rope"),

    /**
     * Wrench card.
     */
    WRENCH("Wrench");

    private final String name;

    WeaponCard(final String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name;
    }

    @Override
    public TypesOfCard getCardType() {
        return TypesOfCard.WEAPON;
    }

    /**
     * Returns all the weapon cards.
     * 
     * @return a list of the weapon cards.
     */
    public static List<WeaponCard> getWeaponCards() {
        return Arrays.asList(WeaponCard.values());
    }
}