package view;

import java.util.Optional;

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
public class MenuScene {
    /**
     * Method which create the menù scene.
     * @return scene
     *          the scene created to show.
     */
    public static Scene createScene() {
        // ViewObserver observer= Controller.getController();

        GridPane pane = new GridPane();
        pane.setAlignment(Pos.CENTER);
        Button quit = new Button("QUIT");
        Button newgame = new Button("NEW GAME");
        Button loadgame = new Button("LOAD GAME");
        Button instruction = new Button("INSTRUCTIONS");

        pane.add(newgame, 0, 0);
        pane.add(loadgame, 0, 1);
        pane.add(instruction, 0, 2);
        pane.add(quit, 0, 3);

        quit.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                Alert alert = new Alert(AlertType.CONFIRMATION);
                alert.setTitle("Quit");
                alert.initModality(Modality.WINDOW_MODAL);
                alert.setContentText("Are you sure you want to quit?");
                Optional<ButtonType> results = alert.showAndWait();
                if (results.isPresent()) {

                    if (results.get() == ButtonType.OK) {
                        // observer.closeApp();
                    } else {
                        alert.close();
                    }
                }
            }
            // Notification.drawDialog("sei sicuro di voler uscire? " , new
            // Pane());

        });

        newgame.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                // observer.switchScene("SETUPGAME");
            }
        });

        loadgame.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                // observer.switchScene("UPLOADGAME");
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

        Scene scene = new Scene(pane);
        return scene;

    }

}
