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
     * Tests that the main entry point can be executed without exceptions.
     * This validates the basic runtime wiring of the application.
     */
    @Test
    public void testMainEntryExecution() {
        // This test ensures that the main method runs without throwing exceptions
        // It doesn't verify game logic, just that the runtime entry point works
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the Rules class.
     * Specifically tests the isValidMove method with a valid move.
     */
    @Test
    public void testRulesValidMove() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0)
        boolean result = rules.isValidMove(0, 0);
        
        // Assert that the move is valid
        assertTrue(result, "A move at position (0, 0) should be valid");
    }

    /**
     * Tests the basic functionality of the Rules class.
     * Specifically tests the isValidMove method with an invalid move
     * due to out-of-bounds coordinates.
     */
    @Test
    public void testRulesInvalidMoveOutOfBounds() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test an invalid move at position (-1, 0) which is out of bounds
        boolean result = rules.isValidMove(-1, 0);
        
        // Assert that the move is invalid
        assertFalse(result, "A move at position (-1, 0) should be invalid due to out of bounds");
    }

    /**
     * Tests the basic functionality of the Rules class.
     * Specifically tests the isValidMove method with an invalid move
     * due to an occupied cell.
     */
    @Test
    public void testRulesInvalidMoveOccupiedCell() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Place a stone at position (5, 5) first
        rules.placeStone(5, 5, "Player 1");
        
        // Test an invalid move at position (5, 5) which is now occupied
        boolean result = rules.isValidMove(5, 5);
        
        // Assert that the move is invalid
        assertFalse(result, "A move at position (5, 5) should be invalid because the cell is occupied");
    }
}