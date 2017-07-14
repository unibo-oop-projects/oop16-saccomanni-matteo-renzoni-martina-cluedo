package view;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

/**
 * First scene.
 *
 */
public class MenuScene extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        GridPane homePane = new GridPane();
        homePane.setAlignment(Pos.CENTER);
        Button quit = new Button("QUIT");
        Button newgame = new Button("NEW GAME");
        Button loadgame = new Button("LOAD GAME");
        Button instruction = new Button("INSTRUCTIONS");
        homePane.add(newgame, 0, 0);
        homePane.add(loadgame, 0, 1);
        homePane.add(instruction, 0, 2);
        homePane.add(quit, 0, 3); 
        Scene scene = new Scene(homePane);
        primaryStage.setScene(scene);

        primaryStage.setFullScreen(true); 
        //^^ mette a schermo intero, ma se fai ESC viene tutto piccolo al limite delle cose dentro.
        //strecciabile se non lo disattivi

        //primaryStage.setMaximized(true);
        //mette a schermo intero con le classiche inconcine in alto a destra. 
        //se rimpicciolisci come prima

        primaryStage.setResizable(false); //non strecciabile
        primaryStage.show(); //ogni volta che vogliamo fare finestre in più.

        quit.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                //Controller.quit(); //DOPO CREI DANNI DI LA'....
                System.exit(0); //solo per adesso... DEVE RICHIAMARE IL CONTROLLER!
            }
        });

        newgame.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                //devi cambiare schermata
                //il bottone start dell'altra schemata chiamerà il Controller.newGame();
            }
        });

        loadgame.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                //Controller.resume();
                //ti si apre la schermata, scegli la partita da caricare
                //quando clicchi la partita scelta--> Controller.resumeSelectedClick(String roomname);

            }
        });

        instruction.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                //ci vorrà un altro metodo del controller che restituirà un file di testo o simile con tutte le istruzioni.
                //Controller.getinstruction(); non torna nulla, chiamerà un metodo della view 
                //--> View.setInstruction(file.txt); che avrà come parametro le istruzioni in un file.txt 
            }
        });

    }

}
