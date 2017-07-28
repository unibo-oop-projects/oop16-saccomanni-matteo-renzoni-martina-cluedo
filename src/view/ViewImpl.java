package view;

import java.awt.Toolkit;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import application.ViewObserver;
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

    private java.util.Map<String, ImageView> playersImage;

  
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
        // scene.setFill(Color.BLUE);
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
        switch (newScene) {
        case "MENUSCENE":
            scene = MenuScene.createPane();
            getPrimaryStage().getScene().setRoot(scene);
            break;
        case "SETUPGAME":

            scene = SetUpGameScene.createPane();
            getPrimaryStage().getScene().setRoot(scene);
            break;
        case "GUESS":
            Notification.drawDialogType("guess");
            break;
        case "ACCUSE":
            Notification.drawDialogType("accuse");
            break;
        default:
            System.out.println("NON CI DEVO FINIRE QUA!");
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

    @Override
    public String getNotes() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void drawNotification(final String str, final IconType icon) {
        Notification.drawNotification(getPrimaryStage(), str, icon);
    }

    @Override
    public void showExitSave() {
        // TODO Auto-generated method stub
    }

    @Override
    public void updatePlayerPosition(String p, Position pos) {

        if (playersImage.containsKey(p) ){

            BoardScene.updatePlayerPos(playersImage.get(p), pos);

        }

    }

    
    @Override
    public void removePawnPlayer(PlayerInfo p) {

        if (playersImage.containsKey(p.getName().toString())) {

            BoardScene.removePlayerPos(playersImage.get(p.getName().toString()));

        }

    }
    
    @Override
    public void showSavedGame(final List<String> savedgame) {
        // TODO Auto-generated method stub
    }

    @Override
    public void showReachableRooms(final Set<RoomCard> r, final int d) {
        Notification.drawDialogType("choose");
    }

    @Override
    public void updateNextPlayerView(final PlayerInfo pAttual) {
        BoardScene.updateCurrentAvatar(pAttual.getName().getImagePath());
        
         refreshHistoryCurrentPlayer(pAttual.getHistory());
    }

    @Override
    public void refreshHistoryCurrentPlayer(final List<String> list) {
        // TODO Auto-generated method stub
        BoardScene.refreshPlayerHistory(list);
    }

    @Override
    public void updateHistoryCurrentPlayer(final String a) {
        // TODO Auto-generated method stub
        BoardScene.updatePlayerHistory(a);
    }

   

}