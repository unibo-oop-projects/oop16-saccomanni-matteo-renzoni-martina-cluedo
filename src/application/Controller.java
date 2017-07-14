package application;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import model.GameInit;
import model.CareMementoTaker;
import model.Model;
import model.ModelImpl;
import model.ModelMemento;
import model.board.Position;
import model.cards.Card;
import model.cards.Solution;
import model.cards.SolutionImpl;
import model.player.Player;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.Room;
import utilities.enumerations.RoomCard;
import utilities.enumerations.TypeOfPlayer;
import utilities.enumerations.WeaponCard;
import view.View;
import view.ViewImpl;
import utilities.enumerations.BoardType;

/**
 * Class Controller.
 * This class use Singleton pattern.
 *
 */
public final class Controller implements ViewObserver {
    private static final Controller SINGLETON = new Controller();
    private  Model model;
    private final ModelMemento meme;
    private boolean vittoria = false;
    private  View view;
    
    /**
     * Constructor.
     */
    private Controller() {
        this.view = new ViewImpl();
        
        PlayMusic.getInstance().play("./res/sounds/song3.wav", true);
    }

  
    /**
     * Method that return the only one instance of Controller.
     * @return instance of Controller.
     */
    public static Controller getController() {
        return SINGLETON;
    }

    
    public void init(String[] args) {
        view.init(args);
    }
    
    /*
     * L'UTENTE SELEZIONA I PERSONAGGI E LE TIPOLOGIE, CLICCA "OK", LA VIEW INTERCETTA QUESTO CLICK CON UN BUTTONLISTENER,
     *  E NEL METODO ACTIONPERFORMED ESEGUITO AL MOMENTO DEL CLICK , INVOCA IL METODO STARTCLICK COSì CHE IL CONTROLLER 
     *  POSSA ESEGUIRE IL CODICE DELLO START CLICK
     * 
     * IL CONTROLLER NON STAVA PIù FACENDO NULLA, GLI SI ATTIVA IL METODO START CLICK, E QUINDI PRENDE I DATI DALLA VIEW,
     * E INVOCA IL NEWGAME
     * 
     */
    @Override
    public void startClick(final Map<CharacterCard, TypeOfPlayer> m) {
       this.newGame(m);
    }

