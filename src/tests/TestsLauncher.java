package tests;

import org.junit.Test;

import tests.model.BoardTest;

/**
 * This class calls all JUnit tests within the package 'tests' in order to test
 * the entire application. All tests must be successful.
 */
public final class TestsLauncher {

    /**
     * Calls all JUnit tests of Model.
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
    }
}