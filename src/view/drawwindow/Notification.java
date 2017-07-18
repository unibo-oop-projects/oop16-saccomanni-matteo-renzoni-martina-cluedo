package view.drawwindow;

import java.util.List;

import javax.swing.Icon;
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
import utilities.enumerations.RoomCard;
import utilities.enumerations.WeaponCard;
import view.MenuScene;
import view.ViewImpl;

/**
 * Class to open window information during the game.
 */
public class Notification {
    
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
    public static void drawNotification(final Stage stage, final String content, final Icon icon) {

        GridPane homePane = new GridPane();
        homePane.setAlignment(Pos.CENTER);
        homePane.setMinSize(500, 200);
        Button ok = new Button("OK");
        Label label = new Label(content);

        homePane.add(label, 0, 0);
        homePane.add(ok, 0, 1);

        Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);
        BackgroundPosition pos = new BackgroundPosition(Side.LEFT, 0, false, Side.TOP, 0, false);
        BackgroundSize size = new BackgroundSize(10, 10, false, false, false, false);
        /*
         * homePane.setBackground(new Background(new BackgroundImage(new
         * Image(icon.getBackgound()), BackgroundRepeat.REPEAT,
         * BackgroundRepeat.REPEAT, pos, size))); ImageView imageIcon = new
         * ImageView(icon.getPath()); imageIcon.setFitHeight(100);
         * imageIcon.setPreserveRatio(true); homePane.add(imageIcon, 1, 0);
         */

        Scene scene = new Scene(homePane);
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
        BorderPane pane = new BorderPane();
        ComboBox<String> comboBox = new ComboBox<String>();

        pane.setCenter(comboBox);
        for (Object l2 : l) {
            comboBox.getItems().add("Partita: " + (String) l2);
        }
        comboBox.setValue("<Choose which game you want to resume.>");
        // nel metodo che lo riceve deve controllare prima di
        // cambiare scena che sia stato selezionayo qualcosa.
        drawDialog("caricamento salvataggi", pane);

    }

    /**
     * Dialog which create the body to show the combo box and the card to guess
     * or accuse.
     * 
     * @param title
     *            title of the dialog box.
     */
    public static void drawGuessDialog(final String title) {
        GridPane pane = new GridPane();
        pane.setAlignment(Pos.CENTER);

        ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(33);
        ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(33);
        ColumnConstraints c3 = new ColumnConstraints();
        c3.setPercentWidth(33);
        pane.getColumnConstraints().addAll(c1, c2, c3);
        RowConstraints r1 = new RowConstraints();
        r1.setPercentHeight(40);
        RowConstraints r2 = new RowConstraints();
        r2.setPercentHeight(60);
        pane.getRowConstraints().addAll(r1, r2);

        ComboBox<CharacterCard> comboBoxChar = new ComboBox<CharacterCard>();
        ComboBox<WeaponCard> comboBoxWea = new ComboBox<WeaponCard>();
        ComboBox<RoomCard> comboBoxRoom = new ComboBox<RoomCard>();

        for (CharacterCard pers : CharacterCard.getCharacterCards()) {
            comboBoxChar.getItems().add(pers);
        }
        for (WeaponCard weap : WeaponCard.getWeaponCards()) {
            comboBoxWea.getItems().add(weap);
        }
        for (RoomCard room : RoomCard.getRoomCards()) {
            comboBoxRoom.getItems().add(room);
        }

        comboBoxChar.setValue(CharacterCard.SCARLETT);
        comboBoxWea.setValue(WeaponCard.REVOLVER);
        comboBoxRoom.setValue(RoomCard.BILLIARD_ROOM);

        comboBoxChar.getValue();

        /*
         * System.out.println(" path : #" +
         * comboBoxChar.getValue().getImagePath() + "#"); final ImageView iv =
         * new ImageView(new
         * Image(MenuScene.class.getResourceAsStream(comboBoxChar.getValue().
         * getImagePath()))); iv.setPreserveRatio(true); iv.setFitHeight(100);
         * pane.setHalignment(iv, HPos.CENTER);
         * 
         * comboBoxChar.getSelectionModel().selectedItemProperty().addListener(
         * new ChangeListener(){
         * 
         * @Override public void changed(ObservableValue arg0, Object arg1,
         * Object arg2) { 
         *  iv.setImage(newImage(MenuScene.class.getResourceAsStream(((CharacterCard)arg2).
         * getImagePath())));
         * 
         * System.out.println( "prova " + ((CharacterCard)arg2).getImagePath());
         * }
         * 
         * });
         */

        pane.add(comboBoxChar, 0, 0);
        pane.add(comboBoxWea, 1, 0);
        pane.add(comboBoxRoom, 2, 0);
        // pane.add(iv, 0, 1);

        drawDialog(title, pane);
    }

    /**
     * 
     * @param string
     * @param pane
     */
    private static void drawDialog(final String title, final Pane body) {
        GridPane homePane = new GridPane();

        homePane.setAlignment(Pos.CENTER);
        homePane.setMinSize(500, 200);
        homePane.add(new Label(title), 0, 0);

        homePane.add(body, 0, 1);

        homePane.setAlignment(Pos.BOTTOM_RIGHT);
        Button ok = new Button("OK");
        Button annulla = new Button("annulla");
        homePane.add(ok, 0, 2);
        homePane.add(annulla, 1, 2);

        // Button ok = new Button("OK");

        // Label label = new Label(content);

        /*
         * homePane.add(label, 0, 0); homePane.add(ok, 0, 1);
         */

        Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);

        BackgroundPosition pos = new BackgroundPosition(Side.LEFT, 0, false, Side.TOP, 0, false);
        BackgroundSize size = new BackgroundSize(10, 10, false, false, false, false);

        /*
         * homePane.setBackground(new Background(new BackgroundImage(new
         * Image(Icon.DIALOG.getBackgound()), BackgroundRepeat.REPEAT,
         * BackgroundRepeat.REPEAT, pos, size)));
         */

        ok.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                dialog.close();
            }
        });
        annulla.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                dialog.close();
            }
        });

        Scene scene = new Scene(homePane);
        // dialog.initOwner(ViewImpl.getPrimaryStage());
        dialog.setResizable(false);
        dialog.setScene(scene);
        dialog.initModality(Modality.APPLICATION_MODAL);

        dialog.centerOnScreen();
        dialog.showAndWait();

    }

    /*
     * public static void showExitOption(ViewObserver ob) {
     * 
     * 
     * //quando clicco
     * 
     * SAVE --> SI CLOSE + OBSERVER.SAVECLICK --> PBSERVER.SIWTCHsTAGE (MENU)
     * ANNULLA --> SI CLOSE EXIT --> SI CLOSE, OBSERVER.SWITCH TO MENU
     * 
     * 
     * 
     * 
     * }
     */

}
