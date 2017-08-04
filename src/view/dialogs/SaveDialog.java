package view.drawwindow;

import application.Controller;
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
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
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
    public static final int NUM430 = 430;
    /**
     * Magic number for the dimension of the stage of the dialog box (height
     * dim).
     */
    public static final int NUM90 = 90;
    /**
     * Magic number for the dimension of the image.
     */
    public static final int NUM33 = 33;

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

        pane.setMinSize(NUM430, NUM90);
        pane.setPadding(new Insets(10));

        final Button save = new Button();
        final Button cancel = new Button();
        final Button exit = new Button();

        final GridPane grid = new GridPane();
        final ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(NUM33);
        final ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(NUM33);
        final ColumnConstraints c3 = new ColumnConstraints();
        c3.setPercentWidth(NUM33);
        grid.getColumnConstraints().addAll(c1, c2, c3);

        grid.add(save, 0, 0);
        grid.add(exit, 1, 0);
        grid.add(cancel, 2, 0);

        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);

        pane.setTop(new Label("Do you want to save before exit?"));
        save.setText("SAVE AND EXIT");
        cancel.setText("BACK TO GAME");
        exit.setText("EXIT WITHOUT SAVE");

        pane.setCenter(grid);

        exit.setOnAction(e -> {
            dialog.close();
            Controller.getController().backToMenu();
        });

        save.setOnAction(e -> {
            dialog.close();
            Controller.getController().saveClick();
            Controller.getController().backToMenu();
            Notification.drawNotification(ViewImpl.getPrimaryStage(), "File saved.", IconType.INFO);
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
