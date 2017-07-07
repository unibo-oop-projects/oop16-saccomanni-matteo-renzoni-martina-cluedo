package application;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Optional;

import model.GameInit;
import model.Model;
import model.ModelImpl;
import model.board.Position;
import model.cards.Card;
import model.cards.Solution;
import model.player.Player;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.RoomCard;
import utilities.enumerations.TypeOfPlayer;
import utilities.enumerations.WeaponCard;
import utilities.enumerations.BoardType;

//il model si crea quando gli dico di instanziare una partita
// diversifico sempre io human e ia
//se umano mando alla view e decide il tipo sennò chiamo il metodo della ia che lo decide lui
//dentro gameinit vedo se è il nuovo gioco o se va ricaricato


/**
 * Class Controller.
 * This class use Singleton pattern.
 *
 */
public final class Controller implements ViewObserver {
    private static final Controller SINGLETON = new Controller();
    private final  Model model;
    //private  View view;
    /**
     * Constructor.
     */
    private Controller() {
        this.model= new ModelImpl();
       // this.view=new ViewImpl();
    }

    //vadym --> view mi chiama i metodi.. quando uno clicca il bottone di start, lui mi chiama il mio metodo di newgame();
    //e lui può vedere solo i metodi che ci sono in ViewObserver


    /**
     * Method that return the only one instance of Controller.
     * @return instance of Controller.
     */
    public static Controller getController() {
        return SINGLETON;
    }

    /*
     * L'UTENTE SELEZIONA I PERSONAGGI E LE TIPOLOGIE, CLICCA "OK", LA VIEW INTERCETTA QUESTYO CLICK CON UN BUTTONLISTENER, E NEL METODO
     * ACTIONPERFORMED ESEGUITO AL MOMENTO DEL CLICK , INVOCA IL METODO STARTCLICK COSì CHE IL CONTROLLER POSSA ESEGUIRE IL CODICE DELLO START CLICK
     * 
     * IL CONTROLLER NON STAVA PIù FACENDO NULLA, GLI SI ATTIVA IL METODO START CLICK, E QUINDI PRENDE I DATI DALLA VIEW, E INVOCA IL NEWGAME
     * 
     * (non-Javadoc)
     * @see application.ViewObserver#startClick()
     */
    @Override
    public void startClick(final List<Pair<CharacterCard, TypeOfPlayer>> l) { //lo vuole final
       this.newGame(l); // oppure view.getDatiNewGame()
        /*public class StartButton implements ActionListener {
            @Override
            public void actionPerformed(ActionEvent arg0) {
                // TODO Auto-generated method stu
               Controller.getController().newGame(view.getDatiNewGame());
            }
        }*/
    }

    /**
     * Method that start a new game.
     * @param l
     *           list of players selected fro the view.
     */
    public void newGame(final List<Pair<CharacterCard, TypeOfPlayer>> l) { // OTTIENI UNA LISTA 
        //chiede di passare due parametri che sono la coppia di characterCard e typeofplayer e
        //il tipo di tabellone, per cui c'è un metodo che lo passa di defaul, ma è comodo in caso 
       //si decidesse di cambiarlo.
        //la view deve passarmi la lista dei personaggi, chiamerà il mio metodo new game e a passerà come parametro.
        model= GameInit.getInstance().initGame(l, BoardType.DEFAULT_BOARD);
        //NON E' UNA LISTA!! Map
        // COSTRUISCE INTERNAMENTE LA LISTA DI GIOCATORI CON TUTTI I SETTAGGI 
        // i giocatori non hanno carte!!!!!!!

        //model.distribuzioneCarte();
                      /* QUINDI IN TEORIA DENTRO A QUESTO METODO DI DISTRIBUZIONE DOVREBBE FARE QUESTO: 
                       *  final int numCardForPl = 21 / l.size();
                        Player pl = null;
                        for ( Pair<CharacterCard, TypeOfPlayer> p : l ){
                            pl= new Player(p.getX(),p.getY()); // SI DEVONO GENERARE ANCHE LE COORDINATE DI DEFAULT, E LA LISTA DI CARTE VUOTA ALL'INI<IO
                            mod.        (pl); //primo parametro è il character, e il secondo il tipo ia/h
                            //ho creato il giocatore con i dati in input
                            for(int i = 0 ; i < numCardForPl; i++){
                                //gli do il numero di carte stabilito 
                                pl.addCard(mod.estraiCardMazzo()); //estra= prende carta random dalla lista mazzo e la elimina dalla lista mazzo 
                            }
                        }
                        //se ci sono carte avanzate, per ognuna di esse, finchè non terminano, le do in copia a tutti
                        while(!mod.mazzoIsEmpty()){
                            Card c= mod.estraiCardMazzo();
                            for ( Player player : mod.getPlayers()){
                                player.addCard(c); //c.clone() perchè sennò hanno tutti la stessa identica variabile in memoria!!!!!!!
                            }
                        }*/

        // nel model così hai la lista dei players con ognuno il proprio personaggio, il tipo, le carte distribuite. 
        //Poi ogni personaggio avrà anche posizione e storia e tacquino.
        //model.decideTurns(); // Dico al model di estrarre i turni a random, non mi interessa il risultato. 


        /*
         * 
         * 
         * CONTROLLI DELLA GESTIONE POI DICO IO DI PASSARE ALLA SCHERMATA SUCCESSIVA.
         * es se ha messo meno di 3 giocatori.
         * inizialmente appaiono tutti e possono essere enabled o disabled.
         * 
         * gli devo dire il personaggio
         * e gli devo dire dove si trovano tutti i player
         * e gli devo dire quali bottoni possono essere attivi!!
         * 
         * 
         * 
         * se faccio un accusa e cito TIZIO, TIZIO si sposta dove sono io!!
         * ogni volta andrebbe fatto il refresh delle posizioni.
         * 
         * 
         * 
         *quando gioca l'ia dovremmo mettere qualche secondo tra un metodo e l'altro..
         * 
         * 
         * 
         */
        

        
        this.playGame(); //gestisce diversamente i turni per human e IA e poi così non si duplica codice.
    }

