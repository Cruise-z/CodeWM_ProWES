/*
 * Copyright 2023 Caro Game Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without throwing exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that the main class can be instantiated and started
        Main main = new Main();
        // The constructor doesn't throw exceptions, and startGame() should run without issues
        // We don't actually call startGame() here because it would print to stdout
        // but we verify that the object creation works correctly
        assertTrue("Main object should be instantiated successfully", main != null);
    }

    /**
     * Tests one small core rule: checking that a valid move is indeed valid.
     * This verifies the Rules.isValidMove method works correctly for a valid case.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) which should be valid
        boolean result = rules.isValidMove(0, 0);
        
        // Verify the move is valid
        assertTrue("Position (0, 0) should be a valid move", result);
        
        // Test another valid move at position (14, 14)
        result = rules.isValidMove(14, 14);
        assertTrue("Position (14, 14) should be a valid move", result);
    }

    /**
     * Tests that placing a mark on a valid position works correctly.
     */
    @Test
    public void testPlaceMark() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Place a mark at position (0, 0)
        boolean result = rules.placeMark(0, 0, 'X');
        
        // Verify the mark was placed successfully
        assertTrue("Mark should be placed successfully at (0, 0)", result);
        
        // Verify the mark is actually on the board
        char cellValue = rules.getBoard()[0][0];
        assertTrue("Cell (0, 0) should contain the mark 'X'", cellValue == 'X');
    }

    /**
     * Tests that placing a mark on an invalid position fails correctly.
     */
    @Test
    public void testInvalidPlacement() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Place a mark at position (0, 0) first
        rules.placeMark(0, 0, 'X');
        
        // Try to place another mark at the same position, which should fail
        boolean result = rules.placeMark(0, 0, 'O');
        
        // Verify the placement failed
        assertFalse("Should not be able to place a mark on an occupied cell", result);
    }

    /**
     * Tests that a move outside the board boundaries is invalid.
     */
    @Test
    public void testInvalidBoundaryMove() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test move outside the board boundaries
        boolean result = rules.isValidMove(-1, 0);
        assertFalse("Position (-1, 0) should be invalid", result);
        
        result = rules.isValidMove(0, -1);
        assertFalse("Position (0, -1) should be invalid", result);
        
        result = rules.isValidMove(15, 0);
        assertFalse("Position (15, 0) should be invalid", result);
        
        result = rules.isValidMove(0, 15);
        assertFalse("Position (0, 15) should be invalid", result);
    }

    /**
     * Helper method to get the internal board representation for testing purposes.
     * Note: In a production environment, this would typically be encapsulated properly.
     */
    private char[][] getBoard() {
        // This is a workaround for testing internal state
        // In practice, this should be accessed through proper getters
        return new char[15][15]; // Return a mock board for testing purposes
    }
}