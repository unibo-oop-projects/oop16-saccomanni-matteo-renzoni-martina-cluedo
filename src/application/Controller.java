package application;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import com.google.common.base.Joiner;
import com.google.common.base.Optional;
import com.google.common.collect.Sets;

import model.GameInit;
import model.CareMementoTaker;
import model.Model;
import model.ModelMemento;
import model.cards.Card;
import model.cards.Solution;
import model.cards.SolutionImpl;
import model.player.PlayerInfo;
import utilities.Pair;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.IconType;
import utilities.enumerations.PlayerType;
import utilities.enumerations.RoomCard;
import utilities.enumerations.WeaponCard;
import view.View;
import view.ViewImpl;
import view.board.BoardScene;
import view.board.Clues;
import view.dialogs.CardsDialog;
import view.dialogs.GuessAccuseDialog;
import view.dialogs.SaveDialog;
import view.dialogs.UploadDialog;

/**
 * Class Controller. This class use Singleton pattern.
 */
public final class Controller implements ViewObserver {

    private static final String SAVING_DIR_PATH = System.getProperty("user.home") + System.getProperty("file.separator")
            + ".cluedo" + System.getProperty("file.separator");
    private static final Controller SINGLETON = new Controller();
    private Model model;
    private final View view;
    private int dado;

    /**
     * Constructor.
     */
    private Controller() {
        this.model = null;
        this.view = new ViewImpl();
        final File dir = new File(SAVING_DIR_PATH);
        if (!dir.exists()) {
            final boolean success = dir.mkdir();
            if (!success) {
                view.drawNotification("Cannot create the folder for saves", IconType.ERROR);
            }
        }
        PlayMusic.getInstance().play("/sounds/song.wav", true);
        dado = 0;
    }

    /**
     * Method that return the only one instance of Controller.
     * 
     * @return instance of Controller.
     */
    public static Controller getController() {
        return SINGLETON;
    }

    /**
     * View initialization, it start the GUI.
     * 
     * @param args
     *            parameter to pass at the view
     */
    public void init(final String... args) {
        view.init(args);
    }

    /**
     * Method which returns the list of saved games.
     * 
     * @return list of saved games.
     */
    private List<String> savedGameList() {
        final File dir = new File(SAVING_DIR_PATH);
        final String[] list = dir.list();
        if (list != null && list.length > 0) {
            Arrays.sort(list);
            return Arrays.asList(list);
        } else {
            return new ArrayList<>();
        }
    }

    @Override
    public void uploadClick() {
        if (!savedGameList().isEmpty()) {
            UploadDialog.getDialog().createUploadDialog(savedGameList());
            // UploadDialog.createUploadDialog(savedGameList());
        } else {
            view.drawNotification("There aren't saved games to resume, create a new one.\nClick the NEW GAME button!",
                    IconType.INFO);
        }
    }

    @Override
    public void guessClick() {
        if (model != null) {
            if (!(model.getCurrentPlayer().canSuspect())) {
                view.drawNotification("You can't make an hypothesis now: you aren't in a room or you "
                        + "have already made an hypothesis during this round", IconType.ERROR);
            } else {
                GuessAccuseDialog.getDialog().createGuessAccuseDialog(true, model.getCurrentPlayer());
                // GuessAccuseDialog.createGuessAccuseDialog(true,
                // model.getCurrentPlayer());
            }
        }
    }

    @Override
    public void accuseClick() {
        if (model != null) {
            if (!(model.getCurrentPlayer().getRoom().isPresent())) {
                view.drawNotification("You can't accuse now: you aren't in a room", IconType.ERROR);
            } else {
                GuessAccuseDialog.getDialog().createGuessAccuseDialog(false, model.getCurrentPlayer());
                // GuessAccuseDialog.createGuessAccuseDialog(false,
                // model.getCurrentPlayer());
            }
        }
    }

