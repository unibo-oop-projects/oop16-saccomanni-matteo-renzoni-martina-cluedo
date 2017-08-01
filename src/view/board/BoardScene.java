package view.board;

import java.awt.Color;
import java.awt.Toolkit;
import java.util.List;
import java.util.Map;
import application.Controller;
import application.ViewObserver;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Side;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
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
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import model.board.Position;
import model.cards.Card;
import model.player.PlayerInfo;
import utilities.enumerations.RoomCard;

/**
 * Graphical User Interface in javaFx for the principal game scene.
 *
 */
public final class BoardScene {
    private static final String BOARD = "images/board.png";
    private static final String BACKGROUND = "icons/background.png";

    /**
     * Magic number for the dimension of the image.
     */
    public static final int NUM300 = 300;
    /**
     * Magic number to adjust things in the right column or row in grid pane.
     */
    public static final int NUM1 = 1;
    /**
     * Magic number to adjust things in the right column or row in grid pane.
     */
    public static final int NUM2 = 2;
    /**
     * Magic number to adjust things in the right column or row in grid pane.
     */
    public static final int NUM3 = 3;
    /**
     * Magic number to adjust things in the right column or row in grid pane.
     */
    public static final int NUM4 = 4;
    /**
     * Magic number to adjust things in the right column or row in grid pane.
     */
    public static final int NUM5 = 5;
    /**
     * Magic number to adjust things in the right column or row in grid pane.
     */
    public static final int NUM6 = 6;
    /**
     * Magic Number for the dimensions of the different columns or the row of
     * the scene.
     */
    public static final int NUM8 = 8;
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
    public static final int NUM30 = 30;
    /**
     * Magic Number for the dimensions of the different columns or the row of
     * the scene.
     */
    public static final int NUM50 = 50;
    /**
     * Magic Number for the dimensions of the different columns or the row of
     * the scene.
     */
    public static final int NUM40 = 40;
    /**
     * Magic Number for dimensions settings.
     */
    public static final int NUM20 = 20;
    /**
     * Magic Number for notes dimensions.
     */
    public static final int NUM600 = 600;
    /**
     * Magic Number for scroll preferite size.
     */
    public static final int NUM120 = 120;

    /**
     * Screen Height.
     */
    public static final double SCREEN_H = Toolkit.getDefaultToolkit().getScreenSize().getHeight();
    /**
     * Screen Width.
     */
    public static final double SCREEN_W = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
    /**
     * Board Height.
     */
    public static final double BOARD_H = SCREEN_H * 0.95;
    /**
     * ToolBar Width.
     */
    public static final double TOOLBAR_W = SCREEN_W * NUM20 / 100;
    private static final double BOARD_START_POSITION_X = (SCREEN_W - BOARD_H - 2 * TOOLBAR_W) / 2;
    private static final double BOARD_START_POSITION_Y = (SCREEN_H - BOARD_H) / 2;
    private static final double CELL_SIZE = BOARD_H / 19;

    private static ListView<String> listView = new ListView<String>();
    private static final ObservableList<String> items = FXCollections.observableArrayList();
    private static ImageView avatar;
    private static Notes notes;
    private static TextArea ta = new TextArea();

    /**
     * Constructor.
     */
    private BoardScene() {

    }

