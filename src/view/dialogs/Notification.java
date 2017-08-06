package view.dialogs;

import java.awt.Toolkit;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import utilities.enumerations.IconType;

/**
 * Class to display informations during the game.
 */

public final class Notification implements Dialog {
    private static final double SCREEN_W = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
    private static final double MIN_STAGE_W = SCREEN_W * 0.25;
    private static final double MAX_STAGE_W = SCREEN_W * 0.5;
    private static final int PADDING = 20;
    private static final int LABEL_HEIGHT = 120;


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

        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);
        dialog.centerOnScreen();

        final VBox rootPane = new VBox();
        rootPane.setMinWidth(MIN_STAGE_W);
        rootPane.setMaxWidth(MAX_STAGE_W);
        rootPane.setPadding(new Insets(PADDING));
        rootPane.setAlignment(Pos.CENTER);
        rootPane.setSpacing(PADDING);
        rootPane.setStyle("-fx-background-color: #" + icon.getBackgound() + ";");

        final HBox innerPane = new HBox();
        innerPane.setAlignment(Pos.CENTER_LEFT);
        innerPane.setSpacing(PADDING);

        final ImageView imageIcon = new ImageView(icon.getIconPath());
        imageIcon.setFitHeight(100);
        imageIcon.setPreserveRatio(true);
        final Label label = new Label(content);
        label.setWrapText(true);
        label.setMaxHeight(LABEL_HEIGHT);
        innerPane.getChildren().add(imageIcon);
        innerPane.getChildren().add(label);

        rootPane.getChildren().add(innerPane);
        final Button btnOk = new Button("OK");
        rootPane.getChildren().add(btnOk);

        btnOk.setOnAction(e -> {
            dialog.close();
        });

        final Scene scene = new Scene(rootPane);
        scene.getStylesheets().add("/style/style.css");
        dialog.initOwner(stage);
        dialog.setResizable(false);
        dialog.setScene(scene);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.showAndWait();
    }
}