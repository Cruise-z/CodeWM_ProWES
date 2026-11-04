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
     * This validates the basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // This test ensures that the Main class can be instantiated and executed
        // without throwing exceptions, verifying basic runtime wiring
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the core rule validation functionality.
     * Specifically tests that a valid move is correctly identified as valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test a valid move at position (7, 7)
        boolean isValid = rules.isValidMove(7, 7, "Player 1");
        
        // Assert that the move is valid
        assertTrue(isValid, "A move at an empty board position should be valid");
    }

    /**
     * Tests that an invalid move (outside board boundaries) is correctly rejected.
     */
    @Test
    public void testInvalidMoveOutOfBounds() {
        // Create a Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test an invalid move outside board boundaries
        boolean isValid = rules.isValidMove(15, 7, "Player 1");
        
        // Assert that the move is invalid
        assertFalse(isValid, "A move outside board boundaries should be invalid");
    }

    /**
     * Tests that an invalid move (on an occupied cell) is correctly rejected.
     */
    @Test
    public void testInvalidMoveOccupiedCell() {
        // Create a Rules instance to test move validation
        Rules rules = new Rules();
        
        // First, make a move to occupy a cell
        rules.recordMove(7, 7, "Player 1");
        
        // Then try to make another move on the same cell
        boolean isValid = rules.isValidMove(7, 7, "Player 2");
        
        // Assert that the move is invalid
        assertFalse(isValid, "A move on an occupied cell should be invalid");
    }
}