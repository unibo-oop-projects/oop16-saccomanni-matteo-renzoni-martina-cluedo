package view.dialogs;

import java.awt.Toolkit;
import java.util.Locale;

import application.Controller;
import javafx.beans.value.ObservableValue;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import model.player.PlayerInfo;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.IconType;
import utilities.enumerations.RoomCard;
import utilities.enumerations.WeaponCard;
import view.MenuScene;
import view.ViewImpl;

/**
 * Dialog to decide with which card you want to do the guess or the final
 * accuse.
 */
public final class GuessAccuseDialog {

    private static final double SCREEN_H = Toolkit.getDefaultToolkit().getScreenSize().getHeight();
    private static final double STAGE_H = SCREEN_H * 0.4;
    private static final int COL_W = 33;
    private static final int PADDING = 20;
    private static final int COMBO_W = 150;

    /**
     * Constructor.
     */
    private GuessAccuseDialog() {
    }

    /**
     * Creation of the pane for the dialog.
     * 
     * @param type
     *            string to differentiate from guess or accuse.
     * @param p
     *            current player
     */
    public static void createGuessAccuseDialog(final String type, final PlayerInfo p) {
        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);
        dialog.centerOnScreen();

        final BorderPane rootPane = new BorderPane();
        rootPane.setPadding(new Insets(PADDING));
        rootPane.setStyle("-fx-background-color: #" + IconType.WINNER.getBackgound() + ";");

        final Label title = new Label();
        final VBox head = new VBox();
        head.setAlignment(Pos.CENTER);
        switch (type) {
        case "guess":
            title.setText("Choose a character and a weapon for your guess");
            head.getChildren().add(title);
            break;
        case "accuse":
            title.setText("Choose a character and a weapon for your final accusation");
            head.getChildren().add(title);
            final Label subtitle = new Label(
                    "Accuse only if you are sure to have the solution! If you're wrong, you lose the game.");
            head.getChildren().add(subtitle);
            subtitle.getStyleClass().add("subtitle");
            break;
        default:
            break;
        }
        rootPane.setTop(head);
        title.getStyleClass().add("title");
        BorderPane.setMargin(head, new Insets(0, 0, PADDING, 0));

        final GridPane innerPane = new GridPane();

        final ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(COL_W);
        final ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(COL_W);
        final ColumnConstraints c3 = new ColumnConstraints();
        c3.setPercentWidth(COL_W);
        innerPane.getColumnConstraints().addAll(c1, c2, c3);
        innerPane.setAlignment(Pos.CENTER);
        innerPane.setHgap(PADDING);
        innerPane.setVgap(PADDING);

        final ComboBox<CharacterCard> cmbCharacters = new ComboBox<>();
        final ComboBox<WeaponCard> cmbWeapons = new ComboBox<>();
        final ComboBox<RoomCard> cmbRooms = new ComboBox<>();
        CharacterCard.getCharacterCards().forEach(cmbCharacters.getItems()::add);
        WeaponCard.getWeaponCards().forEach(cmbWeapons.getItems()::add);
        RoomCard.getRoomCards().forEach(cmbRooms.getItems()::add);
        GridPane.setHalignment(cmbCharacters, HPos.CENTER);
        GridPane.setHalignment(cmbWeapons, HPos.CENTER);
        GridPane.setHalignment(cmbRooms, HPos.CENTER);
        cmbCharacters.setPrefWidth(COMBO_W);
        cmbWeapons.setPrefWidth(COMBO_W);
        cmbRooms.setPrefWidth(COMBO_W);
        cmbCharacters.setValue(CharacterCard.SCARLETT);
        cmbWeapons.setValue(WeaponCard.REVOLVER);
        cmbRooms.setValue(p.getRoom().get());
        cmbRooms.setDisable(true);

        final ImageView imgCharacter = new ImageView(
                new Image(MenuScene.class.getResourceAsStream(cmbCharacters.getValue().getImagePath())));
        imgCharacter.setPreserveRatio(true);
        imgCharacter.setFitHeight(STAGE_H / 2);
        GridPane.setHalignment(imgCharacter, HPos.CENTER);
        final ImageView imgWeapon = new ImageView(
                new Image(MenuScene.class.getResourceAsStream(cmbWeapons.getValue().getImagePath())));
        imgWeapon.setPreserveRatio(true);
        imgWeapon.setFitHeight(STAGE_H / 2);
        GridPane.setHalignment(imgWeapon, HPos.CENTER);
        final ImageView imgRoom = new ImageView(
                new Image(MenuScene.class.getResourceAsStream(cmbRooms.getValue().getImagePath())));
        imgRoom.setPreserveRatio(true);
        imgRoom.setFitHeight(STAGE_H / 2);
        GridPane.setHalignment(imgRoom, HPos.CENTER);

        cmbCharacters.getSelectionModel().selectedItemProperty().addListener(
                (ObservableValue<? extends CharacterCard> arg0, CharacterCard arg1, CharacterCard arg2) -> {
                    imgCharacter.setImage(new Image(MenuScene.class.getResourceAsStream((arg2).getImagePath())));
                });
        cmbWeapons.getSelectionModel().selectedItemProperty()
                .addListener((ObservableValue<? extends WeaponCard> arg0, WeaponCard arg1, WeaponCard arg2) -> {
                    imgWeapon.setImage(new Image(MenuScene.class.getResourceAsStream((arg2).getImagePath())));
                });
        cmbRooms.getSelectionModel().selectedItemProperty()
                .addListener((ObservableValue<? extends RoomCard> arg0, RoomCard arg1, RoomCard arg2) -> {
                    imgRoom.setImage(new Image(MenuScene.class.getResourceAsStream((arg2).getImagePath())));
                });

        innerPane.add(cmbCharacters, 0, 0);
        innerPane.add(imgCharacter, 0, 1);
        innerPane.add(cmbWeapons, 1, 0);
        innerPane.add(imgWeapon, 1, 1);
        innerPane.add(cmbRooms, 2, 0);
        innerPane.add(imgRoom, 2, 1);

        final Button btnCancel = new Button("CANCEL");
        GridPane.setHalignment(btnCancel, HPos.CENTER);
        final Button btnOk = new Button(type.toUpperCase(new Locale("en")));
        GridPane.setHalignment(btnOk, HPos.CENTER);
        innerPane.add(btnCancel, 0, 2);
        innerPane.add(btnOk, 2, 2);

        rootPane.setCenter(innerPane);

        btnOk.setOnAction(e -> {
            dialog.close();

            final CharacterCard character = cmbCharacters.getValue();
            final WeaponCard weapon = cmbWeapons.getValue();
            final RoomCard room = cmbRooms.getValue();
            switch (type) {
            case "guess":
                Controller.getController().guess(room, weapon, character);
                break;
            case "accuse":
                Controller.getController().accuse(room, weapon, character);
                break;
            default:
                break;
            }
        });

        btnCancel.setOnAction(e -> {
            dialog.close();
        });

        final Scene scene = new Scene(rootPane);
        scene.getStylesheets().add("/style/style.css");
        dialog.initOwner(ViewImpl.getPrimaryStage());
        dialog.setResizable(false);
        dialog.setScene(scene);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.show();
    }
}