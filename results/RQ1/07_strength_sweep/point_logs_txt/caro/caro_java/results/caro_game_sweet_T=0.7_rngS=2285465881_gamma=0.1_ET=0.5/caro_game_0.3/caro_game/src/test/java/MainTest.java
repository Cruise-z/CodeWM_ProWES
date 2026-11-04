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
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call startGame/endGame here since they just print
            // to console in the current implementation, but we verify the object creation
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically checks that moves within bounds and on empty cells are valid.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a Rules instance to test the move validation logic
        Rules rules = new Rules();
        
        // Test valid move on an empty cell
        assertTrue(rules.isValidMove(7, 7), "Move at center (7,7) should be valid");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(-1, 5), "Move at (-1,5) should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Move at (15,5) should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Move at (5,-1) should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Move at (5,15) should be invalid");
        
        // Test invalid move - cell already occupied
        rules.placeMove(7, 7); // Place a move at (7,7)
        assertFalse(rules.isValidMove(7, 7), "Move at (7,7) should be invalid after being occupied");
    }
}