    /**
     * Method that start a new game.
     * @param l
     *           list of players selected fro the view.
     */
    public void newGame(final Map<CharacterCard, TypeOfPlayer> m) {
        try {
            model= GameInit.getInstance().initGame(m);
            this.playGame();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

    @Override
    public void quit() {
        stopMusic();
        System.exit(0) ;//si chiude l'applicazione
        
    }

    
    @Override
    public void saveClick() {
        // dopo la quit, l'utente vede se vuole uscire senza salvare o se salvare, 
        //se vuole salvare qui dentro si fa il salvataggio
        //si serializza tutta la classe memento
        try {
                OutputStream file = new FileOutputStream ( "Cluedo_"+ Instant.now() ); //nome fittizzio alla partita
                OutputStream bstream = new BufferedOutputStream ( file );
                ObjectOutputStream ostream = new ObjectOutputStream ( bstream );
                ostream.writeObject(CareMementoTaker.getInstance().getMemento());
                ostream.close();
        }catch(Exception e){
                e.printStackTrace();
        }
    }

    
    @Override
    public void endTurnClick() {
        
        //salvataggio del tacquino
        model.updateNotes(model.getCurrentPlayer(), view.getNotes());
   
        model.nextTurn();
        view.setCurrentPlayer(model.getCurrentPlayer()); // + .get() se optional 
        view.drawNotification("tocca a " + model.getCurrentPlayer().getName().toString());
             
        playGame();
    }

    @Override
    public void accuseClick(RoomCard stanza, WeaponCard arma, CharacterCard personaggio) {
        view.disableAccuse();
        view.disableGuess();
        /*
         * dalla view ottengo tre cose: la stanza, l'arma , e il personaggio
         */
        String str="";
        boolean win= model.checkSolution(new SolutionImpl(personaggio,arma,stanza));
        if(win){
            vittoria=true;
            str = "Accusa : vittoria del giocatore" + model.getCurrentPlayer().getName().toString() + " Con le carte: " + stanza +" "+ arma+" "+ personaggio ;
            PlayMusic.getInstance().play("./res/sounds/win.wav", false);
            for( Player p : model.getPlayers()){
                Player.addHistory(str);
               
            }
            
            //agiungiamo nelle note del giocatore dell'attuale turno che ha vinto 
            view.refreshHistoryCurrentPlayer(); //gli mettiamo tutta la storia in totale 
            
             view.drawNotification(str ); //mostro la carta scoperta 
            //aggiorno anche la storia perchèp ho appena fatto una guess

        }
        else{
            str= "Accusa non vinta del  giocatore " + model.getCurrentPlayer().getName().toString()+
                    " Con le carte: "+ stanza +" "+ arma+" "+ personaggio;
            for( Player p : model.getPlayers()){
                Player.addHistory(str); // forse utile? //get history torna tutta la storia in lista

            }
            view.refreshHistoryCurrentPlayer(str); //gli mettiamo tutta la storia in totale 
            
            
             /* view.showNotes("accuse : vittoria del giocatore" + model.getCurrentPlayer().getName().toString() ); //mostro la carta scoperta 
            //aggiorno anche la storia perchèp ho appena fatto una guess
            model.updateHistory("accuse : vittoria del giocatore" + model.getCurrentPlayer().getName().toString() );
            */
            //COSA SUCCEDE QUANDO UN GIOCATORE ACCUSA E NON INDOVINA????? 

            model.removeCurrentPlayer(); //--> GESTIONE DELLE CARTE INTERNA A QUESTA
            //--> FARE IN MODO CHE ADESSO CHIAMANDO IL CURRRENT PLAYER SI OTTENGA NULL CON OPTIONAL 
           //   --> FATEGLI FINIRE COMUNQUE IL TURNO 
            PlayMusic.getInstance().play("./res/sounds/lose.wav", false);

        }
        
        if(win){
            gameFinished();
        }
    }

    @Override
    public void guessClick(RoomCard stanza, WeaponCard arma, CharacterCard personaggio) {
        view.disableAccuse();
        view.disableGuess();
        /*
         * dalla view ottengo tre cose: la stanza, l'arma , e il personaggio
         */
        String str=""; 
        Optional<Pair<Card, Player>> sol= model.disproveSuspect(new SolutionImpl(personaggio,arma,stanza));
        if(sol.isPresent() ){
            
            str= "guess : scoperta la carta" + sol.get().getY().getName().toString() ;
            view.drawNotification(str); //mostro la carta scoperta 
           
            
            //aggiorno anche la storia perchèp ho appena fatto una guess
            model.updateHistory(model.getCurrentPlayer(), str +
                    "appartenente al giocatore "+ sol.get().getX().getName().toString()); //sugli optional per prendere la card devi fare una get() e ottieni la card, e poi ci applichi i metodi della card
            view.refreshHistoryCurrentPlayer(str +
                    "appartenente al giocatore "+ sol.get().getX().getName().toString()); 
            
            
            //il giocatore che mi ha mostrato la carta:
            Player.addHistory((sol.get().getX(), "guessClick : al giocatore " +model.getCurrentPlayer()+
                    "è stata mostrata la carta "+ sol.get().getY().toString()); //sugli optional per prendere la card devi fare una get() e ottieni la card, e poi ci applichi i metodi della card
            
            
            for( Player p : model.getPlayers()){
                if(p != model.getCurrentPlayer() && p!= sol.get().getX()){
                model.updateHistory(p, "guess : il giocatore " + model.getCurrentPlayer().getName().toString()+
                        " ha fatto una  ipotesi  Con le carte: "+ stanza +" "+ arma+" "+ personaggio+ "  al giocatore "+ sol.get().getX().getName().toString()); // forse utile?
                }
                
                //DEVO RIPASSARE GLI UTENTI PER AGGIORNARE IL TACQUINO --> PER L'IA DIFFERENTE!! 
                //dovrò passargli qualcosa come parametro che le faccia capire qualcosa di logica del gioco.
            }
            
        }
        // la storia va aggiornata da tutti durante tutti i turni. TUTTO.
        //l'IA aggiorna "da sola" anche mentre giocano gli altri.
        else{
            //non si è ottenuta alcuna carta
            view.drawNotification("nessuna carta ottenuta"); //mostro la carta scoperta 
            //aggiorno anche la storia perchèp ho appena fatto una guess
            str= "guess : Nessuna risposta ottenuta per il giocatore " + model.getCurrentPlayer().getName().toString()+
                    " ha fatto una  ipotesi  Con le carte: "+ stanza +" "+ arma+" "+ personaggio;
            for( Player p : model.getPlayers()){
                Player.addHistory(str);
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


    public void gameFinished() {
        if(!vittoria)
            view.showExitSave(); //se preme salva, va su saveClick, se preme no,va su quit
        
    }

  /*  @Override
    public void start() {
        //view.initGameView(model.getPlayers()); //disegno del tabellone + POSIZIONE GIOCATORI PASSATO CON LISTA DI PLAYERS
        this.playGame();
    }*/

    private void playGame() {
        view.enableButtonsGuessAccused();
        int dado;
        Player pAttual;
        pAttual= model.getCurrentPlayer(); //mi restituisce il giocatore a cui tocca successivo (ha detto che se è opzionale va il .get();)
       
        if(!vittoria){

           dado= model.rollDices(); 
           view.drawNotification ("DADO LANCIATO:  hai fatto "+ dado) ;
           //così però lo fa di default è da mettere in un'altro metodo rollDice, se il giocatore può anche non muoversi!
           Set<Room> stanze = model.getReachableRooms(dado);
           if (pAttual.getType() == TypeOfPlayer.AI){

               //se è una IA devo seguire con i metodi della ia.
                Room room = model.getAIManager().chooseDestination(dado);//ERRORE nel tipo di ritorno della destinaione della IA.
                //IA NOTA BENE.
                //gli passiamo il giocatore attuale, che quindi all'interno ha la sua attuale posizione, le stanze raggiungibili, e il dado
                //avrà delle strategie sue, ma alla view dico comunque di chi è il turno, farà capitare delle cose.

                Position newPosition= model.movePlayer(room, dado);
                // ^^ in questya funzione si cambieranno le coordinare del giocatore in base alla decisione presa e inoltre le nuove
                //coordinate mi vengono restituite
                //POSITION PERCHè? DIPENDE DA COME AVETE SALVATO DENTRO AL PLAYER LE COORDINATE, CON CHE TIPO, 
                //SE HAI USATO UN PAIR<INT,INT> ALLORA AL POST DI CLASSE POSITION CI SARà PAIR<INT,INT>
                view.setCurrentPlayer(pAttual); // NON SERVE NEWPOSITION PERCHè IN PATTUAL L'HAI GIà OTTENUTA MODIFICATA LA POSIZIONE 

                //ALTRI METODI CHE RIGUARDANO L'IA --> li scrivo qui

            }
            else { //seguo con i metodi dell'umano.
                view.mostraOpzioniStanzeRaggiungibili(stanze, dado); //di default --> opzione anche di rimanere fermo!!!!!!!!!!!!!!!!

                /*
                 * NELLA VIEW A UN CERTO PUNTO, UNA VOLTA SELEZIONATA LA STANZA CI SARà UN OK-STANZA E NELL'ACTIONPERFORMED
                 * DEL CLICK DI QUEL BUTTONE DI INVIO DELLA STANZA, CI SARà L'INVOCAZIONE DEL METODO chooseRoom(roomCard, dado)
                 * 
                 * 
                 * il codice di questa funzione prosegue quindi nel funzione chooseRoom
                 */
            }

       }else{

           // NON DOVREBBE ENTRARE MAI QUI DENTRO PERCHè è IL CASO IN CUI NON C'è PIù ALCUN GIOCATORE IN PARTITA O QUALCUNO HA VINTO, 
           //FATE UNA DIALOG FINE PARTITA
            view.drawNotification("PARTITA TERMINATA");
            this.gameFinished();
       }
    }

    
    //CHIEDI A SACCO, ULTIMA COSA CONTROLLER.
    @Override
    public void chooseRoom(Room selectedRoom,int dado) { 
        //l'optional qui crea un po' di casini, sarebbe da togliere e gestire diversamente il restare fermo...
        //lui vuole solo Room così che ci sia anche il corridoio e se posso gestisco dalla view il restare fermo e faccio fare un controllo al controller
        
        //SE CLICCHI SU RIMANI FERMO SELCTEDROOM == null --> optional.empty
       if (selectedRoom.isPresent()){ //if (selectedroom != "resta fermo") --> se si muove
           Position newPosition = model.movePlayer(selectedRoom, dado);
    
            view.setCurrentPlayerPosition(model.getCurrentPlayer());
       }
    }

    @Override
    public void resume() {
       /*CARICARE UNA PARTITA VECCHIA*/
        
      //se si salvano più partite, le devi fare vedere. altrimenti solo l'ultima partita e questo metodo non ti serve
        view.showPartiteSalvate(GameInit.getInstance().elencopartitesalvate());
        
        //GameInit.getInstance().loadGame(null); //EMMMH.. CHE CI VA? oggetto da deserializzare? così però non si sceglie a video...
                                                    //così carica solo una partita e si può salvare solo una partita.
    }
    
    @Override
    public void resumeSelectedClick(String roomname) {
       /*CARICARE UNA PARTITA VECCHIA*/
        try{
        InputStream file2 = new FileInputStream ( roomname );
        InputStream bstream2 = new BufferedInputStream ( file2 );
         ObjectInputStream ostream2 = new ObjectInputStream ( bstream2 );
         meme = CareMementoTaker.getInstance().getMemento();//NON SO SE FUNZIONA GIUSTO
         
        }catch(Exception e) {
            
          e.printStackTrace();
        
         }
    }

    @Override
    public void giveUp() {
        model.removeCurrentPlayer(); //--> GESTIONE DELLE CARTE INTERNA A QUESTA
        //abbiamo già deciso che la distribuzione delle carte del giocatore uscito la fa il model 
        endTurnClick() ;
    }
   
}
