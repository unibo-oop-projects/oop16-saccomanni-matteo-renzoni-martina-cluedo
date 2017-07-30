package view;

import java.awt.Toolkit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javafx.application.Application;
import model.board.Position;
import model.player.PlayerInfo;
import utilities.enumerations.IconType;
import utilities.enumerations.RoomCard;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;
import view.board.BoardScene;
import view.drawwindow.Notification;
import view.setupgame.SetUpGameScene;

/**
 * Class which implements the View Interface.
 * 
 */
public class ViewImpl extends Application implements View {

    private static final String ICON = "images/logo.jpg";
    /**
     * Magic number for the dimension of the image.
     */
    public static final int NUM300 = 300;
    /**
     * screen height.
     */
    public static final double SCREEN_H = Toolkit.getDefaultToolkit().getScreenSize().getHeight();
    /**
     * screen width.
     */
    public static final double SCREEN_W = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
    /**
     * Board height.
     */
    public static final double BOARD_H = SCREEN_H * 0.95;
    private static Stage primaryStage;

    private Map<String, ImageView> playersImage;

    /**
     * Utility method to set the Stage.
     * 
     * @param stage
     *            stage to set.
     */
    public static void setPrimaryStage(final Stage stage) {
        ViewImpl.primaryStage = stage;
    }

    /**
     * Utility method to get the Stage.
     * 
     * @return stage stage to get.
     */
    public static Stage getPrimaryStage() {
        return ViewImpl.primaryStage;
    }

    @Override
    public void init(final String... args) {
        Application.launch(ViewImpl.class);
    }

    @Override
    public void start(final Stage arg0) {

        ViewImpl.setPrimaryStage(arg0);
        final Scene scene = new Scene(MenuScene.createPane());
        getPrimaryStage().setHeight(SCREEN_H);
        getPrimaryStage().setWidth(SCREEN_W);
        getPrimaryStage().getIcons().add(new Image(ICON));
        getPrimaryStage().setFullScreen(true);
        getPrimaryStage().setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        getPrimaryStage().centerOnScreen();
        getPrimaryStage().setOnCloseRequest(evt -> {
            evt.consume();
        });
        getPrimaryStage().setScene(scene);
        getPrimaryStage().show();
        getPrimaryStage().setResizable(false);
    }

    @Override
    public void switchScene(final String newScene) {
        Parent scene = null;
        System.out.println("switchscene dove sei " + newScene);
        switch (newScene) {
        case "MENUSCENE":
            System.out.println("switchscene dove sei " + newScene);
            try {
                scene = MenuScene.createPane();
                System.out.println("scene = MenuScene.createPane();");
                getPrimaryStage().getScene().setRoot(scene);
                System.out.println(" getPrimaryStage().getScene().setRoot(scene);");
            } catch (Exception e) {
                e.printStackTrace();
            }
            break;
        case "SETUPGAME":

            scene = SetUpGameScene.createPane();
            getPrimaryStage().getScene().setRoot(scene);
            break;

        default:
            if (newScene.contains("GUESS") || newScene.contains("ACCUSE")) {
                Notification.drawDialogType(newScene);
            }

            break;

        }
    }

    @Override
    public void switchScene(final String newScene, final List<PlayerInfo> l) {
        Parent scene = null;
        playersImage = new HashMap<>();
        scene = BoardScene.createPane(l, playersImage);
        getPrimaryStage().getScene().setRoot(scene);
    }

    /*
     * @Override public Map<Card, Pair<Boolean, String>> getNotes() { return
     * BoardScene.getNotes(); }
     */

    @Override
    public void drawNotification(final String str, final IconType icon) {
        Notification.drawNotification(getPrimaryStage(), str, icon);
    }

    @Override
    public void showExitSave() {
    }

    @Override
    public void updatePlayerPosition(final String p, final Position pos) {

        if (playersImage.containsKey(p)) {

            BoardScene.updatePlayerPos(playersImage.get(p), pos);

        }

    }

    @Override
    public void removePawnPlayer(final String p) {

        if (playersImage.containsKey(p)) {

            BoardScene.removePlayerPos(playersImage.get(p));
            playersImage.remove(p);
        }

    }

    @Override
    public void showSavedGame(final List<String> savedgame) {
    }

    @Override
    public void showReachableRooms(final Set<RoomCard> r, final int d) {
        Notification.drawDialogType("choose");
    }

    @Override
    public void updateNextPlayerView(final PlayerInfo pAttual) {
        BoardScene.updateCurrentAvatar(pAttual.getName().getImagePath());

        refreshHistoryCurrentPlayer(pAttual.getHistory());

        // BoardScene.updateNote(pAttual.getNotes());

    }

    @Override
    public void refreshHistoryCurrentPlayer(final List<String> list) {
        BoardScene.refreshPlayerHistory(list);
    }

    @Override
    public void updateHistoryCurrentPlayer(final String a) {
        BoardScene.updatePlayerHistory(a);
    }

}