package application;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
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
import view.board.BoardScene;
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
    private int dado;

    /**
     * Constructor.
     */
    private Controller() {
        this.view = new ViewImpl();
     //   this.view.setObserver(this);
        PlayMusic.getInstance().play("./res/sounds/song3.wav", true);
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
        final File dir = new File("./res/file/");

        final String[] list = dir.list();
        // System.out.println("letto " + list.length);

        if (list.length > 0) {
            Arrays.sort(list);
            return Arrays.asList(list);
        } else {
            return new ArrayList<>();
        }

    }
   
    @Override
    public void uploadClick() {
        // TODO Auto-generated method stub
       
            if (!savedGameList().isEmpty()) {

                Notification.drawUploadDialog(savedGameList());
            } else {
                view.drawNotification("There aren't game to upload, create a new one! Click 'NEW GAME'!",
                        IconType.INFO);
            }
        
    }
    
    @Override
    public void guessClick(){
        if (model != null) {
            
            
            if (  !(model.getCurrentPlayer().canSuspect())  ) {
                view.drawNotification("non puoi guessare", IconType.ERROR);
               
            }else{
                this.view.switchScene("GUESS");
            }
           
    }
    }

    
    @Override
    public void accuseClick(){
        if (model != null) {
            
            
            if (  !(model.getCurrentPlayer().getRoom().isPresent())  ) {
                view.drawNotification("non puoi acuusare ", IconType.ERROR);
            }else{
                this.view.switchScene("ACCUSE");
            }
           
    }
    }



    /**
     * Method that start a new game.
     * 
     * @param m
     *            list of players selected from the view.
     */
    public void setupNewGameClick(final Map<CharacterCard, PlayerType> m) {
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
            nameFile = "./res/file/" + nameFile;

            System.out.println("salvo su " + nameFile);
            // qui ci arriva, ma poi blocca tutto e non fa pigiare più i
            // pulsanti, non torna a menu scene e non mostra salvataggio
            // completato.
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
        // model.getCurrentPlayer().setNotes(null, null); // view.getNotes());
        // DEVO FARE UN METODO CHE PRENDERA' COME PARAMETRO CERTE COSE DAL
        // TACQUINO DELLA VIEW. PASSATE ATTRAVERSO GETNOTES.
        try {
            model.nextTurn();
           // view.setCurrentPlayer(model.getCurrentPlayer());
            view.drawNotification("It's " + model.getCurrentPlayer().getName().toString() + "turn.", IconType.INFO);
            playGame();
        } catch (Exception e) {
            // non dovrebbe entrare qui, gestito in giveup.
            view.drawNotification("Players are over " + model.getCurrentPlayer() + "it's the winner!", IconType.WINNER);
            view.switchScene("MENUSCENE");
        }
    }

    @Override
    public void accuse(final RoomCard stanza, final WeaponCard arma, final CharacterCard personaggio) {
        Position newPos= new Position(model.getCurrentPlayer().getPosition().getX() + 1 , model.getCurrentPlayer().getPosition().getY());
        //MA SI AGGIORNA LA POSIZIONE DEL PLAYER  PERSONAGGIO QUANDO VIENE ACCUSATO/SOSPETTATO? 
            view.updatePlayerPosition(personaggio.getName().toString(), newPos);
           
        /*
         * QUESTO CONTROLLO VA FATTO PRIMA.. faccio chiamare il metodo passando
         * argomenti nulli, lui fa il controllo se il personaggio è in una
         * stanza oppure no e poi se ha tutti gli argomenti nulli (sicuro la
         * prima volta) ed è in una stanza si apre la schermata per scegliere
         * chi accusare, quando cioò sarà deciso e verrà confermato allora
         * partirà il metodo, il personaggio sarà in una stanza e gli argomenti
         * non saranno nulli --> il gioco funziona
         * 
         * se il personaggio non occupa nessuna stanza drawNotification
         * "non puoi fare l'accusa"
         */

        /*
         * if (getRoom().isPresent()) {
         */ // se il
           // giocatore
           // occupa una
           // stanza
           // allora fai
           // cose
        /*
         * System.out.println("STANZA OCCUPATA" +
         * model.getCurrentPlayer().getRoom()); if (stanza == null || arma ==
         * null || personaggio == null) { switchScene("ACCUSE");
         */
        /*
         * if (checkPermission == 1) { checkPermission = 0;
         */
        String str = "";
        final boolean win = model.checkSolution(new SolutionImpl(personaggio, arma, stanza));
        if (win) {
            vittoria = true;
            str = "Accuse : vittory of the player" + model.getCurrentPlayer().getName().toString() + " with the cards: "
                    + stanza + " " + arma + " " + personaggio;
            PlayMusic.getInstance().play("./res/sounds/win.wav", false);
            view.drawNotification(str, IconType.INFO);
            for (final PlayerInfo p : model.getPlayers()) {
                p.addHistoryEvent(str);
            }
            view.drawNotification(
                    "The player" + model.getCurrentPlayer() + " guessed the solution and win the game! Game is over!",
                    IconType.WINNER);
            view.switchScene("MENUSCENE");
        } else {
            str = "Accuse: lose of the player " + model.getCurrentPlayer().getName().toString() + " with the cards: "
                    + stanza + " " + arma + " " + personaggio;
            view.drawNotification(str, IconType.ERROR);
            PlayMusic.getInstance().play("./res/sounds/lose.wav", false);
            // fa sto suono, non mostra nulla e collassa, non fa più
            // nemmeno cliccare i bottoni...
            // view.drawNotification(str, IconType.ERROR);
            for (final PlayerInfo p : model.getPlayers()) {
                p.addHistoryEvent(str);
            }
            giveUp();
        }

        if (win) {
            gameFinished();
        }
        /*
         * } else { view.drawNotification("You can't accuse now!",
         * IconType.ERROR); }
         */
    }

    @Override
    public void guess(final RoomCard stanza, final WeaponCard arma, final CharacterCard personaggio) {
        // if (model.getCurrentPlayer().canSuspect()) {
        // checkPermission = 0;
        Position newPos= new Position(model.getCurrentPlayer().getPosition().getX() + 1 , model.getCurrentPlayer().getPosition().getY());
    //MA SI AGGIORNA LA POSIZIONE DEL PLAYER  PERSONAGGIO QUANDO VIENE ACCUSATO/SOSPETTATO? 
        view.updatePlayerPosition(personaggio.getName().toString(), newPos);
        
        
        String str = "";
        try {
            
            final Optional<utilities.Pair<PlayerInfo, Card>> sol = model
                    .disproveSuspect(new SolutionImpl(personaggio, arma, stanza));
            if (sol.isPresent()) {
                str = "Hypothesis : descovered card --> " + sol.get().getY().getName().toString()+ " belonging to " + sol.get().getX().getName().toString();
                view.drawNotification(str, IconType.INFO);

                final PlayerInfo p = model.getCurrentPlayer();
                // aggiorno anche la storia perchè ho appena fatto una guess
                p.addHistoryEvent(str);

                view.updateHistoryCurrentPlayer(str);

                // il giocatore che mi ha mostrato la carta:
                sol.get().getX()
                        .addHistoryEvent("Show " + sol.get().getY().toString() + " to " + model.getCurrentPlayer().getName());

                for (final PlayerInfo ps : model.getPlayers()) {
                    if (ps != model.getCurrentPlayer() && ps != sol.get().getX()) {
                        ps.addHistoryEvent("Player " + model.getCurrentPlayer().getName().toString()
                                + "tried to guess the solution with the cards: " + stanza + " " + arma + " "
                                + personaggio + " player " + sol.get().getX().getName().toString()
                                + "showed him a card");

                        // DEVO RIPASSARE GLI UTENTI PER AGGIORNARE IL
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
                view.updateHistoryCurrentPlayer(str);

            }
        } catch (IllegalStateException e) {
            view.drawNotification("You can't accuse the crime in a room different of the one you are in!",
                    IconType.ERROR);
        } catch (Exception e) {
            view.drawNotification("You can't guess now!", IconType.ERROR);
        }

        /*
         * } else { view.drawNotification("You can't guess now!",
         * IconType.ERROR); }
         */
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
        if(model!= null)
            model.endGame();
        view.switchScene("MENUSCENE");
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

                /*
                 * METODI AI MANAGER
                 * model.getAIManager().chooseDestination(dado);
                 *
                 * model.getAIManager().collectClue(asker, suspect, response);
                 * model.getAIManager().equals(obj);
                 * model.getAIManager().generateSuspect();
                 * model.getAIManager().giveSolution();
                 * model.getAIManager().notify();
                 * model.getAIManager().notifyAll();
                 * model.getAIManager().wait();
                 * model.getAIManager().wait(timeout);
                 * model.getAIManager().wait(timeout, nanos);
                 * model.getAIManager().wantToAccuse();
                 */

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
               // view.setCurrentPlayer(pAttual); // NON SERVE NEWPOSITION PERCHè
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
        System.out.print("scelta " + selectedRoom);
        model.movePlayer(selectedRoom, dado);
        view.updatePlayerPosition(model.getCurrentPlayer().getName().toString(), model.getCurrentPlayer().getPosition());
    }

    @Override
    public void resumeSelectedClick(final String gamename) {
        if (!gamename.equals("")) {
            try {
                final ModelMemento meme;
                final InputStream file2 = new FileInputStream("./res/file/" + gamename);
                final InputStream bstream2 = new BufferedInputStream(file2);
                final ObjectInputStream ostream2 = new ObjectInputStream(bstream2);
                meme = CareMementoTaker.getInstance().getMemento();
                model = new ModelImpl(meme.getGameBoard(), meme.getSolution(), meme.getPlayers(),
                        meme.getCurrentPlayer(), meme.getCommonCards());
                String text = "";
                for (final PlayerInfo p : model.getPlayers()) {
                    text += "\n" + p.getName().toString();
                }
                ostream2.close();
                view.drawNotification("I TURNI SONO  .... " + text, IconType.INFO);
                view.drawNotification("It's " + model.getCurrentPlayer().getName() + " turn.", IconType.INFO);

                this.view.switchScene("BOARDSCENE", model.getPlayers());
                
                this.view.updateNextPlayerView(model.getCurrentPlayer());
                
               
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            view.drawNotification("Non hai selezionato nulla", IconType.ERROR);
        }
    }

    @Override
    public void giveUp() {

        if (model.getPlayers().size() == 2) {

            view.removePawnPlayer(model.getCurrentPlayer());
            model.removePlayer(model.getCurrentPlayer());
            model.nextTurn(); // deve passare al turno successivo, poi mostra
                              // chi ha vinto.
            BoardScene.updateCurrentAvatar(model.getCurrentPlayer().getName().getImagePath());
            // non si sa che cavoli stampa, però appare una dialog, forse è
            // giusto. Tant'è vero che appare il winner background.
            view.drawNotification(
                    model.getCurrentPlayer().getName() + "is the winner! All the others players give up the game.",
                    IconType.WINNER);
            gameFinished();
        } else {

            model.removePlayer(model.getCurrentPlayer());
            endTurnClick();
        }
    }

    @Override
    public void showCardsClick() {
        Notification.createCardsDialog(model.getCurrentPlayer().getCards());
    }

    @Override
    public void backToMenu() {
        // TODO Auto-generated method stub
        if (model!=null) model.endGame();
        view.switchScene("MENUSCENE");
    }

    @Override
    public void newGameClick() {
        // TODO Auto-generated method stub
        view.switchScene("SETUPGAME");
    }



   
}