    /**
     * Method which create the game scene.
     * 
     * @param l
     *            list of player selected to play.
     * @param mapImage
     *            map which accociate pawn to players.
     * @return pane to show.
     */
    public static Parent createPane(final List<PlayerInfo> l, final Map<String, ImageView> mapImage) {

        final ViewObserver observer = Controller.getController();
        final GridPane pane = new GridPane();
        final BorderPane centerPane = new BorderPane();

        final BackgroundPosition pos = new BackgroundPosition(Side.LEFT, BOARD_START_POSITION_X, false, Side.TOP,
                BOARD_START_POSITION_Y, false);
        final BackgroundSize size = new BackgroundSize(BOARD_H, BOARD_H, false, false, false, false);

        final Background bg = new Background(new BackgroundImage(new Image(BOARD), BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT, pos, size));
        centerPane.setBackground(bg);

        final double pawnHeight = CELL_SIZE * 0.8;
        ImageView pawnIm = null;
        for (final PlayerInfo p : l) {
            pawnIm = new ImageView(p.getName().getPawnPath());
            pawnIm.setFitHeight(pawnHeight);
            pawnIm.setPreserveRatio(true);
            centerPane.getChildren().add(pawnIm);
            updatePlayerPos(pawnIm, p.getPosition());
            mapImage.put(p.getName().toString(), pawnIm);
        }

        final GridPane rightPane = new GridPane();
        rightPane.setAlignment(Pos.CENTER);
        final Button guess = new Button("GUESS");
        final Button accuse = new Button("ACCUSE");
        final Button endturn = new Button("END TURN");
        final Button giveup = new Button("GIVE UP");
        final Button quit = new Button("QUIT");

        ImageView cardsIm = new ImageView();
        final Button showCards = new Button("CARDS");
        cardsIm = new ImageView("images/initlogo.jpg");
        cardsIm.setFitHeight(pawnHeight);
        cardsIm.setPreserveRatio(true);
        showCards.setGraphic(cardsIm);
        showCards.setText("Your cards!");

        avatar = new ImageView();
        avatar.setFitHeight(NUM300);
        avatar.setPreserveRatio(true);
        rightPane.add(avatar, 0, 0);
        rightPane.add(guess, 0, NUM1);
        rightPane.add(accuse, 0, NUM2);
        rightPane.add(endturn, 0, NUM3);
        rightPane.add(giveup, 0, NUM4);
        rightPane.add(quit, 0, NUM5);
        rightPane.add(showCards, 0, NUM6);

        final ComboBox<Card> comboBoxRoom = new ComboBox<>();

        for (final RoomCard room : RoomCard.getRoomCards()) {
            comboBoxRoom.getItems().add(room);
        }
        comboBoxRoom.setValue(RoomCard.BILLIARDS);
        comboBoxRoom.getValue();

        final GridPane leftPane = new GridPane();
        final RowConstraints r1 = new RowConstraints();
        r1.setPercentHeight(NUM20);
        final RowConstraints r2 = new RowConstraints();
        r2.setPercentHeight(NUM50);
        final RowConstraints r3 = new RowConstraints();
        r3.setPercentHeight(NUM20);
        leftPane.getRowConstraints().addAll(r1, r2, r3);

        leftPane.setPadding(new Insets(10, 10, 10, 10));

        notes = new Notes();

        final BorderPane historyPane = new BorderPane();
        historyPane.setCenter(listView);

        leftPane.add(historyPane, 0, 0);
        notes.setMinHeight(NUM600);
        leftPane.add(notes, 0, 1);
        ta.setText("TEXT AREA");
        ta.setVisible(true);
        final ScrollPane scroll = new ScrollPane(ta);
        scroll.setPrefSize(NUM120, NUM120);
        scroll.setVbarPolicy(ScrollBarPolicy.AS_NEEDED);
        scroll.setHbarPolicy(ScrollBarPolicy.AS_NEEDED);
        leftPane.add(scroll, 0, 2);

        final ColumnConstraints c1 = new ColumnConstraints();
        c1.setPercentWidth(NUM20);
        final ColumnConstraints c2 = new ColumnConstraints();
        c2.setPercentWidth(NUM60);
        final ColumnConstraints c3 = new ColumnConstraints();
        c3.setPercentWidth(NUM20);
        pane.getColumnConstraints().addAll(c1, c2, c3);

        pane.add(leftPane, 0, 0);
        leftPane.setBackground(new Background(new BackgroundImage(new Image(BACKGROUND), BackgroundRepeat.REPEAT,
                BackgroundRepeat.REPEAT, pos, size)));
        rightPane.setBackground(new Background(new BackgroundImage(new Image(BACKGROUND), BackgroundRepeat.REPEAT,
                BackgroundRepeat.REPEAT, pos, size)));
        pane.add(centerPane, 1, 0);
        pane.add(rightPane, 2, 0);
        centerPane.setMinHeight(SCREEN_H);
        centerPane.setMinWidth(SCREEN_H);
        rightPane.setMinHeight(SCREEN_H);
        leftPane.setMinHeight(SCREEN_H);

        guess.setOnAction(e -> {
            observer.guessClick();
        });
        accuse.setOnAction(e -> {
            observer.accuseClick();
        });
        endturn.setOnAction(e -> {
            observer.endTurnClick();
        });
        giveup.setOnAction(e -> {
            observer.giveUp();
        });

        quit.setOnAction(e -> {
            observer.quitClick();
        });

        showCards.setOnAction(e -> {
            observer.showCardsClick();

        });
        return pane;

    }

    /**
     * To update the right Avatar and match with the right player.
     * 
     * @param path
     *            the path of the image.
     */
    public static void updateCurrentAvatar(final String path) {
        avatar.setImage(new Image(path));
    }

    /**
     * Method called to update the notes in every turn for the player who is
     * playing.
     * 
     * @param pNotes
     *            Notes of the attual player.
     */
    public static void updateNote(final Map<Card, Boolean> pNotes) {
        notes.setNotes(pNotes);
    }

    /**
     * Method which take the notes from the view.
     * 
     * @return the notes updated from the view by the player.
     */
    public static Map<Card, Boolean> getNotes() {
        return Notes.getNotes();
    }

    /**
     * To update player position on the board on screen.
     * 
     * @param pawnImage
     *            the right pawn accociate to the character.
     * @param position
     *            new position to update.
     */
    public static void updatePlayerPos(final ImageView pawnImage, final Position position) {
        final double pawnStartPosX = BOARD_START_POSITION_X + position.getX() * CELL_SIZE
                + pawnImage.getBoundsInParent().getWidth() / 2 + 1;
        final double pawnStartPosY = BOARD_START_POSITION_Y + position.getY() * (CELL_SIZE)
                + (CELL_SIZE - pawnImage.getFitHeight()) / 2;

        pawnImage.setX(pawnStartPosX);
        pawnImage.setY(pawnStartPosY);

    }

    /**
     * Set invisible the pawn of the player after give up or lose of the player.
     * 
     * @param pawnImage
     *            the image associate at the player removed.
     */
    public static void removePlayerPos(final ImageView pawnImage) {
        pawnImage.setVisible(false);

    }

    /**
     * Method to update player history during is turn.
     * 
     * @param s
     *            string to add.
     */
    public static void updatePlayerHistory(final String s) {
        listView.getItems().add(s);
    }

    /**
     * Method to refresh the player history when start his turn.
     * 
     * @param list
     *            list of the alla string to charge.
     */
    public static void refreshPlayerHistory(final List<String> list) {
        items.setAll(list);
        listView.setItems(items);
    }

    /**
     * Method to set the text area updated.
     * 
     * @param notes2
     *            string to set in the tet area.
     */
    public static void refreshTextArea(final String notes2) {
        ta.setText(notes2);
    }

    /**
     * method to get the text in the area at the end of the turn.
     * 
     * @return text in string format.
     */
    public static String getTextArea() {
        return ta.getText();
    }

}
