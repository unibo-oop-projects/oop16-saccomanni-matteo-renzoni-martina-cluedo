package utilities.enumerations;

import java.util.Arrays;
import java.util.List;

import model.player.Card;

/**
 * Enumeration of the room cards.
 */
public enum RoomCard implements Card {

    /**
     * Study card.
     */
    STUDY("Study"),

    /**
     * Kitchen card.
     */
    KITCHEN("Kitchen"),

    /**
     * Hall card.
     */
    HALL("Hall"),

    /**
     * Conservatory card.
     */
    CONSERVATORY("Conservatory"),

    /**
     * Lounge card.
     */
    LOUNGE("Lounge"),

    /**
     * Ballroom card.
     */
    BALLROOM("Ballroom"),

    /**
     * Dining room card.
     */
    DINING_ROOM("Dining Room"),

    /**
     * Library card.
     */
    LIBRARY("Library"),

    /**
     * Biliard room card.
     */
    BILIARD_ROOM("Biliard Room"),

    /**
     * Hallway (connects the rooms). Not really a card.
     */
    HALLWAY("Hallway");

    private final String name;

    RoomCard(final String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name;
    }

    @Override
    public List<Card> getValues() {
        final List<Card> list = Arrays.asList(RoomCard.values());
        list.remove(HALLWAY);
        return list;
    }

    @Override
    public TypesOfCard getCardType() {
        return TypesOfCard.ROOM;
    }
}