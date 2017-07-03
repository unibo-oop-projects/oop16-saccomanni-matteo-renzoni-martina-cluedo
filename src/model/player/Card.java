package model.player;

import java.util.List;

import utilities.enumerations.TypesOfCard;

/**
 * This is the interface of a generic card that could be a Character, a Room or
 * a Weapon. It's implemented by all the card enumerations.
 */
public interface Card {

    /**
     * Gets all the values (cards) of the enum.
     * @return a list containg all the enum values.
     */
    List<Card> getValues();

    /**
     * Returns the name of a card.
     * @return the name of a card.
     */
    String toString();

    /**
     * Returns the type of a card.
     * @return the card type (Character, Room or Weapon)
     */
    TypesOfCard getCardType();
}
