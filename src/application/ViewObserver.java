package application;


/**
 * Controller Interface.
 *
 */
public interface ViewObserver {

            /**
             * Roll the dice.
             */
            void rollDice();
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
            void gameFinished();

            /**
             * Start a new game.
             */
            void start();
            
            /**
             * Resume a game.
             */
            void resume();
            /**
             * Close the game and show the first scenery.
             */
            void giveUp();



}