        /*
        List<Pair<CharacterCard, TypeOfPlayer>> l= null;//view.getNewGameData();
        mod.reset(); // crea un mazzo di carte nuovo che sarà una lista di 21 Card, lista giocatori nuova vuota, ecc
        if(l==null) throw new Exception("nessun giocatore selezionato"); //optional
        mod.decideTurns();// in cui si decidono i turni
        //this.start();*/


    @Override
    public void quit() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void endTurnClick() {
        
        if(model.getCurrentPlayer().isPresent()){
                model.updateNotes(model.getCurrentPlayer(), view.getTextNote()); //se l'utente scrive nell'interfaccia
                //QUESTO METODO FA DIFFERENZIATO DA QUELLO PER LE HISTORY.
        }
        
        model.nextTurn(); // per passare al successivo player
        view.setCurrentPlayer(model.getCurrentPlayer()); // + .get() se optional 
        view.drawNotiication("tocca a " + model.getCurrentPlayer().getCharacter().toString());
       
        
        playGame();
    }

    @Override
    public void accuseClick(RoomCard stanza, WeaponCard arma, CharacterCard personaggio) {
        /*
         * dalla view ottengo tre cose: la stanza, l'arma , e il personaggio
         */
        boolean win= model.checkSolution(new Solution(stanza,arma,personaggio));
        if(win){
            vittoria=true;
            model.updateNotes("accuse : vittoria"); // forse utile?
            view.showNotes("accuse : vittoria del giocatore" + model.getCurrentPlayer().getName().toString() ); //mostro la carta scoperta 
            //aggiorno anche la storia perchèp ho appena fatto una guess
            model.updateHistory("accuse : vittoria del giocatore" + model.getCurrentPlayer().getName().toString() );
            gameFinished();
        }
        else{
            model.updateNotes("accuse : non hai indovinato"); // forse utile?
           /* view.showNotes("accuse : vittoria del giocatore" + model.getCurrentPlayer().getName().toString() ); //mostro la carta scoperta 
            //aggiorno anche la storia perchèp ho appena fatto una guess
            model.updateHistory("accuse : vittoria del giocatore" + model.getCurrentPlayer().getName().toString() );
            */
            //COSA SUCCEDE QUANDO UN GIOCATORE ACCUSA E NON INDOVINA????? 

            model.removeCurrentPlayer(); //--> GESTIONE DELLE CARTE INTERNA A QUESTA???
            //--> FARE IN MODO CHE ADESSO CHIAMANDO IL CURRRENT PLAYER SI OTTENGA NULL CON OPTIONAL 
           //   --> FATEGLI FINIRE COMUNQUE IL TURNO 

        }
    }

    @Override
    public void guessClick(RoomCard stanza, WeaponCard arma, CharacterCard personaggio) {
        /*
         * dalla view ottengo tre cose: la stanza, l'arma , e il personaggio
         */
        Optional<Card> sol= model.disproveSuspect(new SolutionImpl(stanza,arma,personaggio)); //ti serve anche la stanza.. o te la recuperi da solo?
        if(sol.isPresent() ){
            model.updateNotes(sol.get()); // devoa ggiornare che ho scoperto una carta
            view.showNotes("guessClick : scoperta la carta" + sol.get().getName().toString() ); //mostro la carta scoperta 
            //aggiorno anche la storia perchèp ho appena fatto una guess
            model.updateHistory(model.getCurrentPlayer(), "guessClick : scoperta la carta" + sol.get().getName().toString() ); //sugli optional per prendere la card devi fare una get() e ottieni la card, e poi ci applichi i metodi della card
        }
        // la storia va aggiornata da tutti durante tutti i turni. TUTTO.
        //l'IA aggiorna "da sola" anche mentre giocano gli altri.
        else{
            //non si è ottenuta alcuna carta
            view.showNotes("nessuna carta ottenuta"); //mostro la carta scoperta 
            //aggiorno anche la storia perchèp ho appena fatto una guess
            model.updateHistory(model.getCurrentPlayer(), "guessClick : nessuna carta ottenuta" ); //ps fate classe con stringhe nelle risorse già tutte ordinate e pronte 

        }

    }

