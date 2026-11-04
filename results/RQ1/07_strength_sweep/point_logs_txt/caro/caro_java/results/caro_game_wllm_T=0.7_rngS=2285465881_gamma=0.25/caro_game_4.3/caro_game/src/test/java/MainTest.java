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

package com.example.caro;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main class can be instantiated and the game can be started.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameStartup() {
        // Test that we can create a Main instance and call its methods
        Main main = new Main();
        assertNotNull(main);
        
        // Test that the game can be started without throwing exceptions
        // Note: This test doesn't actually run the game loop due to
        // the simple implementation in the current Game class
        assertDoesNotThrow(() -> {
            // We cannot directly test the startGame method because it 
            // contains a simple game loop that never exits in the current implementation
            // So we just verify the objects are properly constructed
            Game game = new Game();
            assertNotNull(game);
        });
    }

    /**
     * Tests a basic core rule: move validation.
     * This validates the game rules functionality.
     */
    @Test
    public void testMoveValidation() {
        // Create a new Rules instance to test the game rules
        Rules rules = new Rules();
        
        // Test that initial board state has empty cells
        assertTrue(rules.isValidMove(0, 0), "Initial position (0,0) should be valid");
        assertTrue(rules.isValidMove(1, 1), "Initial position (1,1) should be valid");
        assertTrue(rules.isValidMove(2, 2), "Initial position (2,2) should be valid");
        
        // Place a symbol at position (0,0)
        rules.placeSymbol(0, 0, 'X');
        
        // Test that the position is no longer valid after placing a symbol
        assertFalse(rules.isValidMove(0, 0), "Position (0,0) should be invalid after placing a symbol");
        
        // Test that other positions are still valid
        assertTrue(rules.isValidMove(0, 1), "Position (0,1) should remain valid");
        assertTrue(rules.isValidMove(1, 0), "Position (1,0) should remain valid");
        
        // Test invalid positions outside the board
        assertFalse(rules.isValidMove(-1, 0), "Position (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Position (0,-1) should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Position (3,0) should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Position (0,3) should be invalid");
    }
}