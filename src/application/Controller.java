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
import java.util.Map;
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
    private boolean vittoria;
    private final View view;
    private int dado;

    /**
     * Constructor.
     */
    private Controller() {
        this.view = new ViewImpl();
        final File dir = new File(SAVING_DIR_PATH);
        if (!dir.exists()) {
            final boolean success = dir.mkdir();
            if (!success) {
                view.drawNotification("Can't create savings folder!", IconType.ERROR);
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
            //UploadDialog.createUploadDialog(savedGameList());
        } else {
            view.drawNotification("There aren't games to rescue, create a new one! Click 'NEW GAME'!", IconType.INFO);
        }
    }

    @Override
    public void guessClick() {
        if (model != null) {
            if (!(model.getCurrentPlayer().canSuspect())) {
                view.drawNotification("You can't do an hypotesis now because you aren't in a room.", IconType.ERROR);
            } else {
                GuessAccuseDialog.getDialog().createGuessAccuseDialog(true, model.getCurrentPlayer());
                //GuessAccuseDialog.createGuessAccuseDialog(true, model.getCurrentPlayer());
            }
        }
    }

    @Override
    public void accuseClick() {
        if (model != null) {
            if (!(model.getCurrentPlayer().getRoom().isPresent())) {
                view.drawNotification("You can't accuse now because you aren't in a room.", IconType.ERROR);
            } else {
                GuessAccuseDialog.getDialog().createGuessAccuseDialog(false, model.getCurrentPlayer());
                //GuessAccuseDialog.createGuessAccuseDialog(false, model.getCurrentPlayer());
            }
        }
    }

    @Override
    public void setupNewGameClick(final Map<CharacterCard, PlayerType> m) {
        try {
            model = GameInit.getInstance().initGame(m);
            String text = "";
            for (final PlayerInfo p : model.getPlayers()) {
                text += "\n" + p.getName();
            }
            view.drawNotification("TURNS: " + text, IconType.INFO);
            view.drawNotification("It's " + model.getCurrentPlayer().getName() + " turn.", IconType.INFO);
            this.view.switchScene(model.getPlayers());
            this.playGame();
        } catch (IllegalArgumentException e) {
            view.drawNotification("You have to select minimum 3 character.", IconType.ERROR);
        } catch (IllegalStateException e) {
            view.drawNotification("Game already inizialized.", IconType.ERROR);
        } catch (IOException e) {
            view.drawNotification("Error.", IconType.ERROR);
            e.printStackTrace();
        }
    }

    @Override
    public void quitClick() {
        if (!vittoria) {
            SaveDialog.getDialog().createSaveDialog();
            //SaveDialog.createSaveDialog();
        }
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
        try {
            if (this.model.getCurrentPlayer().getType().equals(PlayerType.HUMAN)) {
                this.model.getCurrentPlayer().setClues(Clues.getNotes());
                this.model.getCurrentPlayer().setNotes(BoardScene.getTextArea());
            }
            model.nextTurn();
            view.drawNotification("It's " + model.getCurrentPlayer().getName() + " turn.", IconType.INFO);
            playGame();
        } catch (Exception e) {
            view.drawNotification("Players are over " + model.getCurrentPlayer().getName() + " it's the winner!",
                    IconType.WINNER);
            this.backToMenu();
        }
    }

    /**
     * This method check if the card given for the formal accuse are corrects
     * and show response in view.
     * 
     * @param stanza
     *            figure the Room where is the Character in the moment of the
     *            accuse which is supposed to be the solution.
     * @param arma
     *            figure the Weapon which is supposed to be the solution.
     * @param personaggio
     *            figure the Character which is supposed to be the killer.
     */
    public void accuse(final RoomCard stanza, final WeaponCard arma, final CharacterCard personaggio) {
        final boolean win = model.checkSolution(new SolutionImpl(personaggio, arma, stanza));
        for (final PlayerInfo p : model.getPlayers()) {
            if (p.getName().equals(personaggio)) {

                view.updatePlayerPosition(p);
            }
        }
        if (win) {
            vittoria = true;
            for (final PlayerInfo p : model.getPlayers()) {
                p.addHistoryEvent("Accuse : vittory of the player" + model.getCurrentPlayer().getName()
                        + " with the cards: " + stanza + " " + arma + " " + personaggio);
            }
            PlayMusic.getInstance().play("/sounds/win.wav", false);
            view.drawNotification("The player" + model.getCurrentPlayer().getName()
                    + " guessed the solution and win the game! Game is over!", IconType.WINNER);
            this.backToMenu();
        } else {
            PlayMusic.getInstance().play("/sounds/lose.wav", false);
            final String str = "Accuse: lose of the player " + model.getCurrentPlayer().getName() + " with the cards: "
                    + stanza + " " + arma + " " + personaggio;
            view.drawNotification(str, IconType.ERROR);
            for (final PlayerInfo p : model.getPlayers()) {
                p.addHistoryEvent(str);
            }
            giveUp();
        }
        if (win) {
            gameFinished();
        }
    }

    /**
     * This method check if the card given for the hipotesy are corrects, show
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
            if (sol.isPresent()) {
                str = "Hypothesis : descovered card --> " + sol.get().getY() + " belonging to "
                        + sol.get().getX().getName();
                view.drawNotification(str, IconType.INFO);

                final PlayerInfo player = model.getCurrentPlayer();
                player.addHistoryEvent(str);
                view.updateHistoryCurrentPlayer(str);

                // il giocatore che mi ha mostrato la carta:
                sol.get().getX()
                        .addHistoryEvent("You show " + sol.get().getY() + " to " + model.getCurrentPlayer().getName());

                for (final PlayerInfo ps : model.getPlayers()) {
                    if (ps != model.getCurrentPlayer() && ps != sol.get().getX()) {
                        ps.addHistoryEvent("Player " + model.getCurrentPlayer().getName()
                                + "tried to guess the solution with the cards: " + s + " " + a + " " + p + " player "
                                + sol.get().getX().getName() + "showed him a card");
                    }
                }
            } else {
                view.drawNotification("No one had cards to show you!", IconType.INFO);
                str = "Hypothesis: No one had cards to show to " + model.getCurrentPlayer().getName()
                        + " he did an hypothesis with the cards: " + s + " " + a + " " + p;
                // a tutti la stessa frase..
                for (final PlayerInfo player : model.getPlayers()) {
                    player.addHistoryEvent(str);
                }
                view.updateHistoryCurrentPlayer(str);
            }
        } catch (IllegalStateException e) {
            view.drawNotification("You can't accuse the crime in a room different of the one you are in!",
                    IconType.ERROR);
        } catch (Exception e) {
            view.drawNotification("You can't guess now!", IconType.ERROR);
        }
    }

    /**
     * Manage the end of the game.
     */
    public void gameFinished() {
        this.backToMenu();
    }

    private void playGame() {
        final PlayerInfo pAttual = model.getCurrentPlayer();
        if (!vittoria) {
            view.updateNextPlayerView(pAttual);
            dado = model.rollDices();
            if (pAttual.getType() == PlayerType.AI) {
                final RoomCard r = model.getAIManager().chooseDestination(dado);
                model.movePlayer(r, dado);
                view.updatePlayerPosition(model.getCurrentPlayer());
                Solution sol = null;
                if (model.getCurrentPlayer().canSuspect()) {
                    sol = model.getAIManager().generateSuspect();
                    final Optional<Pair<PlayerInfo, Card>> card = model.disproveSuspect(sol);
                    for (final PlayerInfo p : model.getPlayers()) {
                        view.updatePlayerPosition(p);
                    }
                    final String strAI = "The AI player: " + model.getCurrentPlayer().getName();
                    if (card.isPresent()) {
                        view.drawNotification(strAI + " have done an hipotesy with the cards: " + sol.getRoom() + ", "
                                + sol.getCharacter() + ", " + sol.getWeapon() + ".\n" + card.get().getX().getName()
                                + " show him a card.", IconType.INFO);
                    } else {
                        view.drawNotification(strAI + " have done an hipotesy with the cards: " + sol.getRoom() + ", "
                                + sol.getCharacter() + ", " + sol.getWeapon() + ". \nNo one ad cards to show him.",
                                IconType.INFO);
                    }
                    model.getAIManager().collectClue(model.getCurrentPlayer(), sol, card);
                    if (model.getAIManager().wantToAccuse()) {
                        sol = model.getAIManager().giveSolution();
                        final boolean result = model.checkSolution(sol);
                        for (final PlayerInfo p : model.getPlayers()) {
                            view.updatePlayerPosition(p);
                        }
                        if (result) {
                            PlayMusic.getInstance().play("/sounds/win.wav", false);
                            view.drawNotification(strAI + " win the game with the cards: " + sol.getRoom() + ", "
                                    + sol.getCharacter() + ", " + sol.getWeapon() + ".", IconType.WINNER);
                            gameFinished();
                        } else {
                            PlayMusic.getInstance().play("/sounds/lose.wav", false);
                            view.drawNotification(
                                    strAI + " tried the final accuse with the cards: " + sol.getRoom() + ", "
                                            + sol.getCharacter() + ", " + sol.getWeapon() + " and lose the game.",
                                    IconType.INFO);
                            giveUp();
                        }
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
            view.drawNotification("PARTITA TERMINATA", IconType.GAMEOVER);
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
                    view.drawNotification("Can't delete rescue file!", IconType.ERROR);
                }
                String text = "";
                for (final PlayerInfo p : model.getPlayers()) {
                    text += "\n" + p.getName();
                }
                view.drawNotification("I TURNI SONO  .... " + text, IconType.INFO);
                view.drawNotification("It's " + model.getCurrentPlayer().getName() + " turn.", IconType.INFO);
                this.view.switchScene(model.getPlayers());
                this.view.updateNextPlayerView(model.getCurrentPlayer());
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            view.drawNotification("You have to select something!", IconType.ERROR);
        }
    }

    @Override
    public void giveUp() {
        view.removePawnPlayer(model.getCurrentPlayer().getName().toString());
        model.removePlayer(model.getCurrentPlayer());
        if (model.getPlayers().size() == 1) {
            model.nextTurn();
            BoardScene.updateCurrentAvatar(model.getCurrentPlayer().getName().getImagePath());
            PlayMusic.getInstance().play("/sounds/win.wav", false);
            view.drawNotification(
                    model.getCurrentPlayer().getName() + "is the winner! All the others players give up the game.",
                    IconType.WINNER);
            gameFinished();
        } else {
            endTurnClick();
        }
    }

    @Override
    public void showCardsClick() {
        CardsDialog.getDialog().createCardsDialog(Sets.union(model.getCurrentPlayer().getCards(), model.getCommonCards()));
        //CardsDialog.createCardsDialog(Sets.union(model.getCurrentPlayer().getCards(), model.getCommonCards()));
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
}