package view;

import java.util.List;
import java.util.Set;

import javafx.application.Application;
import javafx.stage.Stage;
import model.player.Player;
import utilities.enumerations.Room;

/**
 * Class which implements the View Interface. 
 * 
 */
public class ViewImpl extends Application implements View {

    @Override
    public void init(final String[] args) {
        launch(args);
     }

    @Override
    public void start(final Stage primaryStage) throws Exception {
        // TODO Auto-generated method stub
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
    public void disableAccuse() {
        // TODO Auto-generated method stub
    }

    @Override
    public void disableGuess() {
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
    public void enableButtonsGuessAccused() {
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
