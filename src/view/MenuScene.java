package view;

import application.Controller;
import application.ViewObserver;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import view.drawwindow.Notification;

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
            Notification.drawDialogType("close");
        });

        newgame.setOnAction(e -> {
                observer.switchScene("SETUPGAME");
        });

        loadgame.setOnAction(e -> {
                observer.switchScene("UPLOADGAME");
        });

        instruction.setOnAction(e -> {
                // ci vorrà un altro metodo del controller che restituirà un
                // file di testo o simile con tutte le istruzioni.
                // Controller.getinstruction(); non torna nulla, chiamerà un
                // metodo della view
                // --> View.setInstruction(file.txt); che avrà come parametro le
                // istruzioni in un file.txt
        });

        return pane;

    }

}
