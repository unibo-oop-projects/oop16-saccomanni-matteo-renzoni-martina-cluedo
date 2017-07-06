package model.cards;

import utilities.enumerations.CharacterCard;
import utilities.enumerations.RoomCard;
import utilities.enumerations.WeaponCard;

/**
 * This interface represents a solution: a triple composed of 1 CharacterCard, 1
 * RoomCard, 1 WeaponCard.
 */
public interface Solution {

    /**
     * Returns the character card.
     * 
     * @return the character card
     */
    CharacterCard getCharacter();

    /**
     * Returns the weapon card.
     * 
     * @return the weapon card
     */
    WeaponCard getWeapon();

    /**
     * Returns the room card.
     * 
     * @return the room card
     */
    RoomCard getRoom();
}
