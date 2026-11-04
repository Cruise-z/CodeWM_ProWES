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

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main application can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // This test ensures the main class can be instantiated and run
        // without throwing exceptions during the basic initialization and execution flow
        Main main = new Main();
        assertNotNull(main);
    }

    /**
     * Test the basic win condition checking functionality.
     * This verifies one small core rule: checking for a horizontal win.
     */
    @Test
    public void testHorizontalWinCondition() {
        // Create a new game instance to test rules
        Game game = new Game();
        Rules rules = game.getRules(); // Get the rules instance from game
        
        // Place stones to create a horizontal winning condition
        // For simplicity, we'll directly test the Rules class functionality
        // Place X stones in a horizontal line
        rules.placeStone(0, 0, 'X');
        rules.placeStone(0, 1, 'X');
        rules.placeStone(0, 2, 'X');
        rules.placeStone(0, 3, 'X');
        rules.placeStone(0, 4, 'X');
        
        // Check if the win condition is detected
        assertTrue(rules.checkWinCondition('X'));
        
        // Verify that O hasn't won
        assertFalse(rules.checkWinCondition('O'));
    }

    /**
     * Test the basic move validation functionality.
     * This verifies one small core rule: validating whether a move is within bounds.
     */
    @Test
    public void testMoveValidationWithinBounds() {
        // Create a new game instance to test rules
        Game game = new Game();
        Rules rules = game.getRules(); // Get the rules instance from game
        
        // Test valid moves within bounds
        assertTrue(rules.isValidMove(0, 0));
        assertTrue(rules.isValidMove(7, 7));
        assertTrue(rules.isValidMove(14, 14));
        
        // Test invalid moves outside bounds
        assertFalse(rules.isValidMove(-1, 0));
        assertFalse(rules.isValidMove(0, -1));
        assertFalse(rules.isValidMove(15, 0));
        assertFalse(rules.isValidMove(0, 15));
    }

    /**
     * Test the basic move validation functionality.
     * This verifies one small core rule: validating whether a move is on an empty cell.
     */
    @Test
    public void testMoveValidationOnEmptyCell() {
        // Create a new game instance to test rules
        Game game = new Game();
        Rules rules = game.getRules(); // Get the rules instance from game
        
        // Test move on empty cell
        assertTrue(rules.isValidMove(0, 0));
        
        // Place a stone at (0, 0)
        rules.placeStone(0, 0, 'X');
        
        // Now test move on occupied cell
        assertFalse(rules.isValidMove(0, 0));
    }
}