package view.setupgame;

import java.awt.Toolkit;
import java.util.HashMap;
import java.util.Map;
import application.Controller;
import application.ViewObserver;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.geometry.Side;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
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
import utilities.Pair;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.PlayerType;
import view.MenuScene;

/**
 * Scene to start a new game where you can choose the Players characteristics.
 * 
 */
public final class SetUpGameScene {
    /**
     * Magic Number for the dimensions of the different columns or the row of
     * the scene.
     */
    public static final int NUM30 = 30;
    /**
     * Magic Number for the dimensions of the different columns or the row of
     * the scene.
     */
    public static final int NUM40 = 40;
    /**
     * Magic Number for the dimensions of the different columns or the row of
     * the scene.
     */
    public static final int NUM60 = 60;
    /**
     * Magic Number for the dimensions of the different columns or the row of
     * the scene.
     */
    public static final int NUM10 = 10;
    /**
     * Magic Number for the dimensions of the different columns or the row of
     * the scene.
     */
    public static final int NUM15 = 15;
    /**
     * Magic Number for the dimensions of the different columns or the row of
     * the scene.
     */
    public static final int NUM70 = 70;
    /**
     * Magic Number for the dimensions of the different columns or the row of
     * the scene.
     */
    public static final int NUM8 = 8;

    private static final String BACKGROUND = "icons/background.png";

    /**
     * Constructor.
     */
    private SetUpGameScene() {

    }

    /**
     * Create the set up game scene.
     * 
     * @return pane pane to show.
     */
    public static Parent createPane() {
        final ViewObserver observer = Controller.getController();

        final GridPane pane = new GridPane();
        pane.setAlignment(Pos.CENTER);
        final Button back = new Button("BACK");

        Label label = null;
        label = new Label("Select characters:");
        GridPane.setHalignment(label, HPos.CENTER);
        pane.add(label, 1, 0);
        label = new Label("Player type:");
        GridPane.setHalignment(label, HPos.CENTER);
        pane.add(label, 2, 0);

        int i = 1;
        final ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(NUM30);
        final ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(NUM40);
        final ColumnConstraints c3 = new ColumnConstraints();
        c3.setPercentWidth(NUM30);

        pane.getColumnConstraints().addAll(c1, c2, c3);
        Map<CharacterCard, Pair<ComboBox, ComboBox>> selections = new HashMap<CharacterCard, Pair<ComboBox, ComboBox>>();

        for (final CharacterCard personaggio : CharacterCard.getCharacterCards()) {
            label = (new Label(personaggio.toString()));

            final ImageView iv = new ImageView(
                    new Image(MenuScene.class.getResourceAsStream(personaggio.getImagePath())));
            iv.setPreserveRatio(true);
            iv.setFitHeight(100);
            label.setGraphic(iv);
            GridPane.setHalignment(label, HPos.LEFT);
            pane.add(label, 0, i);
            i++;
        }

        ComboBox<String> comboBox1 = null;
        ComboBox<String> comboBox2 = null;

        int j = 1;
        for (final CharacterCard pers : CharacterCard.getCharacterCards()) {

            comboBox1 = new ComboBox<String>();
            comboBox1.getItems().addAll("YES", "NO");
            comboBox1.setValue("NO");

            GridPane.setHalignment(comboBox1, HPos.CENTER);
            pane.add(comboBox1, 1, j);
            comboBox2 = new ComboBox();
            comboBox2.getItems().addAll("AI", "HUMAN");
            comboBox2.setValue("HUMAN");
            GridPane.setHalignment(comboBox2, HPos.CENTER);
            pane.add(comboBox2, 2, j);

            selections.put(pers, new Pair(comboBox1, comboBox2));
            j++;
        }

        final GridPane panelCenter = new GridPane();

        final RowConstraints r1 = new RowConstraints();
        r1.setPercentHeight(NUM15);
        final RowConstraints r2 = new RowConstraints();
        r2.setPercentHeight(NUM70);
        final RowConstraints r3 = new RowConstraints();
        r3.setPercentHeight(NUM8);
        final RowConstraints r4 = new RowConstraints();
        r4.setPercentHeight(NUM8);

        panelCenter.getColumnConstraints().addAll(c1, c2, c3);
        panelCenter.getRowConstraints().addAll(r1, r2, r3, r4);

        final BackgroundPosition pos = new BackgroundPosition(Side.LEFT, 0, false, Side.TOP, 0, false);
        final BackgroundSize size = new BackgroundSize(10, 10, false, false, false, false);

        GridPane.setHalignment(pane, HPos.CENTER);
        panelCenter.add(pane, 1, 1);
        panelCenter.add(new Label("CHOOSE PLAYERS"), 1, 0);
        panelCenter.setPrefSize(Toolkit.getDefaultToolkit().getScreenSize().getWidth(),
                Toolkit.getDefaultToolkit().getScreenSize().getHeight());

        final Button confirm = new Button("CONFIRM");

        panelCenter.add(confirm, 2, 2);
        panelCenter.add(back, 2, 3);

        confirm.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent arg0) {
                final Map<CharacterCard, PlayerType> l = new HashMap<>();

                for (final CharacterCard chiave : selections.keySet()) {
                    final Pair<ComboBox, ComboBox> scelteUtente = selections.get(chiave);
                    if (scelteUtente.getX().getValue().equals("YES")) {
                        l.put(chiave,
                                scelteUtente.getY().getValue().equals("HUMAN") ? PlayerType.HUMAN : PlayerType.AI);
                    }
                }
                observer.startClick(l);
            }
        });

        back.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent arg0) {
                observer.switchScene("MENUSCENE");
            }
        });

        for (final CharacterCard pers : CharacterCard.getCharacterCards()) {
            System.out.println(" \n " + pers.toString() + " " + selections.get(pers).getX().getValue() + " "
                    + selections.get(pers).getY().getValue());
        }

        panelCenter.setBackground(new Background(new BackgroundImage(new Image(BACKGROUND), BackgroundRepeat.REPEAT,
                BackgroundRepeat.REPEAT, pos, size)));

        final ScrollPane scroll = new ScrollPane(panelCenter);

        scroll.setVbarPolicy(ScrollBarPolicy.AS_NEEDED);
        scroll.setHbarPolicy(ScrollBarPolicy.NEVER);

        return scroll;
    }
}