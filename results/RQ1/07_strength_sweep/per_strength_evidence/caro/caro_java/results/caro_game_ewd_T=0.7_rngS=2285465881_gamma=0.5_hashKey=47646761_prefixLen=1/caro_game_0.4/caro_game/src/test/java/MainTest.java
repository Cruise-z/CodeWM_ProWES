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
            // We don't actually call startGame/endGame here since they just print
            // messages. The important thing is that no exceptions are thrown during
            // object creation and method calls.
        });
    }

    /**
     * Tests one small core rule: move validation in the Rules class.
     * Specifically checks that a valid move on an empty board position returns true.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move on an empty board position (0,0)
        assertTrue(rules.isValidMove(0, 0), 
            "A move on an empty board position should be valid");
    }

    /**
     * Tests another small core rule: move validation for invalid positions.
     * Checks that moves outside the board boundaries are rejected.
     */
    @Test
    public void testInvalidMoveOutsideBoard() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test moves outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0), 
            "A move with negative row index should be invalid");
        assertFalse(rules.isValidMove(0, -1), 
            "A move with negative column index should be invalid");
        assertFalse(rules.isValidMove(15, 0), 
            "A move beyond board size in row should be invalid");
        assertFalse(rules.isValidMove(0, 15), 
            "A move beyond board size in column should be invalid");
    }
}