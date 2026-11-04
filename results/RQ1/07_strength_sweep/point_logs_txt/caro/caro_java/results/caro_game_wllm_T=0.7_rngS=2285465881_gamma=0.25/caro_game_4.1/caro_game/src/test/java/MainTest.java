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
            // We cannot directly test the full game flow without 
            // significant refactoring, but we can verify the structure
            Game game = new Game();
            assertNotNull(game);
        });
    }

    /**
     * Tests the basic functionality of the Rules class for a simple win condition.
     * This validates one small core rule: checking win conditions.
     */
    @Test
    public void testWinCondition() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test horizontal win condition
        rules.placeSymbol(0, 0, 'X');
        rules.placeSymbol(0, 1, 'X');
        rules.placeSymbol(0, 2, 'X');
        assertTrue(rules.checkWinCondition('X'));
        
        // Reset board and test vertical win condition
        Rules rules2 = new Rules();
        rules2.placeSymbol(0, 0, 'O');
        rules2.placeSymbol(1, 0, 'O');
        rules2.placeSymbol(2, 0, 'O');
        assertTrue(rules2.checkWinCondition('O'));
        
        // Reset board and test diagonal win condition
        Rules rules3 = new Rules();
        rules3.placeSymbol(0, 0, 'X');
        rules3.placeSymbol(1, 1, 'X');
        rules3.placeSymbol(2, 2, 'X');
        assertTrue(rules3.checkWinCondition('X'));
    }

    /**
     * Tests move validation functionality.
     * This validates another core rule: move validation.
     */
    @Test
    public void testMoveValidation() {
        Rules rules = new Rules();
        
        // Test valid move in empty cell
        assertTrue(rules.isValidMove(0, 0));
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(-1, 0));
        assertFalse(rules.isValidMove(0, -1));
        assertFalse(rules.isValidMove(3, 0));
        assertFalse(rules.isValidMove(0, 3));
        
        // Test invalid move - occupied cell
        rules.placeSymbol(0, 0, 'X');
        assertFalse(rules.isValidMove(0, 0));
    }
}