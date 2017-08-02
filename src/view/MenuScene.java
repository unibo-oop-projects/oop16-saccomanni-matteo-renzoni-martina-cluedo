package view;

import application.Controller;
import application.PlayMusic;
import application.ViewObserver;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import view.drawwindow.CloseDialog;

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
    /**
     * Magic number for the dimension of the icon in the button mute.
     */
    public static final int NUM20 = 20;
    /**
     * Magic number for manage the columns in grid pane.
     */
    public static final int NUM5 = 5;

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
        final Button exit = new Button("EXIT APP");
        final Button newgame = new Button("NEW GAME");
        final Button loadgame = new Button("LOAD GAME");
        final Button instruction = new Button("INSTRUCTIONS");
        final Label label = new Label();
        final Button mute = new Button("MUTE");

        ImageView muteIm = new ImageView();
        muteIm = new ImageView("images/mute.jpg");
        muteIm.setFitHeight(NUM20);
        muteIm.setPreserveRatio(true);
        mute.setGraphic(muteIm);
        mute.setText("Set the game mute.");
        mute.setAlignment(Pos.TOP_RIGHT);
        mute.setOnAction(e -> {
            PlayMusic.getInstance().changeMute();
        });

        final ImageView iv = new ImageView(new Image("/images/initlogo.jpg"));
        iv.setPreserveRatio(true);
        iv.setFitHeight(NUM300);
        label.setGraphic(iv);

        pane.add(mute, 0, 0);
        pane.add(iv, 0, 1);
        pane.add(newgame, 0, 2);
        pane.add(loadgame, 0, 3);
        pane.add(instruction, 0, 4);
        pane.add(exit, 0, NUM5);
        pane.setVgap(NUM30);

        exit.setOnAction(e -> {
            CloseDialog.createCloseDialog();
            //Notification.drawDialogType("close");
        });

        newgame.setOnAction(e -> {
            observer.newGameClick();
        });

        loadgame.setOnAction(e -> {
            observer.uploadClick();
        });

        instruction.setOnAction(e -> {
            // la view aprirà un file di testo con tutte le istruzioni.
            // --> View.setInstruction();
        });

        return pane;

    }

}