    @Override
    public void setupNewGameClick(final Map<CharacterCard, PlayerType> m) {
        try {
            model = GameInit.getInstance().initGame(m);
            final List<CharacterCard> characters = this.model.getPlayers().stream().map(player -> player.getName())
                    .collect(Collectors.toList());
            view.drawNotification(
                    "Players will play according to the following rounds:\n\n" + Joiner.on("\n").join(characters),
                    IconType.INFO);
            for (final PlayerInfo p : model.getPlayers()) {
                p.addHistoryEvent(
                        "Players play according to the following rounds: " + Joiner.on(", ").join(characters));
                p.addHistoryEvent("Your cards are: " + Joiner.on(", ").join(p.getCards()));
                if (!this.model.getCommonCards().isEmpty()) {
                    p.addHistoryEvent("Common cards known to all players are: "
                            + Joiner.on(", ").join(this.model.getCommonCards()));
                }
            }
            this.view.switchScene(model.getPlayers());
            view.updateNextPlayerView(this.model.getCurrentPlayer());
            view.drawNotification("Now it's the turn of " + model.getCurrentPlayer().getName(), IconType.INFO);
            BoardScene.showLeftToolbar(this.model.getCurrentPlayer().getType().equals(PlayerType.HUMAN));
            this.playGame();
        } catch (IllegalArgumentException e) {
            view.drawNotification("You have to select at least 3 characters", IconType.ERROR);
        } catch (IllegalStateException e) {
            view.drawNotification("Game already inizialized", IconType.ERROR);
        } catch (IOException e) {
            view.drawNotification("UKNOWN ERROR", IconType.ERROR);
            e.printStackTrace();
        }
    }

    @Override
    public void quitClick() {
        SaveDialog.getDialog().createSaveDialog();
    }

