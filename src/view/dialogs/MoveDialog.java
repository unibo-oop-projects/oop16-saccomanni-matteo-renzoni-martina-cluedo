package view.dialogs;

import java.awt.Toolkit;

import application.Controller;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import utilities.enumerations.IconType;
import utilities.enumerations.RoomCard;
import view.MenuScene;
import view.ViewImpl;

/**
 * Dialog to choose the room to reach.
 */
public final class MoveDialog {
    private static final double SCREEN_W = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
    private static final double SCREEN_H = Toolkit.getDefaultToolkit().getScreenSize().getHeight();
    private static final double IMG_H = SCREEN_H * 0.25;
    private static final int PADDING = 20;
    private static final int COMBO_W = 150;

    /**
     * Constructor.
     */
    private MoveDialog() {
    }

    /**
     * Creation of the pane for the dialog.
     * 
     * @param dice
     *            dice result.
     */
    public static void createChooseDialog(final int dice) {
        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);
        dialog.centerOnScreen();

        final BorderPane rootPane = new BorderPane();
        rootPane.setPadding(new Insets(PADDING));
        rootPane.setStyle("-fx-background-color: #" + IconType.WINNER.getBackgound() + ";");

        final Label title = new Label("Choose a room");
        title.getStyleClass().add("title");
        BorderPane.setAlignment(title, Pos.CENTER);
        rootPane.setTop(title);

        final VBox innerPane = new VBox();
        innerPane.setPadding(new Insets(PADDING));
        innerPane.setAlignment(Pos.CENTER);
        innerPane.setSpacing(PADDING);

        final Label subtitle = new Label("The result of the dice roll is " + dice);
        subtitle.getStyleClass().add("subtitle");
        innerPane.getChildren().add(subtitle);

        final ComboBox<RoomCard> cmbRooms = new ComboBox<>();
        RoomCard.getRoomCards().forEach(cmbRooms.getItems()::add);
        cmbRooms.setValue(RoomCard.STUDIO);
        cmbRooms.setPrefWidth(COMBO_W);
        final ImageView imgRoom = new ImageView(
                new Image(MenuScene.class.getResourceAsStream((cmbRooms.getValue()).getImagePath())));
        imgRoom.setPreserveRatio(true);
        imgRoom.setFitHeight(IMG_H);
        cmbRooms.getSelectionModel().selectedItemProperty()
                .addListener((ObservableValue<? extends RoomCard> arg0, RoomCard arg1, RoomCard arg2) -> {
                    imgRoom.setImage(new Image(MenuScene.class.getResourceAsStream(arg2.getImagePath())));
                });
        innerPane.getChildren().add(cmbRooms);
        innerPane.getChildren().add(imgRoom);

        final HBox buttonsPane = new HBox();
        buttonsPane.setAlignment(Pos.CENTER);
        buttonsPane.setSpacing(PADDING);
        final Button btnCancel = new Button("STAY");
        buttonsPane.getChildren().add(btnCancel);
        final Button btnMove = new Button("MOVE");
        buttonsPane.getChildren().add(btnMove);
        innerPane.getChildren().add(buttonsPane);

        btnMove.setOnAction(e -> {
            dialog.close();
            final RoomCard r = cmbRooms.getValue();
            Controller.getController().chooseRoom(r);
        });

        btnCancel.setOnAction(e -> {
            dialog.close();
        });

        rootPane.setCenter(innerPane);
        final Scene scene = new Scene(rootPane);
        scene.getStylesheets().add("/style/style.css");
        dialog.initOwner(ViewImpl.getPrimaryStage());
        dialog.setResizable(false);
        dialog.setScene(scene);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.show();
        dialog.hide();
        dialog.setX(SCREEN_W - dialog.getWidth());
        dialog.setY(SCREEN_H - dialog.getHeight());
        dialog.show();
    }
}