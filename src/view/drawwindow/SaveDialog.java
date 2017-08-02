package view.drawwindow;

import java.awt.Toolkit;
import application.Controller;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import utilities.enumerations.IconType;
import view.ViewImpl;

/**
 * Dialog to save the game.
 *
 */
public final class SaveDialog {
    /**
     * Magic number for the dimension of the stage of the dialog box (width
     * dim).
     */
    public static final int NUM500 = 500;
    /**
     * Magic number for the dimension of the stage of the dialog box (height
     * dim).
     */
    public static final int NUM200 = 200;
    /**
     * Magic number for the dimension of the image.
     */
    public static final int NUM33 = 33;
    /**
     * Magic number for the dimension of the image.
     */
    public static final int NUM40 = 40;
    /**
     * Magic number for the dimension of the image.
     */
    public static final int NUM60 = 60;
    /**
     * Magic number for the dimension in percent of the stage.
     */
    public static final double NUM02 = 0.2;

    /**
     * Constructor.
     */
    private SaveDialog() {

    }

    /**
     * Creaction of the pane for the dialog.
     */
    public static void createSaveDialog() {

        final BorderPane pane = new BorderPane();

        pane.setMinSize(NUM500, NUM200);

        final Button ok = new Button("OK");
        final Button cancel = new Button("CANCEL");
        final Button exit = new Button("EXIT");

        pane.setLeft(ok);
        pane.setRight(cancel);

        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);
        dialog.setWidth(Toolkit.getDefaultToolkit().getScreenSize().getWidth() * NUM02);

        pane.setTop(new Label("Do you want to save before exit?"));
        ok.setText("SAVE AND EXIT");
        cancel.setText("BACK TO GAME");
        exit.setText("EXIT WITHOUT SAVE");

        pane.setCenter(exit);
        exit.setOnAction(e -> {
            dialog.close();
            Controller.getController().backToMenu();
        });

        ok.setOnAction(e -> {
            dialog.close();
            Controller.getController().saveClick();
            Controller.getController().backToMenu();
            // drawNotification(ViewImpl.getPrimaryStage(), "File saved.",
            // IconType.INFO);
        });
        cancel.setOnAction(e -> {
            dialog.close();
        });

        dialog.centerOnScreen();

        final BackgroundPosition pos = new BackgroundPosition(Side.LEFT, 0, false, Side.TOP, 0, false);
        final BackgroundSize size = new BackgroundSize(10, 10, false, false, false, false);

        pane.setBackground(new Background(new BackgroundImage(new Image(IconType.WINNER.getBackgound()),
                BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT, pos, size)));

        final Scene scene = new Scene(pane);
        dialog.initOwner(ViewImpl.getPrimaryStage());
        dialog.setResizable(false);
        dialog.setScene(scene);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.show();
    }

}
