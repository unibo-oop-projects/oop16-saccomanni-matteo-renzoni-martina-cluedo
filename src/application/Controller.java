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
import java.util.Set;
import com.google.common.base.Optional;

import javafx.scene.control.Button;
import model.GameInit;
import model.CareMementoTaker;
import model.Model;
import model.ModelImpl;
import model.ModelMemento;
import model.board.Position;
import model.cards.Card;
import model.cards.SolutionImpl;
import model.player.PlayerInfo;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.IconType;
import utilities.enumerations.PlayerType;
import utilities.enumerations.RoomCard;
import utilities.enumerations.WeaponCard;
import view.View;
import view.ViewImpl;
import view.drawwindow.Notification;

/**
 * Class Controller. This class use Singleton pattern.
 *
 */
public final class Controller implements ViewObserver {

    /**
     * Magic number for the dimension of the image.
     */
    public static final int NUM300 = 300;
    private static final Controller SINGLETON = new Controller();
    private Model model;
    private boolean vittoria;
    private final View view;
    private int checkPermission;
    private int dado = 0;

    /**
     * Constructor.
     */
    private Controller() {
        this.view = new ViewImpl();
        this.view.setObserver(this);
        // PlayMusic.getInstance().play("./res/sounds/song3.wav", true);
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
     * Method which returns all the games saved.
     * 
     * @return the list of the games saved.
     */
    private List<String> savedGameList() {
        final File dir = new File("C:/Users/Marti/Desktop/salvataggi");
        final String[] list = dir.list();
        if (list != null) {
            Arrays.sort(list);
            return Arrays.asList(list);
        } else {
            return new ArrayList<>();
        }

    }

    @Override
    public void switchScene(final String name) {
        if (name.equals("UPLOADGAME")) {
            if (savedGameList() != null) {
                Notification.drawUploadDialog(savedGameList());
            } else {
                view.drawNotification("There aren't game to upload, create a new one! Click 'NEW GAME'!",
                        IconType.INFO);
            }
        } else {
            // se il nome non è "UPLOADGAME"
            this.view.switchScene(name);
        }
    }

    @Override
    public void startClick(final Map<CharacterCard, PlayerType> m) {
        this.newGame(m);
    }

    /**
     * Method that start a new game.
     * 
     * @param m
     *            list of players selected from the view.
     */
    public void newGame(final Map<CharacterCard, PlayerType> m) {
        try {
            model = GameInit.getInstance().initGame(m);
            String text = "";
            for (final PlayerInfo p : model.getPlayers()) {
                text += "\n" + p.getName().toString();
            }
            view.drawNotification("I TURNI SONO: " + text, IconType.INFO);
            view.drawNotification("It's " + model.getCurrentPlayer().getName() + " turn.", IconType.INFO);
            this.view.switchScene("BOARDSCENE", model.getPlayers());
            this.playGame();
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            view.drawNotification("You have to select minimum 3 character", IconType.ERROR);
        } catch (IllegalStateException e) {
            e.printStackTrace();
            view.drawNotification("Gioco già iniziato", IconType.ERROR);
        } catch (Exception e) {
            e.printStackTrace();
            view.drawNotification("errore generico non si sa ", IconType.ERROR);
        }
    }

    @Override
    public void quitClick() {
        model.endGame();
        if (!vittoria) {
            Notification.showExitOption(this);
        }
    }

    @Override
    public void closeApp() {
        stopMusic();
    }

    @Override
    public void saveClick() {
        try {
            String nameFile = "Cluedo_" + Instant.now();
            nameFile = nameFile.trim();
            nameFile = nameFile.replace(':', '-');
            nameFile = nameFile.substring(0, nameFile.lastIndexOf('.'));
            nameFile = "C:/Users/Marti/Desktop/salvataggi/" + nameFile;
            final OutputStream file = new FileOutputStream("Cluedo_" + Instant.now());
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
        // model.getCurrentPlayer().setNotes(null, null); // view.getNotes());
        // DEVO FARE UN METODO CHE PRENDERA' COME PARAMETRO CERTE COSE DAL
        // TACQUINO DELLA VIEW. PASSATE ATTRAVERSO GETNOTES.
        try {
            model.nextTurn();
            view.setCurrentPlayer(model.getCurrentPlayer());
            view.drawNotification("It's " + model.getCurrentPlayer().getName().toString() + "turn.", IconType.INFO);
            playGame();
        } catch (Exception e) {
            e.printStackTrace();
            // dovrebbe accorgersi un turno prima
            view.drawNotification("Players are over " + model.getCurrentPlayer() + "it's the winner!", IconType.WINNER);
            view.switchScene("MENUSCENE");
        }
    }

    @Override
    public void accuseClick(final RoomCard stanza, final WeaponCard arma, final CharacterCard personaggio) {
        if (checkPermission == 1) {
            checkPermission = 0;
            String str = "";
            final boolean win = model.checkSolution(new SolutionImpl(personaggio, arma, stanza));
            if (win) {
                vittoria = true;
                str = "Accuse : vittory of the player" + model.getCurrentPlayer().getName().toString()
                        + " with the cards: " + stanza + " " + arma + " " + personaggio;
                PlayMusic.getInstance().play("./res/sounds/win.wav", false);
                view.drawNotification(str, IconType.INFO);
                for (final PlayerInfo p : model.getPlayers()) {
                    p.addHistoryEvent(str);
                }
                view.drawNotification("The player" + model.getCurrentPlayer()
                        + " guessed the solution and win the game! Game is over!", IconType.WINNER);
                view.switchScene("MENUSCENE");
            } else {
                str = "Accuse: lose of the player " + model.getCurrentPlayer().getName().toString()
                        + " with the cards: " + stanza + " " + arma + " " + personaggio;
                PlayMusic.getInstance().play("./res/sounds/lose.wav", false);
                view.drawNotification(str, IconType.ERROR);
                for (final PlayerInfo p : model.getPlayers()) {
                    p.addHistoryEvent(str);
                }
                model.removePlayer(model.getCurrentPlayer());
            }

            if (win) {
                gameFinished();
            } 
        }else {
            view.drawNotification("You can't accuse now!", IconType.ERROR);
        }
    }

    @Override
    public void guessClick(final RoomCard stanza, final WeaponCard arma, final CharacterCard personaggio) {
        if (checkPermission == 1) {
            checkPermission = 0;
            String str = "";
            try {
                final Optional<utilities.Pair<PlayerInfo, Card>> sol = model
                        .disproveSuspect(new SolutionImpl(personaggio, arma, stanza));
                if (sol.isPresent()) {
                    str = "Hypothesis : descovered card --> " + sol.get().getY().getCardType().toString();
                    view.drawNotification(str, IconType.INFO);

                    final PlayerInfo p = model.getCurrentPlayer();
                    // aggiorno anche la storia perchè ho appena fatto una guess
                    p.addHistoryEvent(str + " belonging to " + sol.get().getX().getName().toString());
                    view.refreshHistoryCurrentPlayer(str + " belonging to " + sol.get().getX().getName().toString());

                    // il giocatore che mi ha mostrato la carta:
                    sol.get().getX()
                            .addHistoryEvent("Show " + sol.get().getY().toString() + " to " + model.getCurrentPlayer());

                    for (final PlayerInfo ps : model.getPlayers()) {
                        if (ps != model.getCurrentPlayer() && ps != sol.get().getX()) {
                            ps.addHistoryEvent("Player " + model.getCurrentPlayer().getName().toString()
                                    + "tried to guess the solution with the cards: " + stanza + " " + arma + " "
                                    + personaggio + " player " + sol.get().getX().getName().toString()
                                    + "showed him a card");

                            // DEVO RIPASSARE GLI UTENTI PER AGGIORNARE IL
                            // TACQUINO
                            // -->
                            // PER L'IA DIFFERENTE!!
                            // dovrò passargli qualcosa come parametro che le
                            // faccia
                            // capire qualcosa di logica del gioco.

                        }

                    }
                    // la storia va aggiornata da tutti durante tutti i turni.
                    // TUTTO.
                    // l'IA aggiorna "da sola" anche mentre giocano gli altri.
                } else {

                    // non si è ottenuta alcuna carta
                    view.drawNotification("No one had cards to show you!", IconType.INFO);
                    str = "Hypothesis: No one had cards to show to " + model.getCurrentPlayer().getName().toString()
                            + " he did an hypothesis with the cards: " + stanza + " " + arma + " " + personaggio;
                    // a tutti la stessa frase..
                    for (final PlayerInfo p : model.getPlayers()) {
                        p.addHistoryEvent(str);

                        // la storia va aggiornata da tutti durante tutti i
                        // turni.
                        // TUTTO.
                        // l'IA aggiorna "da sola" anche mentre giocano gli
                        // altri.

                    }
                    view.refreshHistoryCurrentPlayer(str);

                }
            } catch (IllegalStateException e) {

            }

        } else {
            view.drawNotification("You can't guess now!", IconType.ERROR);
        }
    }

    @Override
    public void startMusic() {
        // TODO Auto-generated method stub

    }

    @Override
    public void stopMusic() {
        // TODO Auto-generated method stub

    }

    @Override
    public void setVolume(final float volume) {
        // TODO Auto-generated method stub

    }

    /**
     * Manage the closing with or without the savege.
     */
    public void gameFinished() {
        switchScene("MENUSCENE");
    }

    private void playGame() {
        PlayerInfo pAttual;
        
        checkPermission = 1;
   
        if (!vittoria) {
            pAttual = model.getCurrentPlayer();
            view.updateNextPlayerView(pAttual);
            dado = model.rollDices();
            // Set<RoomCard> stanze = model.getReachableRooms(dado);
            view.drawNotification("Dice result: " + dado, IconType.YES);
            final Set<RoomCard> stanze = model.getReachableRooms(dado);
            if (pAttual.getType() == PlayerType.AI) {

                // se è una IA devo seguire con i metodi della ia.

                // final RoomCard room =
                // model.getAIManager().chooseDestination(dado);

                // IA NOTA BENE.
                // gli passiamo il giocatore attuale, che quindi all'interno ha
                // la sua attuale posizione, le stanze raggiungibili, e il dado
                // avrà delle strategie sue, ma alla view dico comunque di chi è
                // il turno, farà capitare delle cose.

                // Position newPosition = model.movePlayer(room, dado);

                // ^^ in questya funzione si cambieranno le coordinare del
                // giocatore in base alla decisione presa e inoltre le nuove
                // coordinate mi vengono restituite
                // POSITION PERCHè? DIPENDE DA COME AVETE SALVATO DENTRO AL
                // PLAYER LE COORDINATE, CON CHE TIPO,
                // SE HAI USATO UN PAIR<INT,INT> ALLORA AL POST DI CLASSE
                // POSITION CI SARà PAIR<INT,INT>
                view.setCurrentPlayer(pAttual); // NON SERVE NEWPOSITION PERCHè
                                                // IN PATTUAL L'HAI GIà OTTENUTA
                                                // MODIFICATA LA POSIZIONE

                // ALTRI METODI CHE RIGUARDANO L'IA --> li scrivo qui

            } else {
                // view.drawNotification("Dice result: " + dado, IconType.DICE);
                view.showReachableRooms(stanze, dado);
                // verranno mostrate le carte a video e si segue su chooseroom,
                // magari si fa la stessa notifica con tutte e due le cose.
            }

        } else {
            view.drawNotification("PARTITA TERMINATA", IconType.GAMEOVER);
            this.quitClick();
        }
    }

    @Override
    public void chooseRoom(final RoomCard selectedRoom) {
        // se vuole restare in cucina dice la stessa stanza in cui è!!

        // final Position newPosition = model.movePlayer(selectedRoom, dado);
        final Position newPosition = model.movePlayer(selectedRoom, dado);
        view.updatePlayerPosition(model.getCurrentPlayer());
    }

    @Override
    public void resumeSelectedClick(final String gamename) {
        try {
            final ModelMemento meme;
            final InputStream file2 = new FileInputStream("C:/Users/Marti/Desktop/salvataggi/" + gamename);
            final InputStream bstream2 = new BufferedInputStream(file2);
            final ObjectInputStream ostream2 = new ObjectInputStream(bstream2);
            meme = CareMementoTaker.getInstance().getMemento();
            model = new ModelImpl(meme.getGameBoard(), meme.getSolution(), meme.getPlayers(), meme.getCurrentPlayer(),
                    meme.getCommonCards());
            String text = "";
            for (final PlayerInfo p : model.getPlayers()) {
                text += "\n" + p.getName().toString();
            }
            ostream2.close();
            view.drawNotification("I TURNI SONO  .... " + text, IconType.INFO);
            view.drawNotification("It's " + model.getCurrentPlayer().getName() + " turn.", IconType.INFO);
            this.view.switchScene("BOARDSCENE", model.getPlayers());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void giveUp() {
        /*
         * if (model.getPlayers().size() == 2) {
         * model.removePlayer(model.getCurrentPlayer()); model.nextTurn();
         * view.drawNotification("The winner is: " + model.getCurrentPlayer(),
         * IconType.WINNER); gameFinished(); } else {
         */
        model.removePlayer(model.getCurrentPlayer());
        endTurnClick();
        /* } */
    }

    @Override
    public void showCardsClick() {
       Notification.createCardsDialog(model.getCurrentPlayer().getCards());
    }

}
