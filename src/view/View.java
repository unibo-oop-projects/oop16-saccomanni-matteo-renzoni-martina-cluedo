package view;

import java.util.List;
import java.util.Map;
import model.board.Position;
import model.cards.Card;
import model.player.PlayerInfo;
import utilities.enumerations.IconType;

/**
 * 
 * View Interface.
 *
 */
public interface View {

    /**
     * Show a notification on screen.
     * 
     * @param str
     *            string of what have to show.
     * @param icon
     *            icon to show in the window.
     */
    void drawNotification(String str, IconType icon);

    /**
     * Method which show Exit or/and Save the play after quitclick.
     */
    void showExitSave();

    /**
     * Show on screen the list of rooms.
     * 
     * @param d
     *            dice result.
     */
    void showRooms(int d);

    /**
     * Change position of a player if it move.
     * 
     * @param p
     *            player to update the position.
     * @param pos
     *            new position of the player to update in the view.
     */
    void updatePlayerPosition(String p, Position pos);

    /**
     * Show the list of saved game on screen.
     * 
     * @param savedgame
     *            list of the saved games.
     */
    void showSavedGame(List<String> savedgame);

    /**
     * Method that Launch the view application.
     * 
     * @param args
     *            default args
     */
    void init(String... args);

    /**
     * Switch the stage to change scene on screen.
     * 
     * @param newScene
     *            the new scene to show.
     */
    void switchScene(String newScene);

    /**
     * Switch the stage to change scene on screen with more paramiter.
     * 
     * @param newScene
     *            the new scene to show
     * @param list
     *            list of string
     */
    void switchScene(String newScene, List<PlayerInfo> list);

    /**
     * Update avatar, notes and history for the player.
     * 
     * @param pAttual
     *            the player which is the turn to update.
     */
    void updateNextPlayerView(PlayerInfo pAttual);

    /**
     * Update history.
     * 
     * @param a
     *            string to add.
     */
    void updateHistoryCurrentPlayer(String a);

    /**
     * Remove pawn of the current player.
     * 
     * @param currentPlayer
     *            current player.
     */
    void removePawnPlayer(String currentPlayer);

    /**
     * 
     * @return the notes of the current player.
     */
    Map<Card, Boolean> getNotes();

}