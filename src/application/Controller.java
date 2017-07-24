package application;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.time.Instant;
import java.util.Map;
import java.util.Set;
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
import utilities.enumerations.PlayerType;
import utilities.enumerations.RoomCard;
import utilities.enumerations.WeaponCard;
import view.View;
import view.ViewImpl;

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

    /**
     * Constructor.
     */
    private Controller() {
        this.view = new ViewImpl();
        this.meme = null; // DEVE ESSERE INIZIALIZZATO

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
            this.playGame();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    @Override
    public void quit() {
        stopMusic();
        System.exit(0); // si chiude l'applicazione
    }

    @Override
    public void saveClick() {
        try {
            OutputStream file = new FileOutputStream("Cluedo_" + Instant.now()); // nome
                                                                                 // fittizzio
                                                                                 // alla
                                                                                 // partita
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
        // salvataggio del tacquino
        model.getCurrentPlayer().setNotes(null, null); // view.getNotes());
        // DEVO FARE UN METODO CHE PRENDERA' COME PARAMETRO CERTE COSE DAL
        // TACQUINO DELLA VIEW. PASSATE ATTRAVERSO GETNOTES.
        model.nextTurn();
        view.setCurrentPlayer(model.getCurrentPlayer());
        view.drawNotification("tocca a " + model.getCurrentPlayer().getName().toString());

        playGame();
    }

    @Override
    public void accuseClick(final RoomCard stanza, final WeaponCard arma, final CharacterCard personaggio) {
        view.disableAccuse();
        view.disableGuess();

        String str = "";
        boolean win = model.checkSolution(new SolutionImpl(personaggio, arma, stanza));
        if (win) {
            vittoria = true;
            str = "Accusa : vittoria del giocatore" + model.getCurrentPlayer().getName().toString() + " Con le carte: "
                    + stanza + " " + arma + " " + personaggio;
            PlayMusic.getInstance().play("./res/sounds/win.wav", false);
            for (PlayerInfo p : model.getPlayers()) { // questo ciclo li scorre,
                                                      // non
                // serve che nel metodo
                // addHistoryEvent gli passo
                // il player
                p.addHistoryEvent(str);

            }

            view.refreshHistoryCurrentPlayer(str); // CONTROLLA BENE COSA CI
                                                   // ENTRA.. NON SONO SICURA!
            // aggiunge tutta la storia? sennò ci vuole il metodo del model che
            // passa tutta la storia

            view.drawNotification(str); // mostro la carta scoperta
        } else {
            str = "Accusa non vinta del  giocatore " + model.getCurrentPlayer().getName().toString() + " Con le carte: "
                    + stanza + " " + arma + " " + personaggio;
            for (PlayerInfo p : model.getPlayers()) {
                p.addHistoryEvent(str); // forse utile? //get history torna
                                        // tutta la storia in lista

            }
            view.refreshHistoryCurrentPlayer(str); // gli mettiamo tutta la
                                                   // storia in totale

            /*
             * view.showNotes("accuse : vittoria del giocatore" +
             * model.getCurrentPlayer().getName().toString() ); //mostro la
             * carta scoperta //aggiorno anche la storia perchèp ho appena fatto
             * una guess model.updateHistory("accuse : vittoria del giocatore" +
             * model.getCurrentPlayer().getName().toString() );
             */
            // COSA SUCCEDE QUANDO UN GIOCATORE ACCUSA E NON INDOVINA?????

            model.removePlayer(model.getCurrentPlayer()); // --> GESTIONE DELLE
                                                          // CARTE INTERNA A
                                                          // QUESTA
            // --> FARE IN MODO CHE ADESSO CHIAMANDO IL CURRRENT PLAYER SI
            // OTTENGA NULL CON OPTIONAL
            // --> FATEGLI FINIRE COMUNQUE IL TURNO
            PlayMusic.getInstance().play("./res/sounds/lose.wav", false);

        }

        if (win) {
            gameFinished();
        }
    }

    @Override
    public void guessClick(final RoomCard stanza, final WeaponCard arma, final CharacterCard personaggio) {
        view.disableAccuse();
        view.disableGuess();

        String str = "";
        Optional<utilities.Pair<PlayerInfo, Card>> sol = model
                .disproveSuspect(new SolutionImpl(personaggio, arma, stanza));
        if (sol.isPresent()) {

            str = "guess : scoperta la carta" + sol.get().getY().getCardType().toString(); // CONTROLLA!
            view.drawNotification(str); // mostro la carta scoperta

            PlayerInfo p = model.getCurrentPlayer();
            // aggiorno anche la storia perchè ho appena fatto una guess
            p.addHistoryEvent(str + "appartenente al giocatore " + sol.get().getX().getName().toString());
            // sugli optional per prendere la card devi fare una get() e ottieni
            // la card,
            // poi ci applichi i metodi della card
            view.refreshHistoryCurrentPlayer(
                    str + "appartenente al giocatore " + sol.get().getX().getName().toString());

            PlayerInfo show = sol.get().getX();
            // il giocatore che mi ha mostrato la carta:
            show.addHistoryEvent("guessClick : al giocatore " + model.getCurrentPlayer() + "è stata mostrata la carta "
                    + sol.get().getY().toString());
            // sugli optional per prendere la card devi fare una get() e ottieni
            // la card,
            // poi ci applichi i metodi della card

            for (PlayerInfo ps : model.getPlayers()) {
                if (ps != model.getCurrentPlayer() && ps != sol.get().getX()) {
                    ps.addHistoryEvent("guess : il giocatore " + model.getCurrentPlayer().getName().toString()
                            + " ha fatto una  ipotesi  Con le carte: " + stanza + " " + arma + " " + personaggio
                            + " al giocatore " + sol.get().getX().getName().toString()); // forse
                                                                                         // utile?
                }

                // DEVO RIPASSARE GLI UTENTI PER AGGIORNARE IL TACQUINO --> PER
                // L'IA DIFFERENTE!!
                // dovrò passargli qualcosa come parametro che le faccia capire
                // qualcosa di logica del gioco.
            }

        }
        // la storia va aggiornata da tutti durante tutti i turni. TUTTO.
        // l'IA aggiorna "da sola" anche mentre giocano gli altri.
        else {
            // non si è ottenuta alcuna carta
            view.drawNotification("nessuna carta ottenuta"); // mostro la carta
                                                             // scoperta
            // aggiorno anche la storia perchèp ho appena fatto una guess
            str = "guess : Nessuna risposta ottenuta per il giocatore " + model.getCurrentPlayer().getName().toString()
                    + " ha fatto una  ipotesi  Con le carte: " + stanza + " " + arma + " " + personaggio;
            for (PlayerInfo p : model.getPlayers()) {
                p.addHistoryEvent(str);
            }
            view.refreshHistoryCurrentPlayer(str);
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

    // NON VA IN VIEW OBSERVER? PERCHE'? CONTROLLA!
    public void gameFinished() {
        if (!vittoria)
            view.showExitSave(); // se preme salva, va su saveClick, se preme
                                 // no,va su quit

    }

    private void playGame() {
        view.enableButtonsGuessAccused();
        int dado;
        PlayerInfo pAttual;
        pAttual = model.getCurrentPlayer(); // mi restituisce il giocatore a cui
                                            // tocca successivo (ha detto che se
                                            // è opzionale va il .get();)

        if (!vittoria) {

            dado = model.rollDices();
            view.drawNotification("DADO LANCIATO:  hai fatto " + dado);
            // così però lo fa di default è da mettere in un'altro metodo
            // rollDice, se il giocatore può anche non muoversi!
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

            } else { // seguo con i metodi dell'umano.
                view.showReachableRooms(stanze, dado); // di default --> opzione
                                                       // anche di rimanere
                                                       // fermo!!!!!!!!!!!!!!!!

                /*
                 * NELLA VIEW A UN CERTO PUNTO, UNA VOLTA SELEZIONATA LA STANZA
                 * CI SARà UN OK-STANZA E NELL'ACTIONPERFORMED DEL CLICK DI QUEL
                 * BUTTONE DI INVIO DELLA STANZA, CI SARà L'INVOCAZIONE DEL
                 * METODO chooseRoom(roomCard, dado)
                 * 
                 * 
                 * il codice di questa funzione prosegue quindi nel funzione
                 * chooseRoom
                 */
            }

        } else {

            // NON DOVREBBE ENTRARE MAI QUI DENTRO PERCHè è IL CASO IN CUI NON
            // C'è PIù ALCUN GIOCATORE IN PARTITA O QUALCUNO HA VINTO,
            // FATE UNA DIALOG FINE PARTITA
            view.drawNotification("PARTITA TERMINATA");
            this.gameFinished();
        }
    }

    // CHIEDI A SACCO, ULTIMA COSA CONTROLLER.
    @Override
    public void chooseRoom(RoomCard selectedRoom, int dado) {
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
    public void resumeSelectedClick(String roomname) {
        /* CARICARE UNA PARTITA VECCHIA */
        try {
            InputStream file2 = new FileInputStream(roomname);
            InputStream bstream2 = new BufferedInputStream(file2);
            ObjectInputStream ostream2 = new ObjectInputStream(bstream2);
            meme = CareMementoTaker.getInstance().getMemento(); // NON SO SE
                                                                // FUNZIONA
                                                                // GIUSTO

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void giveUp() {
        model.removePlayer(model.getCurrentPlayer()); // --> GESTIONE DELLE
                                                      // CARTE INTERNA A QUESTA
        // abbiamo già deciso che la distribuzione delle carte del giocatore
        // uscito la fa il model
        endTurnClick();
    }
}
