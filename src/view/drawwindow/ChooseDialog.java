package view.drawwindow;

import java.util.ArrayList;
import java.util.List;
import application.Controller;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Insets;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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
import model.cards.Card;
import utilities.enumerations.IconType;
import utilities.enumerations.RoomCard;
import view.MenuScene;
import view.ViewImpl;

/**
 * Dialog to choose the room to approach.
 *
 */
public final class ChooseDialog {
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
     * Magic number for the dimension of row or column in percent for the grid
     * pane.
     */
    public static final int NUM50 = 50;
    /**
     * Magic number for the dimension of row or column in percent for the grid
     * pane.
     */
    public static final int NUM20 = 20;
    /**
     * Magic number for the dimension of row or column in percent for the grid
     * pane.
     */
    public static final int NUM30 = 30;

    /**
     * Constructor.
     */
    private ChooseDialog() {

    }

    /**
     * Creaction of the pane for the dialog.
     * 
     * @param dice
     *            dice result.
     */
    public static void createChooseDialog(final int dice) {

        final BorderPane bPane = new BorderPane();

        bPane.setMinSize(NUM500, NUM200);
        bPane.setTop(new Label("Choose the room where you want to go or the room you want to approach."));

        final GridPane pane = new GridPane();

        final ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(NUM50);
        final ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(NUM50);
        pane.getColumnConstraints().addAll(c1, c2);
        final RowConstraints r1 = new RowConstraints();
        r1.setPercentHeight(NUM20);
        final RowConstraints r2 = new RowConstraints();
        r2.setPercentHeight(NUM50);
        final RowConstraints r3 = new RowConstraints();
        r3.setPercentHeight(NUM30);
        pane.getRowConstraints().addAll(r1, r2, r3);
        pane.setPadding(new Insets(10, 10, 10, 10));

        final Button ok = new Button("OK");
        final Button cancel = new Button("CANCEL");
        pane.add(ok, 0, 2);
        pane.add(cancel, 1, 2);
        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);

        cancel.setText("DO NOT MOVE");

        pane.add(new Label("Dice Result :" + dice), 0, 0);

        final ComboBox<Card> comboBoxRoom = new ComboBox<>();
        for (final RoomCard room : RoomCard.getRoomCards()) {
            comboBoxRoom.getItems().add(room);
        }

        comboBoxRoom.setValue(RoomCard.BILLIARDS);
        comboBoxRoom.getValue();

        final ImageView ivroo = new ImageView(
                new Image(MenuScene.class.getResourceAsStream(((RoomCard) comboBoxRoom.getValue()).getImagePath())));
        ivroo.setPreserveRatio(true);
        ivroo.setFitHeight(100);

        comboBoxRoom.getSelectionModel().selectedItemProperty()
                .addListener((ObservableValue<? extends Card> arg0, Card arg1, Card arg2) -> {
                    ivroo.setImage(new Image(MenuScene.class.getResourceAsStream(((RoomCard) arg2).getImagePath())));

                });

        final List<ComboBox<Card>> input = new ArrayList<>();

        input.add(comboBoxRoom);
        pane.add(comboBoxRoom, 0, 1);
        pane.add(ivroo, 1, 1);

        bPane.setCenter(pane);

        ok.setOnAction(e -> {
            dialog.close();
            final RoomCard r = ((RoomCard) ((ComboBox<Card>) input.get(0)).getValue());
            Controller.getController().chooseRoom(r);
        });
        cancel.setOnAction(e -> {
            dialog.close();
        });

        dialog.setX(0);
        dialog.setY(0);

        final BackgroundPosition pos = new BackgroundPosition(Side.LEFT, 0, false, Side.TOP, 0, false);
        final BackgroundSize size = new BackgroundSize(10, 10, false, false, false, false);

        bPane.setBackground(new Background(new BackgroundImage(new Image(IconType.WINNER.getBackgound()),
                BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT, pos, size)));

        final Scene scene = new Scene(bPane);
        dialog.initOwner(ViewImpl.getPrimaryStage());
        dialog.setResizable(false);
        dialog.setScene(scene);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.show();
    }
}
