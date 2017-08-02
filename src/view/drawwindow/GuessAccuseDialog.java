package view.drawwindow;

import java.awt.Toolkit;
import java.util.ArrayList;
import java.util.List;
import application.Controller;
import javafx.beans.value.ObservableValue;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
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
 *  Dialog to decide with which card you want to do the hipotesy or the final accuse.
 *
 */
public class GuessAccuseDialog {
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
    public static void createGuessAccuseDialog(final String type, PlayerInfo p) {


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

        final GridPane body = new GridPane();
        final List<ComboBox<Card>> input = new ArrayList<>();

        // controlla maiuscolo, minuscolo
        switch (type) {
        case "guess":
            pane.add(new Label("Choose the character, the weapon and the room for your hypothesis."), 0, 0);
            break;
        case "accuse":
            pane.add(new Label("Choose the character, the weapon and the room for your formal accuse.."), 0, 0);
            break;
        default:
            break;
        }

        final ComboBox<Card> comboBoxRoom = new ComboBox<>();
        comboBoxRoom.setValue(RoomCard.BILLIARDS);
        comboBoxRoom.getValue();

        // per quella carta bloccata di merda. va portato qua il player!!! A
        // TUTTI I COSTI.

        /*
         * String[] res = (type.split("#")); type = res[0];
         */

        // SE FUNZIONA PIANGO.
        comboBoxRoom.setValue(
                p.getRoom().get() /* RoomCard.getCardFromString(res[1]) */);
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

        body.add(comboBoxRoom, 2, 0);
        body.add(ivroo, 2, 1);
        input.add(comboBoxRoom);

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
        input.add(comboBoxChar);
        input.add(comboBoxWea);

        pane.add(body, 0, 1);

        ok.setOnAction(e -> {
            dialog.close();

            switch (type) {
            case "guess":
                final CharacterCard ch = ((CharacterCard) ((ComboBox<?>) input.get(1)).getValue());
                final RoomCard room = ((RoomCard) ((ComboBox<?>) input.get(0)).getValue());
                final WeaponCard we = ((WeaponCard) ((ComboBox<?>) input.get(2)).getValue());
                Controller.getController().guess(room, we, ch);
                break;
            case "accuse":
                final CharacterCard c = ((CharacterCard) ((ComboBox<?>) input.get(1)).getValue());
                final RoomCard ro = ((RoomCard) ((ComboBox<?>) input.get(0)).getValue());
                final WeaponCard w = ((WeaponCard) ((ComboBox<?>) input.get(2)).getValue());
                Controller.getController().accuse(ro, w, c);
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
