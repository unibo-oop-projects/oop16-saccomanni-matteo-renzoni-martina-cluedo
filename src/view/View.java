package view;

import java.util.List;
import java.util.Set;
import model.player.PlayerInfo;
import utilities.enumerations.RoomCard;
import javax.swing.Icon;

import application.ViewObserver;




/**
 * 
 * View Interface.
 *
 */
public interface View {

    /**
     * 
     * @return the notes of the current player.
     */
    String getNotes();

    /**
     * 
     * @param player
     *            param that set the player of the attual turn.
     */

    void setCurrentPlayer(PlayerInfo player);

    /**
     * This method update the history on screen.
     * 
     * @param str
     *            string which contains the history to show on screen.
     */
    void refreshHistoryCurrentPlayer(String str);

    /**
     * Show a notification on screen.
     * 
     * @param str
     *            string of what have to show.
     * @param icon
     *            icon to show in the window.
     */
    void drawNotification(String str, Icon icon);

    /**
     * Method which show Exit or/and Save the play after quitclick.
     */
    void showExitSave();

    /**
     * Show on screen the list of reachable rooms.
     * 
     * @param r
     *            reachable rooms.
     * @param d
     *            dice result.
     */
    void showReachableRooms(Set<RoomCard> r, int d);

    /**
     * Change position of a player if it move.
     * 
     * @param player
     *            it take the new position from the model.
     */
    void updatePlayerPosition(PlayerInfo player); //PLAYER PERCHE' DENTRO HA GIA' INTEGRATA LA POSIZIONE.
 // PLAYER PERCHE' DENTRO HA GIA'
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
    void init(String[] args);

    /**
     * Switch the stage to change scene on screen.
     * 
     * @param newScene
     *            the new scene to show.
     */
    void switchScene(String newScene);

    /**
     * Set the observer to call controller methods.
     * 
     * @param observer
     *          observer of controller
     */
    void setObserver(ViewObserver observer);

    /**
     * Switch the stage to change scene on screen with more paramiter.
     * 
     * @param newScene
     *            the new scene to show
     * @param l
     *            list of string
     */
    void switchScene(String newScene, List<Object> l);


}
