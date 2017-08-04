package view.dialogs;

import java.awt.Toolkit;
import java.util.Set;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import model.cards.Card;
import utilities.enumerations.IconType;
import view.ViewImpl;

/**
 * Dialog which show your cards.
 *
 */
public final class CardsDialog {
    private static final double SCREEN_H = Toolkit.getDefaultToolkit().getScreenSize().getHeight();
    private static final double SCREEN_W = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
    private static final double IMG_H = SCREEN_H * 0.2;
    private static final int PADDING = 20;

    /**
     * Constructor.
     */
    private CardsDialog() {
    }

    /**
     * Creation of the pane for the dialog.
     * 
     * @param set
     *            set of cards associated to a player.
     */
    public static void createCardsDialog(final Set<Card> set) {
        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);
        dialog.centerOnScreen();

        final GridPane rootPane = new GridPane();
        rootPane.setAlignment(Pos.CENTER);
        rootPane.setPadding(new Insets(PADDING));
        rootPane.setHgap(PADDING);
        rootPane.setVgap(PADDING);
        rootPane.setMinWidth(SCREEN_W * 0.5);
        rootPane.setMaxWidth(SCREEN_W * 0.5);
        rootPane.setStyle("-fx-background-color: #" + IconType.WINNER.getBackgound() + ";");

        final Label title = new Label("Your cards");
        GridPane.setHalignment(title, HPos.CENTER);
        rootPane.add(title, 0, 0);
        title.getStyleClass().add("title");

        final FlowPane body = new FlowPane();
        body.setMinWidth(SCREEN_W * 0.5);
        body.setAlignment(Pos.CENTER);
        for (final Card c : set) {
            final ImageView imgCard = new ImageView();
            imgCard.setPreserveRatio(true);
            imgCard.setFitHeight(IMG_H);
            imgCard.setImage(new Image(c.getImagePath()));
            final Tooltip tooltip = new Tooltip();
            tooltip.setText(c.toString());
            Tooltip.install(imgCard, tooltip);
            body.getChildren().add(imgCard);
        }
        rootPane.add(body, 0, 1);
        GridPane.setHalignment(body, HPos.CENTER);

        final Button btnOk = new Button("CLOSE");
        GridPane.setHalignment(btnOk, HPos.CENTER);
        rootPane.add(btnOk, 0, 2);

        btnOk.setOnAction(e -> {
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