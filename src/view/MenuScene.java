package view;

import java.util.Optional;

import application.Controller;
import application.ViewObserver;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;

/**
 * First scene.
 *
 */
public final class MenuScene {

    private MenuScene() {

    }

    /**
     * Method which create the menù scene.
     * 
     * @return scene the scene created to show.
     */
    public static Scene createScene() {
        ViewObserver observer= Controller.getController();

        final GridPane pane = new GridPane();
        pane.setAlignment(Pos.CENTER);
        final Button quit = new Button("QUIT");
        final Button newgame = new Button("NEW GAME");
        final Button loadgame = new Button("LOAD GAME");
        final Button instruction = new Button("INSTRUCTIONS");

        pane.add(newgame, 0, 0);
        pane.add(loadgame, 0, 1);
        pane.add(instruction, 0, 2);
        pane.add(quit, 0, 3);

        quit.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                final Alert alert = new Alert(AlertType.CONFIRMATION);
                alert.setTitle("Quit");
                alert.initModality(Modality.WINDOW_MODAL);
                alert.setContentText("Are you sure you want to quit?");
                final Optional<ButtonType> results = alert.showAndWait();
                if (results.isPresent()) {

                    if (results.get() == ButtonType.OK) {
                        // observer.closeApp();
                    } else {
                        alert.close();
                    }
                }
            }
            //Notification.drawDialog("sei sicuro di voler uscire? " , new Pane());

        });

        newgame.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                //observer.switchScene("SETUPGAME");
            }
        });

        loadgame.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                //observer.switchScene("UPLOADGAME");
            }
        });

        instruction.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                // ci vorrà un altro metodo del controller che restituirà un
                // file di testo o simile con tutte le istruzioni.
                // Controller.getinstruction(); non torna nulla, chiamerà un
                // metodo della view
                // --> View.setInstruction(file.txt); che avrà come parametro le
                // istruzioni in un file.txt
            }
        });

        final Scene scene = new Scene(pane);
        return scene;

    }

}
