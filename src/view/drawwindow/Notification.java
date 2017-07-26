package view.drawwindow;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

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
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.RowConstraints;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import model.cards.Card;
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
        homePane.setMinSize(NUM500, NUM200);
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
    public static void drawUploadDialog(final List l) {
        final BorderPane pane = new BorderPane();
        final ComboBox<String> comboBox = new ComboBox<String>();

        pane.setCenter(comboBox);
        for (final Object l2 : l) {
            comboBox.getItems().add((String) l2);
        }
        comboBox.setValue("<Choose which game you want to resume.>");
        // QUALCOSA DEVE ESSERE SELEZIONATO PER FORZA.

        final List<ComboBox<String>> input = new ArrayList<>();
        input.add(comboBox);
        drawDialog("upload", pane, input);

    }

    /**
     * Dialog which create the body to show the combo box and the card to guess
     * or accuse.
     * 
     * @param type
     *            type of the dialog box.
     */
    public static void drawDialogType(final String type) {

        if (!type.equals("close")) {

            final GridPane pane = new GridPane();
            pane.setAlignment(Pos.CENTER);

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

            final ComboBox<Card> comboBoxRoom = new ComboBox<>();

            for (final RoomCard room : RoomCard.getRoomCards()) {
                comboBoxRoom.getItems().add(room);
            }

            comboBoxRoom.setValue(RoomCard.BILLIARDS);
            comboBoxRoom.getValue();

            final ImageView ivroo = new ImageView(new Image(
                    MenuScene.class.getResourceAsStream(((RoomCard) comboBoxRoom.getValue()).getImagePath())));
            ivroo.setPreserveRatio(true);
            ivroo.setFitHeight(100);

            comboBoxRoom.getSelectionModel().selectedItemProperty().addListener(new ChangeListener() {
                @Override
                public void changed(final ObservableValue arg0, final Object arg1, final Object arg2) {
                    ivroo.setImage(new Image(MenuScene.class.getResourceAsStream(((RoomCard) arg2).getImagePath())));

                }

            });

            final List<ComboBox<Card>> input = new ArrayList<>();

            input.add(comboBoxRoom);

            if (!type.equals("choose")) {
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

                final ImageView ivwea = new ImageView(new Image(
                        MenuScene.class.getResourceAsStream(((WeaponCard) comboBoxWea.getValue()).getImagePath())));
                ivwea.setPreserveRatio(true);
                ivwea.setFitHeight(100);
                GridPane.setHalignment(ivwea, HPos.CENTER);

                comboBoxChar.getSelectionModel().selectedItemProperty().addListener(new ChangeListener() {
                    @Override
                    public void changed(final ObservableValue arg0, final Object arg1, final Object arg2) {
                        ivcha.setImage(
                                new Image(MenuScene.class.getResourceAsStream(((CharacterCard) arg2).getImagePath())));

                    }

                });
                comboBoxWea.getSelectionModel().selectedItemProperty().addListener(new ChangeListener() {
                    @Override
                    public void changed(final ObservableValue arg0, final Object arg1, final Object arg2) {
                        ivwea.setImage(
                                new Image(MenuScene.class.getResourceAsStream(((WeaponCard) arg2).getImagePath())));

                    }

                });

                pane.add(comboBoxChar, 0, 0);
                pane.add(ivcha, 0, 1);
                pane.add(comboBoxWea, 1, 0);
                pane.add(ivwea, 1, 1);

                input.add(comboBoxChar);

                input.add(comboBoxWea);
            }

            pane.add(comboBoxRoom, 2, 0);
            pane.add(ivroo, 2, 1);

            drawDialog(type, pane, input);
        } else {
            drawDialog(type, new Pane(), new ArrayList<Object>());
        }
    }

    /**
     * Method to create a Dialog.
     * 
     * @param type
     *            to create different type of dialog.
     * @param body
     *            to change the body of the dialog which are different based on
     *            the type.
     * @param input
     *            list in input which it refers to the combobox imput or string
     *            input. It change according to the method which call this one.
     */
    private static void drawDialog(final String type, final Pane body, final List input) {
        final GridPane pane = new GridPane();

        pane.setAlignment(Pos.CENTER);
        pane.setMinSize(NUM500, NUM200);
        String title = "";
        switch (type) {
        case "showCards": 
            title = "showCards tue";
            break;
        case "close":
            title = "Do you really want to exit?";
            break;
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
        default:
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
                    dialog.close();
                    Controller.getController().switchScene("MENUSCENE");

                }
            });
        }

        ok.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                dialog.close();
                System.out.println("HO PREMUTO " + type);
                switch (type) {
                case "choose":
                    RoomCard r = ((RoomCard) ((ComboBox<Card>) input.get(0)).getValue());
                    Controller.getController().chooseRoom(r);
                    break;
                case "close":
                    Controller.getController().closeApp();
                    break;
                case "save":
                    Controller.getController().switchScene("MENUSCENE");
                    drawNotification(ViewImpl.getPrimaryStage(), "salvataggio effetturato", IconType.INFO);
                    break;
                case "upload":
                    Controller.getController()
                            .resumeSelectedClick(((ComboBox<Card>) (input.get(0))).getValue().toString());
                    break;
                case "guess":
                    CharacterCard ch = ((CharacterCard) ((ComboBox<Card>) input.get(1)).getValue());
                    RoomCard room = ((RoomCard) ((ComboBox<Card>) input.get(0)).getValue());
                    WeaponCard we = ((WeaponCard) ((ComboBox<Card>) input.get(2)).getValue());
                    Controller.getController().guessClick(room, we, ch);
                    break;

                case "accuse":
                    CharacterCard c = ((CharacterCard) ((ComboBox<Card>) input.get(1)).getValue());
                    RoomCard ro = ((RoomCard) ((ComboBox<Card>) input.get(0)).getValue());
                    WeaponCard w = ((WeaponCard) ((ComboBox<Card>) input.get(2)).getValue());
                    Controller.getController().accuseClick(ro, w, c);
                    break;
                default:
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

        drawDialog("save", new Pane(), new ArrayList<Object>());
    }
    /**
     * Create a Pane to show the cards of a player in a dialog box after click button.
     * @param set
     *           cards of the current player.
     */
    public static void createCardsDialog(final Set<Card> set) {

        final FlowPane pane = new FlowPane();

        ImageView ivwea = null;

        final List<ComboBox<String>> input = new ArrayList<>();
        for (final Card c : set) {
            ivwea = new ImageView();
            ivwea.setPreserveRatio(true);
            ivwea.setFitHeight(100);
            ivwea.setImage(new Image(c.getImagePath()));
            pane.getChildren().add(ivwea);

        }
        drawDialog("showCards", pane, input);

    }
}
