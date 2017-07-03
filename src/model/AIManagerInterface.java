package model;

import model.cards.Solution;
import utilities.enumerations.RoomCard;

/**
 * Interface of AIManager class. Contains the most important methods that permit
 * the AI player to move.
 */
public interface AIManagerInterface {

    /**
     * Method used to choose the destination room for AI players.
     * 
     * @param steps
     *            the number of steps the player can do from his current
     *            position
     * @return the destination room (where it wants to move)
     */
    RoomCard chooseDestination(int steps);

    /**
     * Method used to make a guess for AI players.
     * 
     * @return the suspect: a triple of cards, one of each type
     */
    Solution generateSuspect();

    /**
     * This method returns true when the AI player wants to give a solution for
     * the current game (make a final accuse).
     * 
     * @return true if it has the solution of the game, false otherwise
     */
    boolean wantToAccuse();

    /**
     * Method used to give the final solution for AI players.
     * 
     * @return the computed solution: a triple of cards, one of each type
     */
    Solution giveSolution();
}
