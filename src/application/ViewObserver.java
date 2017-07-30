package application;

import java.util.Map;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.PlayerType;
import utilities.enumerations.RoomCard;

/**
 * Controller Interface.
 *
 */
public interface ViewObserver {

    /**
     * Choose a Room.
     * 
     * @param selectedRoom
     *            the room where you want to go or the one you want to approach.
     */
    void chooseRoom(RoomCard selectedRoom);

    /**
     * Quit game and return to the menu scene.
     */
    void quitClick();

    /**
     * End your turn.
     */
    void endTurnClick();

    /**
     * Start a new game.
     * 
     * @param m
     *            the list of player selected from the view.
     */
    void setupNewGameClick(Map<CharacterCard, PlayerType> m);

    /**
     * Close the game and show the first scenery.
     */
    void giveUp();

    /**
     * Save an unended game.
     */
    void saveClick();

    /**
     * To resume a game, after have selected a card.
     * 
     * @param roomname
     *            the selected room.
     */
    void resumeSelectedClick(String roomname);

    /**
     * Close the application.
     */
    void closeApp();

    /**
     * Method which create a dialog to show the cards of the current player.
     */
    void showCardsClick();

    /**
     * To upload a game, this method open the dialog to choose which game
     * resume.
     */
    void uploadClick();

    /**
     * Method to control if you can do an hypothesis and open the dialog to do
     * that.
     */
    void guessClick();

    /**
     * Method to control if you can do an accuse and open the dialog to do that.
     */
    void accuseClick();

    /**
     * Method which switch the scene after mouse click.
     */
    void newGameClick();

    /**
     * Method to go back to the menu scene.
     */
    void backToMenu();

}
