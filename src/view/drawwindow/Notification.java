package view.drawwindow;

import java.util.ArrayList;
import java.util.List;
import application.Controller;
import application.ViewObserver;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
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
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.RowConstraints;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.IconType;
import utilities.enumerations.RoomCard;
import utilities.enumerations.WeaponCard;
import view.MenuScene;
import view.ViewImpl;

/**
 * Class to open window information during the game.
 */
public final class Notification {

    /**
     * Constructor.
     */
    private Notification() {

    }

    /**
     * Draw notification of an information.
     * 
     * @param stage
     *            stage over the notification appear.
     * @param content
     *            notification background.
     * @param icon
     *            notification icon.
     */
    public static void drawNotification(final Stage stage, final String content, final IconType icon) {

        final GridPane homePane = new GridPane();
        homePane.setAlignment(Pos.CENTER);
        homePane.setMinSize(500, 200);
        final Button ok = new Button("OK");
        final Label label = new Label(content);

        homePane.add(label, 0, 0);
        homePane.add(ok, 0, 1);

        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);
        final BackgroundPosition pos = new BackgroundPosition(Side.LEFT, 0, false, Side.TOP, 0, false);
        final BackgroundSize size = new BackgroundSize(10, 10, false, false, false, false);

        homePane.setBackground(new Background(new BackgroundImage(new Image(icon.getBackgound()),
                BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT, pos, size)));

        final ImageView imageIcon = new ImageView(icon.getIconPath());
        imageIcon.setFitHeight(100);
        imageIcon.setPreserveRatio(true);
        homePane.add(imageIcon, 1, 0);

