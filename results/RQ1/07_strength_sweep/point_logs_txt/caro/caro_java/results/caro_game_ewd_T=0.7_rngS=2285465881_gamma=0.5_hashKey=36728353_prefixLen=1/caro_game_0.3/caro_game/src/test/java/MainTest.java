/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.caro.game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that we can create instances of the core classes
        // without throwing exceptions
        assertDoesNotThrow(() -> {
            Game game = new Game();
            Player player1 = new Player("Player 1");
            Player player2 = new Player("Player 2");
            Rules rules = new Rules();
            
            // Verify that the objects were created successfully
            assertNotNull(game);
            assertNotNull(player1);
            assertNotNull(player2);
            assertNotNull(rules);
        });
    }

    /**
     * Tests a small core rule: valid move validation.
     * This verifies that the game rules correctly identify valid moves.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the rules from the game
        Rules rules = game.getRules(); // This method needs to be added to Game class
        
        // Test a valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7, "Player 1"), 
                   "A move in the center of the board should be valid");
        
        // Test an invalid move outside the board boundaries
        assertFalse(rules.isValidMove(-1, 7, "Player 1"),
                    "A move with negative row index should be invalid");
        
        assertFalse(rules.isValidMove(7, 15, "Player 1"),
                    "A move with column index beyond board size should be invalid");
        
        // Test an invalid move on an occupied cell
        rules.recordMove(7, 7, "Player 1"); // Place a stone
        assertFalse(rules.isValidMove(7, 7, "Player 2"),
                    "A move on an occupied cell should be invalid");
    }
}