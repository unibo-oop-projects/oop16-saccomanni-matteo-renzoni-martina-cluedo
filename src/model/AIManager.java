package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.cards.Solution;
import model.player.AIPlayer;
import utilities.enumerations.RoomCard;
import utilities.enumerations.TypeOfPlayer;

/**
 * Implementation of AIManagerInterface.
 */
public final class AIManager implements AIManagerInterface {

    private static final AIManager SINGLETON = new AIManager();
    private Optional<Model> game;
    private List<AIPlayer> aiPlayers;

    private AIManager() {
        this.game = Optional.empty();
    }

    /**
     * Returns the singleton.
     * 
     * @return the singleton
     */
    public static AIManager getInstance() {
        return SINGLETON;
    }

    /**
     * Method that initialize the AIManager. Must be called before the others.
     * 
     * @param game
     *            the current game
     */
    public void init(final Model game) {
        this.game = Optional.of(game);
        this.aiPlayers = new ArrayList<>();
        this.game.get().getPlayers().stream().filter(p -> p.getType().equals(TypeOfPlayer.AI))
                .forEach(p -> this.aiPlayers.add((AIPlayer) p));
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

    /**
     * Restores the initial state.
     */
    public void reset() {
        this.game = Optional.empty();
    }
}