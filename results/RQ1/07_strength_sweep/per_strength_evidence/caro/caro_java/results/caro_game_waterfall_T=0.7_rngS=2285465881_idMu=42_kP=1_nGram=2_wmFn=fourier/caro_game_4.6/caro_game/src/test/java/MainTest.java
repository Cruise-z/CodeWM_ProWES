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
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We're not actually calling main() here because it would print to console
            // and we want to keep tests isolated. The key point is that Main can be instantiated.
        });
        
        // Verify that Game can be instantiated and methods can be called
        assertDoesNotThrow(() -> {
            Game game = new Game();
            game.startGame();
            game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the Caro game.
     * Specifically, tests that an empty board position is valid for a move.
     */
    @Test
    public void testMoveValidation() {
        // Create a new Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test that a move at position (7, 7) on an empty board is valid
        assertTrue(rules.isValidMove(7, 7, 1), 
            "A move at an empty board position should be valid");
        
        // Test that a move at position (0, 0) on an empty board is valid
        assertTrue(rules.isValidMove(0, 0, 2), 
            "A move at an empty board position should be valid");
        
        // Test that a move at a position outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 7, 1), 
            "A move at a negative row position should be invalid");
        assertFalse(rules.isValidMove(7, 15, 1), 
            "A move at a column position beyond board size should be invalid");
        assertFalse(rules.isValidMove(15, 7, 1), 
            "A move at a row position beyond board size should be invalid");
        assertFalse(rules.isValidMove(7, -1, 1), 
            "A move at a negative column position should be invalid");
    }
}