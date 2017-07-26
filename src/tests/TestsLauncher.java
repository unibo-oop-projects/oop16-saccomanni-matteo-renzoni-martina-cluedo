package tests;

import java.io.IOException;

import org.junit.Test;

import tests.model.BoardTest;
import tests.model.MementoTest;

/**
 * This class calls all JUnit tests within the package 'tests' in order to test
 * the entire application. All tests must be successful.
 */
public final class TestsLauncher {

    /**
     * Calls all model JUnit tests.
     */
    @Test
    public void testModel() {
        final BoardTest boardTest = new BoardTest();
        boardTest.testAllRoomsPresent();
        boardTest.testDuplicateCells();
        boardTest.testDoors();
        boardTest.testTrapDoors();
        boardTest.testRoomsStructure();
        boardTest.testDimensions();

        final MementoTest mementoTest = new MementoTest();
        try {
            mementoTest.testMemento();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}