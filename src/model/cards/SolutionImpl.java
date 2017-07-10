package model.cards;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import utilities.enumerations.CharacterCard;
import utilities.enumerations.RoomCard;
import utilities.enumerations.WeaponCard;

/**
 * Implementation of Card interface.
 */
public class SolutionImpl implements Solution {

    private static final long serialVersionUID = 1385620137344443291L;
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
        return Collections.unmodifiableList(Arrays.asList(this.character, this.weapon, this.room));
    }
}