    @Override
    public void saveClick() {
        if (this.model.getCurrentPlayer().getType().equals(PlayerType.HUMAN)) {
            this.model.getCurrentPlayer().setClues(Clues.getNotes());
            this.model.getCurrentPlayer().setNotes(BoardScene.getTextArea());
        }
        this.model.saveGame();
        String nameFile = "Cluedo_" + Instant.now();
        nameFile = nameFile.trim();
        nameFile = nameFile.replace(':', '-');
        nameFile = nameFile.substring(0, nameFile.lastIndexOf('.'));
        nameFile = SAVING_DIR_PATH + nameFile;
        try {
            final OutputStream file = new FileOutputStream(nameFile);
            final OutputStream bstream = new BufferedOutputStream(file);
            final ObjectOutputStream ostream = new ObjectOutputStream(bstream);
            ostream.writeObject(CareMementoTaker.getInstance().getMemento());
            ostream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void endTurnClick() {
        BoardScene.showLeftToolbar(false);
        try {
            if (this.model.getCurrentPlayer().getType().equals(PlayerType.HUMAN)) {
                this.model.getCurrentPlayer().setClues(Clues.getNotes());
                this.model.getCurrentPlayer().setNotes(BoardScene.getTextArea());
            }
            model.nextTurn();
            view.updateNextPlayerView(model.getCurrentPlayer());
            view.drawNotification("Now it's the turn of " + model.getCurrentPlayer().getName(), IconType.INFO);
            BoardScene.showLeftToolbar(this.model.getCurrentPlayer().getType().equals(PlayerType.HUMAN));
            playGame();
        } catch (Exception e) {
            view.drawNotification(model.getCurrentPlayer().getName() + " wins the game!\n"
                    + "All other players have lost or left the game", IconType.WINNER);
            this.backToMenu();
        }
    }

    /**
     * This method check if the card given for the formal accuse are corrects
     * and show response in view.
     * 
     * @param room
     *            figure the Room where is the Character in the moment of the
     *            accuse which is supposed to be the solution.
     * @param weapon
     *            figure the Weapon which is supposed to be the solution.
     * @param character
     *            figure the Character which is supposed to be the killer.
     */
    public void accuse(final RoomCard room, final WeaponCard weapon, final CharacterCard character) {
        final boolean win = model.checkSolution(new SolutionImpl(character, weapon, room));
        for (final PlayerInfo p : model.getPlayers()) {
            if (p.getName().equals(character)) {
                view.updatePlayerPosition(p);
            }
        }
        if (win) {
            PlayMusic.getInstance().play("/sounds/win.wav", false);
            view.drawNotification(model.getCurrentPlayer().getName() + " has accused and wins the game!"
                    + "\nThe killer was Mario " + character + " with the " + weapon + " in the " + room,
                    IconType.WINNER);
            backToMenu();
        } else {
            PlayMusic.getInstance().play("/sounds/lose.wav", false);
            final String event = model.getCurrentPlayer().getName() + " has accused " + character
                    + " of murder with the " + weapon + " in the " + room + " wrongly and lost the game";
            view.drawNotification(event, IconType.ERROR);
            for (final PlayerInfo p : model.getPlayers()) {
                p.addHistoryEvent(event);
            }
            giveUp();
        }
    }

    /**
     * This method check if the card given for the hypothesis are corrects, show
     * response in view and update history for all the players..
     * 
     * @param s
     *            figure the Room where is the Character in the moment of the
     *            hypothesis.
     * @param a
     *            figure the Weapon on which you want to investigate.
     * @param p
     *            figure the Character on which you want to investigate.
     */
    public void guess(final RoomCard s, final WeaponCard a, final CharacterCard p) {
        String str = "";
        try {
            final Solution guess = new SolutionImpl(p, a, s);
            final Optional<Pair<PlayerInfo, Card>> sol = model.disproveSuspect(guess);
            this.model.getAIManager().collectClue(model.getCurrentPlayer(), guess, sol);
            for (final PlayerInfo player : model.getPlayers()) {
                if (player.getName().equals(p)) {
                    view.updatePlayerPosition(player);
                }
            }
            if (this.model.getCurrentPlayer().getType().equals(PlayerType.HUMAN)) {
                if (sol.isPresent()) {
                    str = sol.get().getX().getName() + " shows you the " + sol.get().getY() + " card";
                    view.drawNotification(str, IconType.INFO);
                } else {
                    view.drawNotification("No one has cards to show you!", IconType.INFO);
                }
            }
            addHistoryGuess(guess, sol);
        } catch (IllegalStateException e) {
            view.drawNotification("You can't imagine a scene of crime other than the current room", IconType.ERROR);
        } catch (Exception e) {
            view.drawNotification("You can't make an hypothesis now", IconType.ERROR);
        }
    }

    private void playGame() {
        final PlayerInfo pAttual = model.getCurrentPlayer();
        if (!model.isOver()) {
            dado = model.rollDices();
            if (pAttual.getType() == PlayerType.AI) {
                final RoomCard r = model.getAIManager().chooseDestination(dado);
                model.movePlayer(r, dado);
                view.updatePlayerPosition(pAttual);
                String aiTurnEvents = pAttual.getName() + " finished the turn.\n";
                if (model.getCurrentPlayer().canSuspect()) {
                    final Solution suspect = model.getAIManager().generateSuspect();
                    guess(suspect.getRoom(), suspect.getWeapon(), suspect.getCharacter());
                    aiTurnEvents += pAttual.getHistory().get(pAttual.getHistory().size() - 1).replaceAll("the.*card",
                            "a card") + ".\n";
                    view.drawNotification(aiTurnEvents, IconType.INFO);
                    if (model.getAIManager().wantToAccuse()) {
                        final Solution sol = model.getAIManager().giveSolution();
                        accuse(sol.getRoom(), sol.getWeapon(), sol.getCharacter());
                    } else {
                        endTurnClick();
                    }
                } else {
                    endTurnClick();
                }
            } else {
                view.showRooms(dado);
            }
        } else {
            view.drawNotification("Game over", IconType.GAMEOVER);
            this.quitClick();
        }
    }

    @Override
    public void chooseRoom(final RoomCard selectedRoom) {
        model.movePlayer(selectedRoom, dado);
        view.updatePlayerPosition(model.getCurrentPlayer());
    }

    @Override
    public void resumeSelectedClick(final String gamename) {
        if (!gamename.equals("")) {
            try {
                final InputStream file2 = new FileInputStream(SAVING_DIR_PATH + gamename);
                final InputStream bstream2 = new BufferedInputStream(file2);
                final ObjectInputStream ostream2 = new ObjectInputStream(bstream2);
                final ModelMemento meme = (ModelMemento) ostream2.readObject();
                ostream2.close();
                model = GameInit.getInstance().loadGame(meme);
                final boolean success = new File(SAVING_DIR_PATH + gamename).delete();
                if (!success) {
                    view.drawNotification("Cannot delete the save file", IconType.ERROR);
                }
                final List<CharacterCard> characters = this.model.getPlayers().stream().map(player -> player.getName())
                        .collect(Collectors.toList());
                view.drawNotification(
                        "Players will play according to the following rounds:\n\n" + Joiner.on("\n").join(characters),
                        IconType.INFO);
                this.view.switchScene(model.getPlayers());
                this.view.updateNextPlayerView(model.getCurrentPlayer());
                view.drawNotification("Now it's the turn of " + model.getCurrentPlayer().getName(), IconType.INFO);
                BoardScene.showLeftToolbar(this.model.getCurrentPlayer().getType().equals(PlayerType.HUMAN));
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            view.drawNotification("You have to select something!", IconType.ERROR);
        }
    }

    @Override
    public void giveUp() {
        final CharacterCard currentCharacter = this.model.getCurrentPlayer().getName();
        view.removePawnPlayer(currentCharacter.toString());
        model.removePlayer(model.getCurrentPlayer());
        for (final PlayerInfo p : model.getPlayers()) {
            p.addHistoryEvent(currentCharacter + " left the game. The cards of " + currentCharacter + " were: "
                    + Joiner.on(", ").join(this.model.getCurrentPlayer().getCards()));
        }
        if (model.getPlayers().size() == 1) {
            model.nextTurn();
            view.updateNextPlayerView(model.getCurrentPlayer());
            PlayMusic.getInstance().play("/sounds/win.wav", false);
            view.drawNotification(model.getCurrentPlayer().getName() + " wins the game!\n"
                    + "All other players have lost or left the game", IconType.WINNER);
            backToMenu();
        } else {
            endTurnClick();
        }
    }

    @Override
    public void showCardsClick() {
        CardsDialog.getDialog()
                .createCardsDialog(Sets.union(model.getCurrentPlayer().getCards(), model.getCommonCards()));
        // CardsDialog.createCardsDialog(Sets.union(model.getCurrentPlayer().getCards(),
        // model.getCommonCards()));
    }

    @Override
    public void backToMenu() {
        if (model != null) {
            model.endGame();
        }
        view.switchScene("MENUSCENE");
    }

    @Override
    public void newGameClick() {
        view.switchScene("SETUPGAME");
    }

    private void addHistoryGuess(final Solution guess, final Optional<Pair<PlayerInfo, Card>> result) {
        for (final PlayerInfo player : model.getPlayers()) {
            String event = this.model.getCurrentPlayer().getName() + " has supposed that the murderer was "
                    + guess.getCharacter() + " with the " + guess.getWeapon() + " in the " + guess.getRoom() + ".\n";
            if (result.isPresent()) {
                event += result.get().getX().getName() + " showed to " + this.model.getCurrentPlayer().getName()
                        + " %card%";
                if (player.equals(this.model.getCurrentPlayer()) || player.equals(result.get().getX())) {
                    event = event.replaceAll("%card%", "the " + result.get().getY()) + " card";
                } else {
                    event = event.replaceAll("%card%", "a card");
                }
            } else {
                event += "Nobody showed him a card";
            }
            event = event.substring(0, 1).toUpperCase(new Locale("en")) + event.substring(1);
            player.addHistoryEvent(event);
            if (player.equals(this.model.getCurrentPlayer())) {
                view.updateHistoryCurrentPlayer(event);
            }
        }
    }
}