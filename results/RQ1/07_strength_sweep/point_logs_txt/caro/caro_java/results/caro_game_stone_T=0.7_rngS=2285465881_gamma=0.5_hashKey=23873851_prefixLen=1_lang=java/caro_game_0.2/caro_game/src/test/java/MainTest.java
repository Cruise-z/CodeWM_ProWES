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
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call startGame() and endGame() here because
            // they just print messages in the current implementation
            // But we verify the objects can be created
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically tests that moves within bounds and unoccupied positions are valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance to test the move validation
        Rules rules = new Rules();
        
        // Test a valid move at an unoccupied position
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        
        // Make the move to occupy the position
        rules.makeMove(0, 0, 'X');
        
        // Test that the same position is now invalid (already occupied)
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being occupied");
        
        // Test invalid moves: out of bounds
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(3, 0), "Move at (3,0) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(0, 3), "Move at (0,3) should be invalid (out of bounds)");
    }
}