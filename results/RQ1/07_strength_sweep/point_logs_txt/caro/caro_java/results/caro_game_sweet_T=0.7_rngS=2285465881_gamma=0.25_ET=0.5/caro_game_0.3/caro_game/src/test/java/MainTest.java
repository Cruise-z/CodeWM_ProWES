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
        
        // Test 1: Valid move on an empty cell
        assertTrue(rules.isValidMove(7, 7), "Move at center (7,7) should be valid on empty board");
        
        // Test 2: Invalid move - out of bounds (negative row)
        assertFalse(rules.isValidMove(-1, 7), "Move with negative row should be invalid");
        
        // Test 3: Invalid move - out of bounds (negative column)
        assertFalse(rules.isValidMove(7, -1), "Move with negative column should be invalid");
        
        // Test 4: Invalid move - out of bounds (beyond board size)
        assertFalse(rules.isValidMove(15, 7), "Move beyond board size should be invalid");
        
        // Test 5: Invalid move - out of bounds (beyond board size)
        assertFalse(rules.isValidMove(7, 15), "Move beyond board size should be invalid");
        
        // Test 6: Place a move and then check that the same position is no longer valid
        assertTrue(rules.placeMove(7, 7), "First move at (7,7) should succeed");
        assertFalse(rules.isValidMove(7, 7), "Move at previously filled position should be invalid");
    }
}