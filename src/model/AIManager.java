package model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

import model.cards.Card;
import model.cards.Solution;
import model.player.AIPlayer;
import model.player.Player;
import utilities.Pair;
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
    public void collectClue(final Player asker, final Solution suspect, final Optional<Pair<Player, Card>> response) {
        final Iterator<AIPlayer> aiPlayersIterator = this.aiPlayers.iterator();
        while (aiPlayersIterator.hasNext()) {
            final AIPlayer currentAIPlayer = aiPlayersIterator.next();
            // no one except eventually asker have this cards
            if (!response.isPresent()) {
                this.game.get().getPlayers().forEach(p -> {
                    if (!p.equals(asker)) {
                        suspect.getCards().forEach(c -> currentAIPlayer.playerNoCard(c, p.getName()));
                    }
                });
            } else { // there is a response
                final List<Player> players = this.game.get().getPlayers();
                final int numPlayers = players.size();
                final int startPos = players.indexOf(asker);
                final int destinationPos = players.indexOf(response.get().getX());
                // who didn't respond didn't have any of the required cards
                for (int i = startPos; i < destinationPos; i = (i + 1) % numPlayers) {
                    for (final Card card : suspect.getCards()) {
                        currentAIPlayer.playerNoCard(card, players.get(i).getName());
                    }
                }
                if (currentAIPlayer.equals(asker)) {
                    // if i'm the asker i know what card was shown
                    currentAIPlayer.playerHasCard(response.get().getY(), response.get().getX().getName());
                } else {
                    currentAIPlayer.addUnknownClue(response.get().getX(), suspect);
                }
            }
        }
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