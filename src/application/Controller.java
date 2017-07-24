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

import javax.swing.Icon;

import com.google.common.base.Optional;
import model.GameInit;
import model.CareMementoTaker;
import model.Model;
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
    private static final Controller SINGLETON = new Controller();
    private Model model = null;
    private ModelMemento meme;
    private boolean vittoria = false;
    private View view;
    private int checkPermission = 0;

    /**
     * Constructor.
     */
    private Controller() {
        this.view = new ViewImpl();
        // this.view.setObserver(this);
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
     *            param to pass at the view
     */
    public void init(String[] args) {
        view.init(args);
    }

    /**
     * Method which returns all the games saved.
     * 
     * @return the list of the games saved.
     */
    List savedGameList() {
        File dir = new File("C:/Users/Marti/Desktop/salvataggi");
        String[] list = dir.list();
        Arrays.sort(list);
        return Arrays.asList(list);
    }

    @Override
    public void switchScene(String nome) {
        if (nome == "UPLOADGAMESCENE") {
            if (savedGameList() != null) {
                Notification.drawUploadDialog(savedGameList());
                this.view.switchScene(nome, savedGameList());
            } else {
                view.drawNotification("There aren't game to upload, create a new one! Click 'NEW GAME'!",
                        IconType.INFO); // cancel.
            }
        } else
            this.view.switchScene(nome);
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
            view.drawNotification("I TURNI SONO: ", IconType.INFO);
            view.drawNotification("It's " + model.getCurrentPlayer().getName() + " turn!", IconType.INFO);
            this.view.switchScene("BOARDSCENE", model.getPlayers()); // non
                                                                     // torna
                                                                     // lista
            this.playGame();
        } catch (IOException e) {
            e.printStackTrace();
            view.drawNotification("You have to select minimum 3 character", IconType.ERROR);
        }
    }

    @Override
    public void quitClick() {
        if (!vittoria) {
            Notification.showExitOption(this);
        }
    }

    public void closeApp() {
        stopMusic();
        System.exit(0);

    }

    @Override
    public void saveClick() {
        try {
            String nameFile = "Cluedo_" + Instant.now();
            nameFile = nameFile.trim();
            nameFile = nameFile.replace(':', '-');
            nameFile = nameFile.substring(0, nameFile.lastIndexOf("."));
            nameFile = "C:/Users/Marti/Desktop/salvataggi/" + nameFile;
            OutputStream file = new FileOutputStream("Cluedo_" + Instant.now());
            OutputStream bstream = new BufferedOutputStream(file);
            ObjectOutputStream ostream = new ObjectOutputStream(bstream);
            ostream.writeObject(CareMementoTaker.getInstance().getMemento());
            ostream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void endTurnClick() {
        model.getCurrentPlayer().setNotes(null, null); // view.getNotes());
        // DEVO FARE UN METODO CHE PRENDERA' COME PARAMETRO CERTE COSE DAL
        // TACQUINO DELLA VIEW. PASSATE ATTRAVERSO GETNOTES.
        try {
            model.nextTurn();
            view.setCurrentPlayer(model.getCurrentPlayer());
            view.drawNotification("It's " + model.getCurrentPlayer().getName().toString() + "turn!", IconType.INFO);
            playGame();
        } catch (Exception e) {
            e.printStackTrace();
            view.drawNotification("BASTA I GIOCATORI SONO FINITI QUELLO ATTUALE HA VINTO!", IconType.ERROR);
        }
    }

    @Override
    public void accuseClick(final RoomCard stanza, final WeaponCard arma, final CharacterCard personaggio) {
        if (checkPermission == 1) {
            String str = "";
            boolean win = model.checkSolution(new SolutionImpl(personaggio, arma, stanza));
            if (win) {
                vittoria = true;
                str = "Accusa : vittoria del giocatore" + model.getCurrentPlayer().getName().toString()
                        + " Con le carte: " + stanza + " " + arma + " " + personaggio;
                PlayMusic.getInstance().play("./res/sounds/win.wav", false);
                for (PlayerInfo p : model.getPlayers()) { // questo ciclo li
                                                          // scorre,
                                                          // non

                    p.addHistoryEvent(str);
                }
                // HA VINTO, FINITO DIREI!!

                view.drawNotification(str, IconType.INFO);

            } else {
                str = "Accusa non vinta del  giocatore " + model.getCurrentPlayer().getName().toString()
                        + " Con le carte: " + stanza + " " + arma + " " + personaggio;
                for (PlayerInfo p : model.getPlayers()) {
                    p.addHistoryEvent(str); // forse utile? //get history
                                            // torna
                                            // tutta la storia in lista

                }
                view.refreshHistoryCurrentPlayer(str); // model.getCurrentPlayer().getHistory()
                                                       // gli mettiamo tutta
                                                       // la
                                                       // storia in totale

                model.removePlayer(model.getCurrentPlayer());
                PlayMusic.getInstance().play("./res/sounds/lose.wav", false);

            }

            checkPermission = 0;
            if (win) {
                gameFinished(); // per quel giocatore solo!!
            } else {
                view.drawNotification("You can't accuse now!", IconType.ERROR);
            }
        }
    }

    @Override
    public void guessClick(final RoomCard stanza, final WeaponCard arma, final CharacterCard personaggio) {
        if (checkPermission == 1) {
            String str = "";
            Optional<utilities.Pair<PlayerInfo, Card>> sol = model
                    .disproveSuspect(new SolutionImpl(personaggio, arma, stanza));
            if (sol.isPresent()) {

                str = "guess : scoperta la carta" + sol.get().getY().getCardType().toString(); // CONTROLLA!
                view.drawNotification(str, IconType.INFO); // mostro la carta
                // scoperta

                PlayerInfo p = model.getCurrentPlayer();
                // aggiorno anche la storia perchè ho appena fatto una guess
                p.addHistoryEvent(str + "appartenente al giocatore " + sol.get().getX().getName().toString());
                // sugli optional per prendere la card devi fare una get() e
                // ottieni
                // la card,
                // poi ci applichi i metodi della card
                view.refreshHistoryCurrentPlayer(
                        str + "appartenente al giocatore " + sol.get().getX().getName().toString());

                // il giocatore che mi ha mostrato la carta:
                sol.get().getX().addHistoryEvent("guessClick : al giocatore " + model.getCurrentPlayer()
                        + "è stata mostrata la carta " + sol.get().getY().toString());
                // sugli optional per prendere la card devi fare una get() e
                // ottieni
                // la card,
                // poi ci applichi i metodi della card

                for (PlayerInfo ps : model.getPlayers()) {
                    if (ps != model.getCurrentPlayer() && ps != sol.get().getX()) {
                        ps.addHistoryEvent("guess : il giocatore " + model.getCurrentPlayer().getName().toString()
                                + " ha fatto una  ipotesi  Con le carte: " + stanza + " " + arma + " " + personaggio
                                + " al giocatore " + sol.get().getX().getName().toString()); // forse
                                                                                             // utile?

                        // DEVO RIPASSARE GLI UTENTI PER AGGIORNARE IL TACQUINO
                        // -->
                        // PER L'IA DIFFERENTE!!
                        // dovrò passargli qualcosa come parametro che le faccia
                        // capire qualcosa di logica del gioco.

                    }

                }

            }
            // la storia va aggiornata da tutti durante tutti i turni. TUTTO.
            // l'IA aggiorna "da sola" anche mentre giocano gli altri.
            else {
                // non si è ottenuta alcuna carta
                view.drawNotification("nessuna carta ottenuta", IconType.INFO); // mostro
                // la
                // carta
                // scoperta
                // aggiorno anche la storia perchèp ho appena fatto una guess
                str = "guess : Nessuna risposta ottenuta per il giocatore "
                        + model.getCurrentPlayer().getName().toString() + " ha fatto una  ipotesi  Con le carte: "
                        + stanza + " " + arma + " " + personaggio;
                for (PlayerInfo p : model.getPlayers()) {
                    p.addHistoryEvent(str);

                    // la storia va aggiornata da tutti durante tutti i turni.
                    // TUTTO.
                    // l'IA aggiorna "da sola" anche mentre giocano gli altri.

                }
                view.refreshHistoryCurrentPlayer(str);

            }
            checkPermission = 0;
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
        if (!vittoria) {
            view.showExitSave();
        }
    }

    private void playGame() {
        int dado;
        PlayerInfo pAttual;
        pAttual = model.getCurrentPlayer(); // mi restituisce il giocatore a cui
                                            // tocca successivo (ha detto che se
                                            // è opzionale va il .get();)

        checkPermission = 1;

        if (!vittoria) {
            pAttual = model.getCurrentPlayer();
            dado = model.rollDices();
            view.drawNotification("Dice result: " + dado, IconType.DICE);
            Set<RoomCard> stanze = model.getReachableRooms(dado);
            if (pAttual.getType() == PlayerType.AI) {

                // se è una IA devo seguire con i metodi della ia.
                RoomCard room = model.getAIManager().chooseDestination(dado);
                // IA NOTA BENE.
                // gli passiamo il giocatore attuale, che quindi all'interno ha
                // la sua attuale posizione, le stanze raggiungibili, e il dado
                // avrà delle strategie sue, ma alla view dico comunque di chi è
                // il turno, farà capitare delle cose.

                Position newPosition = model.movePlayer(room, dado);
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
                view.drawNotification("Dice result: " + dado, IconType.DICE);
                view.showReachableRooms(stanze, dado);
                // verranno mostrate le carte a video e si segue su chooseroom,
                // magari si fa la stessa notifica con tutte e due le cose.
            }

        } else {
            view.drawNotification("PARTITA TERMINATA", IconType.INFO);
            this.gameFinished();// se la partita è terminata chiama quit, non
                                // game finisced!!
        }
    }

    @Override
    public void chooseRoom(final RoomCard selectedRoom, final int dado) {
        // se vuole restare in cucina dice la stessa stanza in cui è!!

        Position newPosition = model.movePlayer(selectedRoom, dado);

        view.updatePlayerPosition(model.getCurrentPlayer());
    }

    @Override
    public void resume() {

        // view.showPartiteSalvate(elencopartitesalvate());
        // VEDERE L'ELENCO IN QUALCHE MODO

    }

    @Override
    public void resumeSelectedClick(final String gamename) {
        try {
            InputStream file2 = new FileInputStream(gamename);
            InputStream bstream2 = new BufferedInputStream(file2);
            ObjectInputStream ostream2 = new ObjectInputStream(bstream2);
            meme = CareMementoTaker.getInstance().getMemento();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void giveUp() {
        model.removePlayer(model.getCurrentPlayer());
        endTurnClick();
    }
}
