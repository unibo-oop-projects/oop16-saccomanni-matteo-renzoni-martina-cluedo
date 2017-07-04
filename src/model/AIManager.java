package model;

import model.cards.Solution;
import utilities.enumerations.RoomCard;

/**
 * Implementation of AIManagerInterface.
 */
public class AIManager implements AIManagerInterface {

    private final Model game;

    /**
     * Creates the ModelImpl object.
     * 
     * @param game
     *            the current game
     */
    public AIManager(final Model game) {
        this.game = game;
    }

    @Override
    public RoomCard chooseDestination(final int steps) {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Solution generateSuspect() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public boolean wantToAccuse() {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public Solution giveSolution() {
        // TODO Auto-generated method stub
        return null;
    }

}
