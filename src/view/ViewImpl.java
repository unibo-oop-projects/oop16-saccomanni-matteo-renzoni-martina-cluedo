package view;

import java.awt.Toolkit;
import java.util.List;
import java.util.Set;
import application.ViewObserver;
import javafx.application.Application;
import model.player.PlayerInfo;
import utilities.enumerations.IconType;
import utilities.enumerations.RoomCard;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;
import model.player.Player;
import view.board.BoardScene;
import view.drawwindow.Notification;
import view.setupgame.SetUpGameScene;

/**
 * Class which implements the View Interface.
 * 
 */
public class ViewImpl extends Application implements View {

    // private static final String BACKGROUNDDIALOG =
    // "images/backgroundDialog.png";
    private static final String ICON = "images/logo.jpg";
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

    @Override
    public void setObserver(final ViewObserver observer) {
    }

    /**
     * Utility method to set the Stage.
     * 
     * @param stage
     *            stage to set.
     */
    public void setPrimaryStage(final Stage stage) {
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
    public void init(final String[] args) {
        Application.launch(ViewImpl.class);
    }

    @Override
    public void start(final Stage arg0) throws Exception {

        this.setPrimaryStage(arg0);
        Scene scene = new Scene(MenuScene.createScene());
        //scene.setFill(Color.BLUE);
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
    public void setCurrentPlayer(final PlayerInfo player) {

    }

    @Override
    public void switchScene(final String newScene) {
        Parent scene = null;
        switch (newScene) {
        case "MENUSCENE":{
            scene = MenuScene.createScene();
            getPrimaryStage().getScene().setRoot(scene);
        }break;
        case "SETUPGAME": {
            scene = SetUpGameScene.createScene();
            getPrimaryStage().getScene().setRoot(scene);
            //ci entra e crea la schermata, ma non la apre.
        }
            break;
        case "GUESS": {
            Notification.drawGuessDialog("Try to guess!");
        }
            break;
        case "ACCUSE": {
            Notification.drawGuessDialog("Try your formal accuse!");
        }
            break;
        default: {
            System.out.println("NON CI DEVO FINIRE QUA!");
        }
            break;

        }
    }

    @Override
    public void switchScene(final String newScene, final List<PlayerInfo> l) {
        Parent scene = null;
        if (l.get(0) instanceof Player) {
            scene = BoardScene.createScene(l);
        }
        getPrimaryStage().getScene().setRoot(scene);
    }

    @Override
    public String getNotes() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void refreshHistoryCurrentPlayer(final String str) {
        // TODO Auto-generated method stub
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
    public void updatePlayerPosition(final PlayerInfo player) {
        // TODO Auto-generated method stub
    }

    @Override
    public void showSavedGame(final List<String> savedgame) {
        // TODO Auto-generated method stub
    }

    @Override
    public void showReachableRooms(final Set<RoomCard> r, final int d) {
        Notification.drawGuessDialog("choose");
    }

}