        final Scene scene = new Scene(homePane);
        dialog.initOwner(stage);
        dialog.setResizable(false);
        dialog.setScene(scene);
        dialog.initModality(Modality.APPLICATION_MODAL);
        ok.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                dialog.close();
            }
        });

        dialog.centerOnScreen();
        dialog.showAndWait();

    }

    /**
     * Dialog which create the body to upload the game.
     * 
     * @param l
     *            list of game saved.
     */
    public static void drawUploadDialog(List l) {
        final BorderPane pane = new BorderPane();
        final ComboBox<String> comboBox = new ComboBox<String>();

        pane.setCenter(comboBox);
        for (final Object l2 : l) {
            comboBox.getItems().add((String) l2);
        }
        comboBox.setValue("<Choose which game you want to resume.>");
        // QUALCOSA DEVE ESSERE SELEZIONATO PER FORZA.

        List input = new ArrayList();
        input.add(comboBox);
        drawDialog("upload", pane, input);

    }

    /**
     * Dialog which create the body to show the combo box and the card to guess
     * or accuse.
     * 
     * @param title
     *            title of the dialog box.
     */
    public static void drawGuessDialog(final String type) {
        final GridPane pane = new GridPane();
        pane.setAlignment(Pos.CENTER);

        final ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(33);
        final ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(33);
        final ColumnConstraints c3 = new ColumnConstraints();
        c3.setPercentWidth(33);
        pane.getColumnConstraints().addAll(c1, c2, c3);
        final RowConstraints r1 = new RowConstraints();
        r1.setPercentHeight(40);
        final RowConstraints r2 = new RowConstraints();
        r2.setPercentHeight(60);
        pane.getRowConstraints().addAll(r1, r2);

        final ComboBox<RoomCard> comboBoxRoom = new ComboBox<RoomCard>();

        for (final RoomCard room : RoomCard.getRoomCards()) {
            comboBoxRoom.getItems().add(room);
        }

        comboBoxRoom.setValue(RoomCard.BILLIARDS);

        List input = new ArrayList();

        input.add(comboBoxRoom);

        if (!type.equals("choose")) {
            final ComboBox<CharacterCard> comboBoxChar = new ComboBox<CharacterCard>();
            final ComboBox<WeaponCard> comboBoxWea = new ComboBox<WeaponCard>();

            for (final CharacterCard pers : CharacterCard.getCharacterCards()) {
                comboBoxChar.getItems().add(pers);
            }
            for (final WeaponCard weap : WeaponCard.getWeaponCards()) {
                comboBoxWea.getItems().add(weap);
            }

            comboBoxChar.setValue(CharacterCard.SCARLETT);
            comboBoxWea.setValue(WeaponCard.REVOLVER);
            comboBoxChar.getValue();

            System.out.println(" path : #" + comboBoxChar.getValue().getImagePath() + "#");
            final ImageView iv = new ImageView(
                    new Image(MenuScene.class.getResourceAsStream(comboBoxChar.getValue().getImagePath())));
            iv.setPreserveRatio(true);
            iv.setFitHeight(100);
            pane.setHalignment(iv, HPos.CENTER);
            comboBoxChar.getSelectionModel().selectedItemProperty().addListener(new ChangeListener() {
                @Override
                public void changed(final ObservableValue arg0, final Object arg1, final Object arg2) {
                    iv.setImage(new Image(MenuScene.class.getResourceAsStream(((CharacterCard) arg2).getImagePath())));

                    System.out.println("prova " + ((CharacterCard) arg2).getImagePath());
                }

            });

            pane.add(comboBoxChar, 0, 0);
            pane.add(comboBoxWea, 1, 0);
            pane.add(iv, 0, 1);
            input.add(comboBoxChar);

            input.add(comboBoxWea);
        }

        pane.add(comboBoxRoom, 2, 0);

        drawDialog(type, pane, input);
    }

    /**
     * 
     * @param string
     * @param pane
     */
    private static void drawDialog(final String type, final Pane body, List input) {
        final GridPane pane = new GridPane();

        pane.setAlignment(Pos.CENTER);
        pane.setMinSize(500, 200);
        String title = "";
        switch (type) {
        case "save":
            title = "Do you want to save before exit?";
            break;
        case "upload":
            title = "Game saved. ";
            break;
        case "guess":
            title = "Choose the character, the weapon and the room for your hypothesis.";
            break;
        case "accuse":
            title = "Choose the character, the weapon and the room for your formal accuse.";
            break;
        case "choose":
            title = "Choose the room where you want to go or the room you want to approach.";
            break;
        }

        pane.add(new Label(title), 0, 0);

        pane.add(body, 0, 1);

        pane.setAlignment(Pos.BOTTOM_RIGHT);
        final Button ok = new Button("OK");
        final Button annulla = new Button("CANCEL");
        final Button exit = new Button("EXIT");

        pane.add(ok, 0, 2);
        pane.add(annulla, 1, 2);

        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);

        final BackgroundPosition pos = new BackgroundPosition(Side.LEFT, 0, false, Side.TOP, 0, false);
        final BackgroundSize size = new BackgroundSize(10, 10, false, false, false, false);

        pane.setBackground(new Background(new BackgroundImage(new Image(IconType.WINNER.getBackgound()),
                BackgroundRepeat.REPEAT, BackgroundRepeat.REPEAT, pos, size)));

        if (type.equals("save")) {
            pane.add(exit, 2, 2);
            exit.setOnAction(new EventHandler<ActionEvent>() {
                @Override
                public void handle(final ActionEvent event) {
                    System.out.println("opkkkkkkkkkkkkkkkkkkkkk" + type);
                    dialog.close();

                    Controller.getController().switchScene("MENUSCENE");

                }
            });
        }

        ok.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                dialog.close();
                switch (type) {
                case "save": {
                    Controller.getController().switchScene("MENUSCENE");
                    drawNotification(ViewImpl.getPrimaryStage(), "salvataggio effetturato", IconType.INFO);
                }
                    ;
                    break;

                case "upload": {
                    // System.out.println("ok hai deciso di apririe " +
                    // ((ComboBox)(input.get(0))).getValue().toString() );
                    Controller.getController().resumeSelectedClick(((ComboBox) (input.get(0))).getValue().toString());
                }
                    ;
                    break;
                case "guess": {

                    CharacterCard ch = ((CharacterCard) ((ComboBox) input.get(0)).getValue());
                    RoomCard room = ((RoomCard) ((ComboBox) input.get(2)).getValue());
                    WeaponCard we = ((WeaponCard) ((ComboBox) input.get(1)).getValue());
                    Controller.getController().guessClick(room, we, ch);
                }
                    ;
                    break;
                case "accuse": {
                    CharacterCard ch = ((CharacterCard) ((ComboBox) input.get(0)).getValue());
                    RoomCard room = ((RoomCard) ((ComboBox) input.get(2)).getValue());
                    WeaponCard we = ((WeaponCard) ((ComboBox) input.get(1)).getValue());
                    Controller.getController().accuseClick(room, we, ch);
                }
                    ;
                    break;

                }
            }
        });
        annulla.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                dialog.close();
            }
        });

        final Scene scene = new Scene(pane);
        dialog.initOwner(ViewImpl.getPrimaryStage());
        dialog.setResizable(false);
        dialog.setScene(scene);
        dialog.initModality(Modality.APPLICATION_MODAL);

        dialog.centerOnScreen();
        dialog.showAndWait();

    }

    /**
     * Dialog window to ask if you want to save.
     * 
     * @param ob
     *            observer.
     */
    public static void showExitOption(final ViewObserver ob) {

        drawDialog("save", new Pane(), new ArrayList());
    }
}
