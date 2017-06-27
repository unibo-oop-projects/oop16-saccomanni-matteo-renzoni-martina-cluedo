package application;


/**
 * Controller Interface.
 *
 */
public interface ViewObserver {


            /**
             * Roll the dice.
             */
            void roll();

            /**
             * Choose a Room.
             */
            void chooseRoom();

            /**
             * Quit game.
             */
            void quit();

            /**
             * End your turn.
             */
            void endTurn();

            /**
             * Do a formal accuse.
             */
            void accuse();

            /**
             * Try to guess the solution.
             */
            void guess();

            /**
             * Save the notes about a character.
             */
            void saveNotes();

            /**
             * Reset all game.
             */
            void restart();

            /**
             * Manage the game pause.
             */
            void pause();

            /**
             * Resume the game.
             */
            void resume();

            /**
             * Starts new game.
             */
            void play();

            /**
             * Start the music.
             */
            void startMusic();

            /**
             * Changes of the music.
            */
            void changeMusic();

            /**
             * Stops the background music.
             */
            void stopMusic();

            /**
             * Sets the volume of music.
             */
            void setVolume();


            /**
             * Notify if the game is finish.
             */
            void gameFinished();


            /**
             * Starts the clip of snakes or ladders.
             */
            void startClipJump();


}
