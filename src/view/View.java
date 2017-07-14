package view;

import java.util.List;
import java.util.Set;

import javafx.stage.Stage;
import model.player.Player;
import utilities.enumerations.Room;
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
     *          param that set the player of the attual turn.
     */
    void setCurrentPlayer(Player player);
    /**
     * Control to disable the accuse button.
     */
    void disableAccuse();
    /**
     * Control to disable the guess button.
     */
    void disableGuess();
    /**
     * This method update the history on screen.
     * @param str
     *          string which contains the history to show on screen.
     */
    void refreshHistoryCurrentPlayer(String str);
    /**
     * Show a notification on screen.
     * @param str
     *          string of what have to show.
     */
    void drawNotification(String str);
    /**
     * Method which show Exit or/and Save the play after quitclick.
     */
    void showExitSave();
    /**
     * Control to enabled the guess and accuse button.
     */
    void enableButtonsGuessAccused();
    /**
     * Show on screen the list of reachable rooms.
     * @param r
     *          reachable rooms.
     * @param d
     *          dice result.
     */
    void showReachableRooms(Set<Room> r, int d);
    /**
     * Change position of a player if it move.
     * @param player
     *          it take the new position from the model.
     */
    void updatePlayerPosition(Player player); //PLAYER PERCHE' DENTRO HA GIA' INTEGRATA LA POSIZIONE.
    /**
     * Show the list of saved game on screen.
     * @param savedgame
     *          list of the saved games.
     */
    void showSavedGame(List<String> savedgame);
    /**
     * Method that Launch the view application.
     * @param args
     *          default args
     */
    void init(String[] args);


}
