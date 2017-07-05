package utilities.enumerations;

import java.util.Arrays;
import java.util.List;

import model.cards.Card;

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
     * Greenhouse card.
     */
    GREENHOUSE("Greenhouse"),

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
     * Billiard room card.
     */
    BILLIARD_ROOM("Billiard Room");

    private final String name;

    RoomCard(final String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name;
    }

    @Override
    public TypesOfCard getCardType() {
        return TypesOfCard.ROOM;
    }

    /**
     * Returns all the room cards.
     * 
     * @return a list of the room cards.
     */
    public static List<RoomCard> getRoomCards() {
        return Arrays.asList(RoomCard.values());
    }
}