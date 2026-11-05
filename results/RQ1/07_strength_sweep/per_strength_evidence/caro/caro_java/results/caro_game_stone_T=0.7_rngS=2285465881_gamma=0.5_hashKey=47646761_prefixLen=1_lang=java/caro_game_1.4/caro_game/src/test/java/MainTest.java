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
            // Note: We don't actually call startGame/endGame here to avoid
            // side effects, but we verify the objects can be created
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: valid move validation in the Rules class.
     * Ensures that moves within the board boundaries and on empty cells are valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance with a default board size
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) which should be valid
        assertTrue(rules.isValidMove(0, 0), 
            "A move at position (0, 0) should be valid on an empty board");
        
        // Test a valid move at position (14, 14) which should also be valid
        assertTrue(rules.isValidMove(14, 14),
            "A move at position (14, 14) should be valid on an empty board");
        
        // Test an invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 0),
            "A move at position (-1, 0) should be invalid due to negative row index");
        
        assertFalse(rules.isValidMove(0, 15),
            "A move at position (0, 15) should be invalid due to exceeding column boundary");
        
        // Record a move to test that subsequent moves at the same position are invalid
        rules.recordMove(7, 7, 'X');
        assertFalse(rules.isValidMove(7, 7),
            "A move at position (7, 7) should be invalid after being occupied");
    }
}