    /*@Override
    public void saveNotes() {
        // TODO Auto-generated method stub
    }*/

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
       
    }

  /*  @Override
    public void start() {
        //view.initGameView(model.getPlayers()); //disegno del tabellone + POSIZIONE GIOCATORI PASSATO CON LISTA DI PLAYERS
        this.playGame();
    }*/

    private void playGame() {

        int dado;
        Player pAttual;
        pAttual= model.getCurrentPlayer( ).get(); //mi restituisce il giocatore a cui tocca successivo (ha detto che se è opzionale va il .get();)
       if(!vittoria &&  pAttual.isPresent()){

           dado= model.rollDices(); 
           //così però lo fa di default è da mettere in un'altro metodo rollDice, se il giocatore può anche non muoversi!
           List<RoomCard> stanze = model.getReachableRooms(dado);
           if (pAttual.getType() == TypeOfPlayer.AI){

               //se è una IA devo seguire con i metodi della ia.
                RoomCard roomCard = model.getAIManager().chooseDestination(dado); //IA NOTA BENE.
                //gli passiamo il giocatore attuale, che quindi all'interno ha la sua attuale posizione, le stanze raggiungibili, e il dado
                //avrà delle strategie sue, ma alla view dico comunque di chi è il turno, farà capitare delle cose.
                
                Position newPosition= model.movePlayer(roomCard);
                // ^^ in questya funzione si cambieranno le coordinare del giocatore in base alla decisione presa e inoltre le nuove
                //coordinate mi vengono restituite
                //POSITION PERCHè? DIPENDE DA COME AVETE SALVATO DENTRO AL PLAYER LE COORDINATE, CON CHE TIPO, 
                //SE HAI USATO UN PAIR<INT,INT> ALLORA AL POST DI CLASSE POSITION CI SARà PAIR<INT,INT>
                view.setCurrentPlayer(pAttual, newPosition ); // NON SERVE NEWPOSITION PERCHè IN PATTUAL L'HAI GIà OTTENUTA MODIFICATA LA POSIZIONE 
                
                
                //ALTRI METODI CHE RIGUARDANO L'IA --> li scrivo qui
                
                
            }
            else { //seguo con i metodi dell'umano.
                view.mostraOpzioniStanzeRaggiungibili(stanze);
                
                /*
                 * NELLA VIEW A UN CERTO PUNTO, UNA VOLTA SELEZIONATA LA STANZA CI SARà UN OK-STANZA E NELL'ACTIONPERFORMED
                 * DEL CLICK DI QUEL BUTTONE DI INVIO DELLA STANZA, CI SARà L'INVOCAZIONE DEL METODO chooseRoom(roomCard)
                 * 
                 * 
                 * il codice di questa funzione prosegue quindi nel funzione chooseRoom
                 */
            }

       }else{

           // NON DOVREBBE ENTRARE MAI QUI DENTRO PERCHè è IL CASO IN CUI NON C'è PIù ALCUN GIOCATORE IN PARTITA O QUALCUNO HA VINTO, 
           //FATE UNA DIALOG FINE PARTITA
            view.showNotification("PARTITA TERMINATA");
            this.gameFinished();
       }
    }

    @Override
    public void chooseRoom(RoomCard selectedRoom) {
        // come prendo dado tirato prima? o lo aggiungo in mostraOPzioniStanze così me lo rimette in chooseRoom e io lo prendo come parametor
        //o lo salvi in una variabile globale, in un campo del controller detto"ultimoLancio" 
        Position/*PAIR<INT,INT>*/ newPosition = model.movePlayer(selectedRoom); //ma ti serve sapere di chi... model.movePlayer(model.getCurrentPlayer(),selectedRoom); non ti interessa il lancio del dado?

        view.setCurrentPlayerPosition(model.getCurrentPlayer(), newPosition ); 
        // NON SERVE NEWPOSITION PERCHè IL GIOCATORE HA GIà MODIFICATO LA POSIZIONE 
       //nella view si modifica la posizione, e compariranno i bottoni per le azioni o sono già lì, vabbè
    }

    @Override
    public void resume() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void giveUp() {
        // TODO Auto-generated method stub
    }

    
}
