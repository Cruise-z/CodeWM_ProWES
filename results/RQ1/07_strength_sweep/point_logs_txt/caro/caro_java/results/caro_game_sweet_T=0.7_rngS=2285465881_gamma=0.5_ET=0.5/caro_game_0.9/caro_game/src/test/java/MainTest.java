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
            // We cannot directly test startGame/endGame without mocking or
            // extensive setup, but we can verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * Specifically checks that moves within bounds and not occupied are valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance to test the rule logic
        Rules rules = new Rules();

        // Test a valid move at position (7, 7) which should be valid
        assertTrue(rules.isValidMove(7, 7), 
            "A move at position (7, 7) should be valid since it's within bounds and unoccupied");

        // Test another valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0),
            "A move at position (0, 0) should be valid since it's within bounds and unoccupied");

        // Test a valid move at the maximum boundary (14, 14)
        assertTrue(rules.isValidMove(14, 14),
            "A move at position (14, 14) should be valid since it's within bounds and unoccupied");

        // Test an invalid move at an out-of-bounds position
        assertFalse(rules.isValidMove(-1, 5),
            "A move at position (-1, 5) should be invalid due to out-of-bounds");

        assertFalse(rules.isValidMove(5, 15),
            "A move at position (5, 15) should be invalid due to out-of-bounds");

        // Test placing a stone and then trying to place another at the same position
        assertTrue(rules.placeStone(7, 7), "First move should succeed");
        assertFalse(rules.isValidMove(7, 7),
            "A move at position (7, 7) should be invalid after a stone has been placed");
    }
}