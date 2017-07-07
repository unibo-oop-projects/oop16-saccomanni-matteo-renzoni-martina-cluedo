package model.cards;

import java.util.ArrayList;
import java.util.List;

import utilities.enumerations.CharacterCard;
import utilities.enumerations.RoomCard;
import utilities.enumerations.WeaponCard;

/**
 * Implementation of Card interface.
 */
public class SolutionImpl implements Solution {

    private final CharacterCard character;
    private final WeaponCard weapon;
    private final RoomCard room;

    /**
     * Creates a new SolutionImpl instance.
     * 
     * @param character
     *            character card
     * @param weapon
     *            weapon card
     * @param room
     *            room card
     */
    public SolutionImpl(final CharacterCard character, final WeaponCard weapon, final RoomCard room) {
        super();
        this.character = character;
        this.weapon = weapon;
        this.room = room;
    }

    @Override
    public CharacterCard getCharacter() {
        return character;
    }

    @Override
    public WeaponCard getWeapon() {
        return weapon;
    }

    @Override
    public RoomCard getRoom() {
        return room;
    }

    @Override
    public List<Card> getCards() {
        final List<Card> cards = new ArrayList<Card>();
        cards.add(this.character);
        cards.add(this.weapon);
        cards.add(this.room);
        return cards;
    }
}