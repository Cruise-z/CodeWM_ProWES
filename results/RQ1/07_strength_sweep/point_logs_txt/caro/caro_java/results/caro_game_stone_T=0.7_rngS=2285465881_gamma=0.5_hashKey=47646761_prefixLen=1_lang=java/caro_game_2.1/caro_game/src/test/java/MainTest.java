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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Since startGame and endGame are currently stubs, we just verify
            // they don't throw exceptions
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: valid move validation in the Rules class.
     * Specifically tests that a move in an empty position is valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) with symbol 'X' is valid
        assertTrue(rules.isValidMove(0, 0, 'X'), 
                   "A move at an empty position with valid symbol should be valid");
        
        // Test that a move at position (14, 14) with symbol 'O' is valid
        assertTrue(rules.isValidMove(14, 14, 'O'), 
                   "A move at an empty position with valid symbol should be valid");
        
        // Test that a move at an occupied position is invalid
        rules.makeMove(0, 0, 'X'); // Place a mark
        assertFalse(rules.isValidMove(0, 0, 'O'), 
                    "A move at an occupied position should be invalid");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0, 'X'), 
                    "A move with negative row index should be invalid");
        assertFalse(rules.isValidMove(0, -1, 'X'), 
                    "A move with negative column index should be invalid");
        assertFalse(rules.isValidMove(15, 0, 'X'), 
                    "A move beyond board size should be invalid");
        assertFalse(rules.isValidMove(0, 15, 'X'), 
                    "A move beyond board size should be invalid");
        
        // Test that a move with invalid symbol is invalid
        assertFalse(rules.isValidMove(0, 0, 'Z'), 
                    "A move with invalid symbol should be invalid");
    }
}