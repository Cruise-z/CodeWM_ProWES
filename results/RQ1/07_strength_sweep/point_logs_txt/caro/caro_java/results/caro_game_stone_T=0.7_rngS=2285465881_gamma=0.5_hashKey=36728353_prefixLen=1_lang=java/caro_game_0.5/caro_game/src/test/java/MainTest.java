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
     * Tests that the main application can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that the Main class can be instantiated and its main method runs
        // without throwing exceptions. This ensures basic runtime wiring works.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the core rule validation functionality.
     * Specifically tests that a valid move is correctly identified.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance to test the rule validation
        Rules rules = new Rules();
        
        // Test a valid move at position (7, 7) which should be valid
        // since the board is initialized with all zeros (empty positions)
        assertTrue(rules.isValidMove(7, 7), 
            "Position (7, 7) should be a valid move since it's within bounds and empty");
        
        // Test an invalid move outside the board boundaries
        assertFalse(rules.isValidMove(-1, 5), 
            "Position (-1, 5) should be invalid due to out-of-bounds row");
        
        assertFalse(rules.isValidMove(5, 15), 
            "Position (5, 15) should be invalid due to out-of-bounds column");
        
        // Test placing a stone and then trying to place another at the same position
        assertTrue(rules.placeStone(7, 7, 1), 
            "Should be able to place a stone at (7, 7) for player 1");
        
        assertFalse(rules.isValidMove(7, 7), 
            "Position (7, 7) should be invalid after a stone has been placed");
    }
}