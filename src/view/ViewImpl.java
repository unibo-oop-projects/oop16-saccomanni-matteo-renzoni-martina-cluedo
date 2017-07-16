package view;

import java.awt.Toolkit;
import java.util.List;
import java.util.Set;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCombination;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.player.Player;
import utilities.enumerations.Room;
import view.board.BoardScene;
import view.selectcardsol.SelectCardSolScene;
import view.setupgame.SetUpGameScene;
import view.uploadgame.UpLoadGameScene;

/**
 * Class which implements the View Interface.
 * 
 */
public class ViewImpl extends Application implements View {

    private static final String BACKGROUNDDIALOG = "images/backgroundDialog.png";
    private static final String ICON = "images/logo.jpg";
    public static final double SCREEN_H = Toolkit.getDefaultToolkit().getScreenSize().getHeight();
    public static final double SCREEN_W = Toolkit.getDefaultToolkit().getScreenSize().getWidth();
    public static final double BOARD_H = SCREEN_H * 0.95;
    private static Stage primaryStage;

    @Override
    public void init(final String[] args) {
        Application.launch(MenuScene.class);
    }

    @Override
    public void setObserver(ViewObserver observer) {
    }
    
    
    public void setPrimaryStage(Stage a) {
        ViewImpl.primaryStage = a;
    }

    public Stage getPrimaryStage() {
        return ViewImpl.primaryStage;
    }
    
    @Override
    public void start(Stage arg0) throws Exception {
        
        this.setPrimaryStage(arg0);
        Scene scene = MenuScene.createScene();
       // scene.setFill(Color.BLUE);
        getPrimaryStage().getIcons().add(new Image(ICON));
        getPrimaryStage().setFullScreen(true);
        getPrimaryStage().setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        getPrimaryStage().centerOnScreen();
        getPrimaryStage().setResizable(false);
        getPrimaryStage().setScene(scene);
        getPrimaryStage().show();
    }


    @Override
    public void switchStage(String newScene) {
        Parent scene=null;
        switch (newStage){
           
            case "SETUPGAMESCENE":{
                scene = SetUpGameScene.createScene();
            }break;
            case "SELECTCARDSOLSCENE":{
                scene = SelectCardSolScene.createScene();
            }break;
        }
     getPrimaryStage().getScene().setRoot(scene);
    }

    @Override
    public void switchStage(String newScene, List<Object> l) {
        Parent scene=null;
        if ( l.get(0) instanceof String ){
             scene = UpLoadGameScene.createScene(l);
            }else if( l.get(0) instanceof Player ){ 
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
    public void setCurrentPlayer(final Player player) {
        // TODO Auto-generated method stub
    }

    @Override
    public void refreshHistoryCurrentPlayer(final String str) {
        // TODO Auto-generated method stub
    }

    @Override
    public void drawNotification(final String str) {
        // TODO Auto-generated method stub
    }

    @Override
    public void showExitSave() {
        // TODO Auto-generated method stub
    }

    @Override
    public void showReachableRooms(final Set<Room> r, final int d) {
        // TODO Auto-generated method stub
    }

    @Override
    public void updatePlayerPosition(final Player player) {
        // TODO Auto-generated method stub
    }

    @Override
    public void showSavedGame(final List<String> savedgame) {
        // TODO Auto-generated method stub
    }

}
