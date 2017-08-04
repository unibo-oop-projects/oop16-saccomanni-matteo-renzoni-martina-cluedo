package view;

import java.util.List;
import java.util.Map;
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
     *            icon to add in the window.
     */
    void drawNotification(String str, IconType icon);

    /**
     * Show on screen the list of rooms to choose where you want to move.
     * 
     * @param d
     *            dice result.
     */
    void showRooms(int d);

    /**
     * Change position of a player if he decided to move.
     * 
     * @param p
     *            player to update the position.
     */
    void updatePlayerPosition(PlayerInfo p);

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
     * Switch the stage to menù scene or set up game scene.
     * 
     * @param newScene
     *            the new scene to show.
     */
    void switchScene(String newScene);

    /**
     * Switch the stage to board scene.
     * 
     * @param list
     *            list of players
     */
    void switchScene(List<PlayerInfo> list);

    /**
     * Update avatar, notes, clues and history for the player in his turn.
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
     *            current player to remove his pawn.
     */
    void removePawnPlayer(String currentPlayer);

    /**
     * Get notes from view, to update Player informations.
     * 
     * @return the notes of the current player.
     */
    Map<Card, Boolean> getNotes();

}