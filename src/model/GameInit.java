package model;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import model.board.Board;
import model.board.BoardBuilder;
import utilities.enumerations.BoardType;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.RoomCard;
import utilities.enumerations.TypeOfPlayer;

/**
 * Singleton that initializes a new game or load a previous one.
 */
public final class GameInit {

    private static final GameInit SINGLETON = new GameInit();

    private boolean alreadyInitialized;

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
     * @param selectedBoard
     *            the board that will be used for this new game
     * @return a model already initialized
     * @throws IOException
     *             when can't load the board initialization file
     */
    public Model initGame(final Map<CharacterCard, TypeOfPlayer> players, final BoardType selectedBoard)
            throws IOException {
        if (this.alreadyInitialized) {
            throw new IllegalStateException("IllegalStateException: game already initialized!");
        }
        Objects.requireNonNull(players);
        this.alreadyInitialized = true;

        // Board initialization
        final BoardBuilder builder = new BoardBuilder();
        builder.setHeigth(selectedBoard.getHeigth()).setWidth(selectedBoard.getWidth());
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(GameInit.class.getResourceAsStream(selectedBoard.getBoardInitFile())))) {
            String line = reader.readLine();
            while (line != null && !line.equals("###")) { // Read rooms
                final String[] roomDesc = line.split(":");
                final Set<Integer> cells = Arrays.asList(roomDesc[1].split(",")).stream().map(Integer::parseInt)
                        .collect(Collectors.toSet());
                builder.addRoom(RoomCard.valueOf(roomDesc[0]), cells);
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

        // Players initialization
        // TODO

        final Model model = new ModelImpl(gameBoard);
        AIManager.getInstance().init(model);
        return null;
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
        return null;
    }

    private void reset() {
        this.alreadyInitialized = false;
    }
}
