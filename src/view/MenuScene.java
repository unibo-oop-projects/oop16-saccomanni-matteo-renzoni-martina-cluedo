package view;

import java.util.Optional;
import application.Controller;
import application.ViewObserver;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;

/**
 * First scene.
 *
 */
public final class MenuScene {
    /**
     * Magic number for the dimension of the image.
     */
    public static final int NUM300 = 300;
    /**
     * Magic number for the distance between the buttons.
     */
    public static final int NUM30 = 30;

    private MenuScene() {

    }

    /**
     * Method which create the menù scene.
     * 
     * @return parent to show.
     */
    public static Parent createPane() {
        final ViewObserver observer = Controller.getController();

        final GridPane pane = new GridPane();
        pane.setAlignment(Pos.CENTER);
        final Button quit = new Button("QUIT");
        final Button newgame = new Button("NEW GAME");
        final Button loadgame = new Button("LOAD GAME");
        final Button instruction = new Button("INSTRUCTIONS");
        final Label label = new Label();

        final ImageView iv = new ImageView(new Image("/images/initlogo.jpg"));
        iv.setPreserveRatio(true);
        iv.setFitHeight(NUM300);
        label.setGraphic(iv);

        pane.add(iv, 0, 0);
        pane.add(newgame, 0, 1);
        pane.add(loadgame, 0, 2);
        pane.add(instruction, 0, 3);
        pane.add(quit, 0, 4);
        pane.setVgap(NUM30);


        quit.setOnAction(e -> {
            final Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setTitle("Quit");
            alert.initModality(Modality.WINDOW_MODAL);
            alert.setContentText("Are you sure you want to quit?");
            final Optional<ButtonType> results = alert.showAndWait();
            if (results.isPresent()) {

                if (results.get() == ButtonType.OK) {
                    observer.closeApp();
                    System.exit(0);
                } else {
                    alert.close();
                }
            }
        });

        newgame.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                observer.switchScene("SETUPGAME");
            }
        });

        loadgame.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                observer.switchScene("UPLOADGAME");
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

        return pane;

    }

}
