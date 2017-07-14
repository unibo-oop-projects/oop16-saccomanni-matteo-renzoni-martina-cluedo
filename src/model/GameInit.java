package model;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import model.board.Board;
import model.board.BoardBuilder;
import model.cards.Card;
import model.cards.Solution;
import model.cards.SolutionImpl;
import model.player.Player;
import model.player.AIPlayer;
import model.player.HumanPlayer;
import utilities.enumerations.BoardType;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.Room;
import utilities.enumerations.RoomCard;
import utilities.enumerations.TypeOfPlayer;
import utilities.enumerations.WeaponCard;

/**
 * Singleton that initializes a new game or load a previous one.
 */
public final class GameInit {

    private static final GameInit SINGLETON = new GameInit();

    private boolean alreadyInitialized;
    private static final int MIN_PLAYERS = 3;
    private static final int MAX_PLAYERS = 6;

    private GameInit() {
        reset();
    }

    /**
     * Returns the singleton.
     * 
     * @return the singleton
     */
    public static GameInit getInstance() {
        return SINGLETON;
    }

    /**
     * Setups everything in order to start a new game.
     * 
     * @param players
     *            a map containing the list of players (each player represents a
     *            character) and the type of player (if it's controlled by a
     *            human or by an AI)
     * @return a model already initialized
     * @throws IOException
     *             when can't load the board initialization file
     */
    public Model initGame(final Map<CharacterCard, TypeOfPlayer> players) throws IOException {
        if (this.alreadyInitialized) {
            throw new IllegalStateException("IllegalStateException: game already initialized!");
        }
        Objects.requireNonNull(players);
        if (players.size() < MIN_PLAYERS || players.size() > MAX_PLAYERS) {
            throw new IllegalArgumentException("IllegalArgumentException: player number must be between 3 and 6");
        }
        this.alreadyInitialized = true;

        // Board initialization
        final BoardBuilder builder = new BoardBuilder();
        final BoardType selectedBoard = BoardType.DEFAULT_BOARD;
        builder.setWidth(selectedBoard.getWidth()).setHeigth(selectedBoard.getHeight());
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(GameInit.class.getResourceAsStream(selectedBoard.getBoardInitFile())))) {
            String line = reader.readLine();
            while (line != null && !line.equals("###")) { // Read rooms
                final String[] roomDesc = line.split(":");
                final Set<Integer> cells = Arrays.asList(roomDesc[1].split(",")).stream().map(Integer::parseInt)
                        .collect(Collectors.toSet());
                builder.addRoom(Room.valueOf(roomDesc[0]), cells);
                line = reader.readLine();
            }
            while (line != null && !line.equals("###")) { // Read doors
                final String[] cells = line.split(",");
                builder.addDoor(Integer.parseInt(cells[0]), Integer.parseInt(cells[1]));
                line = reader.readLine();
            }
            while (line != null) { // Read trap-doors
                final String[] cells = line.split(",");
                builder.addTrapDoor(Integer.parseInt(cells[0]), Integer.parseInt(cells[1]));
                line = reader.readLine();
            }
        }
        final Board gameBoard = builder.build();

        // Solution initialization
        final List<CharacterCard> characters = CharacterCard.getCharacterCards();
        Collections.shuffle(characters);
        final List<WeaponCard> weapons = WeaponCard.getWeaponCards();
        Collections.shuffle(weapons);
        final List<RoomCard> rooms = RoomCard.getRoomCards();
        Collections.shuffle(rooms);
        final Solution gameSolution = new SolutionImpl(characters.get(0), weapons.get(0), rooms.get(0));

        // Player initialization
        final List<Player> gamePlayers = new ArrayList<>();
        final List<Card> allCards = getAllCards();
        final int cardsPerPlayer = allCards.size() / players.size();
        final int commonCardsNum = allCards.size() % players.size();
        final Set<Card> commonCards = new HashSet<>();
        for (int i = 0; i < commonCardsNum; i++) {
            commonCards.add(allCards.remove(0));
        }
        players.forEach((k, v) -> {
            final Set<Card> playerCards = new HashSet<>(allCards.subList(0, cardsPerPlayer));
            allCards.removeAll(playerCards);
            if (v.equals(TypeOfPlayer.HUMAN)) {
                gamePlayers.add(
                        new HumanPlayer(k, v, gameBoard.getEmptyRoomTile(Room.HALL).get(), playerCards, commonCards));
            } else {
                gamePlayers.add(new AIPlayer(k, v, gameBoard.getEmptyRoomTile(Room.HALL).get(), playerCards,
                        commonCards, players.keySet()));
            }
        });

        final Model model = new ModelImpl(gameBoard, gamePlayers, gameSolution,
                new Random().nextInt(gamePlayers.size()));
        AIManager.getInstance().init(model);
        return model;
    }

    /**
     * Setups everything in order to load a previously saved game.
     * 
     * @param memento
     *            A partial snapshot of a Model's subclass previously saved
     *            internal state
     * @return a model already initialized
     */
    public Model loadGame(final ModelMemento memento) {
        final Model model = new ModelImpl(memento.getGameBoard(), memento.getPlayers(), memento.getSolution(),
                memento.getCurrentPlayer());
        AIManager.getInstance().init(model);
        return model;
    }

    /**
     * Restore the initial state. A new game can be created.
     */
    public void reset() {
        this.alreadyInitialized = false;
        AIManager.getInstance().reset();
    }

    /**
     * Returns a list containing all the cards.
     * 
     * @return a list containing all the cards
     */
    public static List<Card> getAllCards() {
        final List<Card> allCards = new ArrayList<>();
        allCards.addAll(CharacterCard.getCharacterCards());
        allCards.addAll(WeaponCard.getWeaponCards());
        allCards.addAll(RoomCard.getRoomCards());
        return allCards;
    }
}