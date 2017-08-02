package view.drawwindow;

import javafx.geometry.Insets;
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
 * Dialog to close the game.
 *
 */
public final class CloseDialog {
    /**
     * Magic number for the dimension of the stage of the dialog box (width
     * dim).
     */
    public static final int NUM430 = 430;
    /**
     * Magic number for the dimension of the stage of the dialog box (height
     * dim).
     */
    public static final int NUM90 = 90;

    /**
     * Constructor.
     */
    private CloseDialog() {

    }

    /**
     * Creaction of the pane for the dialog.
     */
    public static void createCloseDialog() {

        final BorderPane pane = new BorderPane();

        pane.setMinSize(NUM430, NUM90);
        pane.setPadding(new Insets(10, 10, 10, 10));

        final Button ok = new Button("OK");
        final Button cancel = new Button("CANCEL");

        pane.setLeft(ok);
        pane.setRight(cancel);

        // ok.setAlignment(Pos.BOTTOM_LEFT);
        // cancel.setAlignment(Pos.BOTTOM_RIGHT);

        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);

        pane.setTop(new Label("Do you really want to exit?"));

        ok.setOnAction(e -> {
            dialog.close();
            System.exit(0);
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
