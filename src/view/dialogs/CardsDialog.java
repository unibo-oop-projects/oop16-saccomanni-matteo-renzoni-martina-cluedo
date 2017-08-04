package view.drawwindow;

import java.util.Set;
import javafx.geometry.Pos;
import javafx.geometry.Side;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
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
    public static final int NUM20 = 20;
    /**
     * Magic number for the dimension of row or column in percent for the grid
     * pane.
     */
    public static final int NUM60 = 60;

    /**
     * Constructor.
     */
    private CardsDialog() {
    }

    /**
     * Creaction of the pane for the dialog.
     * 
     * @param set
     *            set of cards associated to a player.
     */
    public static void createCardsDialog(final Set<Card> set) {

        final GridPane pane = new GridPane();

        pane.setAlignment(Pos.CENTER);

        final ColumnConstraints c1 = new ColumnConstraints();
        pane.getColumnConstraints().add(c1);
        final RowConstraints r1 = new RowConstraints();
        r1.setPercentHeight(NUM20);
        final RowConstraints r2 = new RowConstraints();
        r2.setPercentHeight(NUM60);
        final RowConstraints r3 = new RowConstraints();
        r3.setPercentHeight(NUM20);
        pane.getRowConstraints().addAll(r1, r2, r3);

        final Button ok = new Button("OK");
        pane.add(ok, 0, 2);

        final Stage dialog = new Stage();
        dialog.initStyle(StageStyle.UNDECORATED);

        pane.add(new Label("Your Cards."), 0, 0);

        final FlowPane body = new FlowPane();

        ImageView ivwea = null;

        for (final Card c : set) {
            ivwea = new ImageView();
            ivwea.setPreserveRatio(true);
            ivwea.setFitHeight(100);
            ivwea.setImage(new Image(c.getImagePath()));
            body.getChildren().add(ivwea);

        }
        pane.add(body, 0, 1);

        ok.setOnAction(e -> {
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
