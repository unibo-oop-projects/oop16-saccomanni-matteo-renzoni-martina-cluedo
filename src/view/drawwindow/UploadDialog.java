package view.drawwindow;

import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;
import application.Controller;
import javafx.geometry.Pos;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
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
import javafx.scene.layout.RowConstraints;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import utilities.enumerations.IconType;
import view.ViewImpl;
/**
 * Dialog to upload a game.
 *
 */
public class UploadDialog {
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
     * Creaction of the pane for the dialog.
     */
    public static void createUploadDialog(final List<String> l) {

        final GridPane pane = new GridPane();

        pane.setAlignment(Pos.CENTER);
        pane.setMinSize(NUM500, NUM200);

        final ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(NUM33);
        final ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(NUM33);
        final ColumnConstraints c3 = new ColumnConstraints();
        c3.setPercentWidth(NUM33);
        pane.getColumnConstraints().addAll(c1, c2, c3);
        final RowConstraints r1 = new RowConstraints();
        r1.setPercentHeight(NUM40);
        final RowConstraints r2 = new RowConstraints();
        r2.setPercentHeight(NUM60);
        pane.getRowConstraints().addAll(r1, r2);

        final Button ok = new Button("OK");
        final Button cancel = new Button("CANCEL");
        pane.add(ok, 0, 2);
        pane.add(cancel, 1, 2);
        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);
        dialog.setWidth(Toolkit.getDefaultToolkit().getScreenSize().getWidth() * NUM02);

        pane.add(new Label("Choose which game you want to resume."), 0, 0);

        final BorderPane body = new BorderPane();
        final ComboBox<String> comboBox = new ComboBox<String>();

        body.setCenter(comboBox);
        for (final Object l2 : l) {
            comboBox.getItems().add((String) l2);
        }
        comboBox.setValue("");

        final List<ComboBox<String>> input = new ArrayList<>();
        input.add(comboBox);

        pane.add(body, 0, 1);

        ok.setOnAction(e -> {
            dialog.close();
            Controller.getController().resumeSelectedClick(((ComboBox<?>) (input.get(0))).getValue().toString());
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
