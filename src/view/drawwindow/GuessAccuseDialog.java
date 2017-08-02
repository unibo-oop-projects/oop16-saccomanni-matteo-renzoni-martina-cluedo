package view.drawwindow;

import application.Controller;
import javafx.beans.value.ObservableValue;
import javafx.geometry.HPos;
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
import model.player.PlayerInfo;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.IconType;
import utilities.enumerations.RoomCard;
import utilities.enumerations.WeaponCard;
import view.MenuScene;
import view.ViewImpl;

/**
 * Dialog to decide with which card you want to do the hipotesy or the final
 * accuse.
 *
 */
public final class GuessAccuseDialog {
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
    public static final int NUM33 = 33;
    /**
     * Magic number for the dimension of row or column in percent for the grid
     * pane.
     */
    public static final int NUM30 = 30;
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
     * Constructor.
     */
    private GuessAccuseDialog() {

    }

    /**
     * Creaction of the pane for the dialog.
     * 
     * @param type
     *            string to differenciate from guess or accuse.
     * @param p
     *            current player
     */
    public static void createGuessAccuseDialog(final String type, final PlayerInfo p) {

        final BorderPane bPane = new BorderPane();
        final GridPane pane = new GridPane();

        bPane.setMinSize(NUM500, NUM200);
        bPane.setPadding(new Insets(10, 10, 10, 10));

        final ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(NUM33);
        final ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(NUM33);
        final ColumnConstraints c3 = new ColumnConstraints();
        c3.setPercentWidth(NUM33);
        pane.getColumnConstraints().addAll(c1, c2, c3);
        final RowConstraints r1 = new RowConstraints();
        r1.setPercentHeight(NUM30);
        final RowConstraints r2 = new RowConstraints();
        r2.setPercentHeight(NUM50);
        final RowConstraints r3 = new RowConstraints();
        r3.setPercentHeight(NUM20);
        pane.getRowConstraints().addAll(r1, r2, r3);

        final Button ok = new Button("OK");
        final Button cancel = new Button("CANCEL");
        pane.add(ok, 0, 2);
        pane.add(cancel, 1, 2);
        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);

        switch (type) {
        case "guess":
            bPane.setTop(new Label("Choose the character, the weapon and the room for your hypothesis."));
            break;
        case "accuse":
            bPane.setTop(new Label("Choose the character, the weapon and the room for your formal accuse."));
            break;
        default:
            break;
        }

        final ComboBox<Card> comboBoxRoom = new ComboBox<>();
        comboBoxRoom.setValue(RoomCard.BILLIARDS);
        comboBoxRoom.getValue();

        comboBoxRoom.setValue(p.getRoom().get());
        comboBoxRoom.getValue();
        comboBoxRoom.setDisable(true);

        final ImageView ivroo = new ImageView(
                new Image(MenuScene.class.getResourceAsStream(((RoomCard) comboBoxRoom.getValue()).getImagePath())));
        ivroo.setPreserveRatio(true);
        ivroo.setFitHeight(100);

        comboBoxRoom.getSelectionModel().selectedItemProperty()
                .addListener((ObservableValue<? extends Card> arg0, Card arg1, Card arg2) -> {
                    ivroo.setImage(new Image(MenuScene.class.getResourceAsStream(((RoomCard) arg2).getImagePath())));

                });

        pane.add(comboBoxRoom, 2, 0);
        pane.add(ivroo, 2, 1);

        final ComboBox<Card> comboBoxChar = new ComboBox<>();
        final ComboBox<Card> comboBoxWea = new ComboBox<>();

        for (final CharacterCard pers : CharacterCard.getCharacterCards()) {
            comboBoxChar.getItems().add(pers);
        }
        for (final WeaponCard wea : WeaponCard.getWeaponCards()) {
            comboBoxWea.getItems().add(wea);
        }

        comboBoxChar.setValue(CharacterCard.SCARLETT);
        comboBoxWea.setValue(WeaponCard.REVOLVER);
        comboBoxChar.getValue();
        comboBoxWea.getValue();

        final ImageView ivcha = new ImageView(new Image(
                MenuScene.class.getResourceAsStream(((CharacterCard) comboBoxChar.getValue()).getImagePath())));
        ivcha.setPreserveRatio(true);
        ivcha.setFitHeight(100);
        GridPane.setHalignment(ivcha, HPos.CENTER);

        final ImageView ivwea = new ImageView(
                new Image(MenuScene.class.getResourceAsStream(((WeaponCard) comboBoxWea.getValue()).getImagePath())));
        ivwea.setPreserveRatio(true);
        ivwea.setFitHeight(100);
        GridPane.setHalignment(ivwea, HPos.CENTER);

        comboBoxChar.getSelectionModel().selectedItemProperty()
                .addListener((ObservableValue<? extends Card> arg0, Card arg1, Card arg2) -> {
                    ivcha.setImage(
                            new Image(MenuScene.class.getResourceAsStream(((CharacterCard) arg2).getImagePath())));

                });
        comboBoxWea.getSelectionModel().selectedItemProperty()
                .addListener((ObservableValue<? extends Card> arg0, Card arg1, Card arg2) -> {
                    ivwea.setImage(new Image(MenuScene.class.getResourceAsStream(((WeaponCard) arg2).getImagePath())));

                });

        pane.add(comboBoxChar, 0, 0);
        pane.add(ivcha, 0, 1);
        pane.add(comboBoxWea, 1, 0);
        pane.add(ivwea, 1, 1);

        bPane.setCenter(pane);

        ok.setOnAction(e -> {
            dialog.close();

            final CharacterCard cha = (CharacterCard) (comboBoxChar.getValue());
            final WeaponCard wea = (WeaponCard) (comboBoxWea.getValue());
            final RoomCard room = (RoomCard) (comboBoxRoom.getValue());

            switch (type) {
            case "guess":
                Controller.getController().guess(room, wea, cha);
                break;
            case "accuse":
                Controller.getController().accuse(room, wea, cha);
                break;
            default:
                break;
            }

        });
        cancel.setOnAction(e -> {
            dialog.close();
        });

        dialog.centerOnScreen();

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
