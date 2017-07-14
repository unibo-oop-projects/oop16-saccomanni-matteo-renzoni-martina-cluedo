package model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.Set;

import com.google.common.base.Preconditions;
import com.google.common.collect.Sets;

import model.cards.Card;
import model.cards.Solution;
import model.cards.SolutionImpl;
import model.player.AIPlayer;
import model.player.Player;
import utilities.Pair;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.RoomCard;
import utilities.enumerations.TypeOfCard;
import utilities.enumerations.TypeOfPlayer;
import utilities.enumerations.WeaponCard;

/**
 * Implementation of AIManagerInterface.
 */
public final class AIManager implements AIManagerInterface {

    private static final AIManager SINGLETON = new AIManager();
    private Optional<Model> game;
    private final Random rand;

    private AIManager() {
        this.game = Optional.empty();
        this.rand = new Random();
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
    }

    @Override
    public void collectClue(final Player asker, final Solution suspect, final Optional<Pair<Player, Card>> response) {
        final List<AIPlayer> aiPlayers = new ArrayList<>();
        this.game.get().getPlayers().stream().filter(p -> p.getType().equals(TypeOfPlayer.AI))
                .forEach(p -> aiPlayers.add((AIPlayer) p));
        final Iterator<AIPlayer> aiPlayersIterator = aiPlayers.iterator();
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
        checkState();
        final AIPlayer aiPlayer = (AIPlayer) this.game.get().getCurrentPlayer();
        aiPlayer.updateClueData();
        final Set<Card> reachableRooms = new HashSet<>();
        this.game.get().getReachableRooms(steps).forEach(r -> reachableRooms.add((Card) RoomCard.valueOf(r.name())));
        if (!aiPlayer.canSuspect()) {
            reachableRooms.remove(RoomCard.valueOf(aiPlayer.getPosition().getRoom().name()));
        }
        final Set<Card> safeRooms = aiPlayer.getSafeCards(TypeOfCard.ROOM);
        final Set<Card> uknownRooms = aiPlayer.getUnknownCards(TypeOfCard.ROOM);
        Set<Card> remainingRooms;
        if (aiPlayer.getSolution().containsKey(TypeOfCard.ROOM)) {
            if (reachableRooms.isEmpty()) {
                return (RoomCard) safeRooms.toArray()[this.rand.nextInt(safeRooms.size())];
            }
            remainingRooms = Sets.intersection(reachableRooms, safeRooms);
        } else {
            if (reachableRooms.isEmpty()) {
                return (RoomCard) uknownRooms.toArray()[this.rand.nextInt(uknownRooms.size())];
            }
            remainingRooms = Sets.intersection(reachableRooms, uknownRooms);
        }
        if (remainingRooms.isEmpty()) {
            return (RoomCard) reachableRooms.toArray()[this.rand.nextInt(reachableRooms.size())];
        } else {
            return (RoomCard) remainingRooms.toArray()[this.rand.nextInt(remainingRooms.size())];
        }
    }

    @Override
    public Solution generateSuspect() {
        checkState();
        final AIPlayer aiPlayer = (AIPlayer) this.game.get().getCurrentPlayer();
        Preconditions.checkState(aiPlayer.canSuspect());
        aiPlayer.updateClueData();
        CharacterCard character;
        WeaponCard weapon;
        final RoomCard room = RoomCard.valueOf(aiPlayer.getPosition().getRoom().name());
        final Set<Card> safeCharacters = aiPlayer.getSafeCards(TypeOfCard.CHARACTER);
        final Set<Card> uknownCharacters = aiPlayer.getSafeCards(TypeOfCard.CHARACTER);
        final Set<Card> safeWeapons = aiPlayer.getSafeCards(TypeOfCard.WEAPON);
        final Set<Card> uknownWeapons = aiPlayer.getSafeCards(TypeOfCard.WEAPON);
        if (!aiPlayer.getSolution().containsKey(TypeOfCard.ROOM)
                && aiPlayer.getUnknownCards(TypeOfCard.ROOM).contains(room)) {
            character = (CharacterCard) safeCharacters.toArray()[this.rand.nextInt(safeCharacters.size())];
            weapon = (WeaponCard) safeWeapons.toArray()[this.rand.nextInt(safeWeapons.size())];
        } else if (!aiPlayer.getSolution().containsKey(TypeOfCard.CHARACTER)) {
            character = (CharacterCard) uknownCharacters.toArray()[this.rand.nextInt(uknownCharacters.size())];
            weapon = (WeaponCard) safeWeapons.toArray()[this.rand.nextInt(safeWeapons.size())];
        } else {
            character = (CharacterCard) safeCharacters.toArray()[this.rand.nextInt(safeCharacters.size())];
            weapon = (WeaponCard) uknownWeapons.toArray()[this.rand.nextInt(uknownWeapons.size())];
        }
        return new SolutionImpl(character, weapon, room);
    }

    @Override
    public boolean wantToAccuse() {
        checkState();
        return ((AIPlayer) this.game.get().getCurrentPlayer()).hasSolution();
    }

    @Override
    public Solution giveSolution() {
        Preconditions.checkState(wantToAccuse());
        final Map<TypeOfCard, Card> solution = ((AIPlayer) this.game.get().getCurrentPlayer()).getSolution();
        return new SolutionImpl((CharacterCard) solution.get(TypeOfCard.CHARACTER),
                (WeaponCard) solution.get(TypeOfCard.WEAPON), (RoomCard) solution.get(TypeOfCard.ROOM));
    }

    /**
     * Restores the initial state.
     */
    public void reset() {
        this.game = Optional.empty();
    }

    private void checkState() {
        Preconditions.checkState(this.game.isPresent());
        final Player currentPlayer = this.game.get().getCurrentPlayer();
        Preconditions.checkState(currentPlayer.getType().equals(TypeOfPlayer.AI),
                "Current player is not controlled by AI");
    }
}