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
     * Tests that the main class can be instantiated and the game can be started and ended.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameLifecycle() {
        // Test that we can create a Main instance and call its methods
        Main main = new Main();
        assertNotNull(main);
        
        // Since startGame and endGame are currently placeholders, 
        // we just verify they don't throw exceptions
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests a basic core rule: valid move validation.
     * This verifies that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move in the center of the board is valid
        assertTrue(rules.isValidMove(1, 1), "Center position should be valid");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0), "Negative row should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Negative column should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Row beyond board should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Column beyond board should be invalid");
        
        // Test that a move on an occupied position is invalid
        rules.makeMove(0, 0, 'X');
        assertFalse(rules.isValidMove(0, 0), "Occupied position should be invalid");
    }
}