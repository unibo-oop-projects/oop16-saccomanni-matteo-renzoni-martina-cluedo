package view;

import java.util.List;
import java.util.Set;
import javafx.application.Application;
import model.player.PlayerInfo;
import utilities.enumerations.RoomCard;

/**
 * Class which implements the View Interface. 
 * 
 */
public class ViewImpl implements View {

    @Override
    public void init(final String[] args) {
        Application.launch(MenuScene.class);
    }


    @Override
    public String getNotes() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void setCurrentPlayer(final PlayerInfo player) {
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
    public void updatePlayerPosition(final PlayerInfo player) {
        // TODO Auto-generated method stub
    }

    @Override
    public void showSavedGame(final List<String> savedgame) {
        // TODO Auto-generated method stub
    }


    @Override
    public void showReachableRooms(Set<RoomCard> r, int d) {
        // TODO Auto-generated method stub
    }

}
