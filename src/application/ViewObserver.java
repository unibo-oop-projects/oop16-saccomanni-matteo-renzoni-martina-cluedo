package application;

import java.util.List;
import utilities.enumerations.CharacterCard;
import utilities.enumerations.Room;
import utilities.enumerations.RoomCard;
import utilities.enumerations.TypeOfPlayer;
import utilities.enumerations.WeaponCard;

/**
 * Controller Interface.
 *
 */
public interface ViewObserver {

            /**
             * Choose a Room.
             * @param selectedRoom
             *          the room where you want to go or the one you want to approach.
             * @param dado
             *          how many cells you can do.
             */
            void chooseRoom(Room selectedRoom, int dado);
            /**
             * Quit game.
             */
            void quit();
            /**
             * End your turn.
             */
            void endTurnClick();
            /**
             * Do a formal accuse.
             * @param s
             *          figure the Room where is the Character in the moment of the accuse which is supposed to be the solution.
             * @param a 
             *          figure the Weapon which is supposed to be the solution.
             * @param p
             *          figure the Character which is supposed to be the killer.
             */
            void accuseClick(RoomCard s, WeaponCard a, CharacterCard p);
            /**
             * Hypothesis of solution.
             * @param s
             *          figure the Room where is the Character in the moment of the hypothesis.
             * @param a 
             *          figure the Weapon on which you want to investigate.
             * @param p
             *          figure the Character on which you want to investigate.
             */
            void guessClick(RoomCard s, WeaponCard a, CharacterCard p);
            /**
             * Save the notes about a character.
             */
            //void saveNotes(); //inutile, metodo non usato dalla view, solo controller

            /**
             * Start the music.
             */
            void startMusic();
            /**
             * Stops the background music.
             */
            void stopMusic();
            /**
             * Sets the volume of music.
             * @param volume
             *          the volume of music to set
             */
            void setVolume(float volume);
            /**
             * Notify if the game is finish.
             */
            //void gameFinished(); //inutile, metodo non usato dalla view, solo controller

            /**
             * Start a new game.
             * @param l
             *          the list of player selected from the view.
             */
            void startClick(List<Pair<CharacterCard, TypeOfPlayer>> l);

            /**
             * Resume a game.
             */
            void resume();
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
             * @param roomname
             *          the selected room.
             */
            void resumeSelectedClick(String roomname);


}
