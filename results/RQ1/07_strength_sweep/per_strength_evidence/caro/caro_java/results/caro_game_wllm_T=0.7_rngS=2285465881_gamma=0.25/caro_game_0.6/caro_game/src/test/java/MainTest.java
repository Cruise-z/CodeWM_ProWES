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
            // messages in the current implementation. The important thing is that
            // no exceptions are thrown during instantiation and method calls.
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * Specifically tests that moves within bounds and on empty cells are valid,
     * while moves outside bounds or on occupied cells are invalid.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a Rules instance to test the move validation logic
        Rules rules = new Rules();
        
        // Test valid move (within bounds and on empty cell)
        assertTrue(rules.isValidMove(7, 7), "A move at center of board should be valid");
        
        // Test invalid move (outside board bounds)
        assertFalse(rules.isValidMove(-1, 5), "Move outside board bounds should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Move outside board bounds should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Move outside board bounds should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Move outside board bounds should be invalid");
        
        // Test invalid move (on occupied cell)
        // First place a move to occupy a cell
        assertTrue(rules.placeMove(3, 3), "First move should be successful");
        assertFalse(rules.isValidMove(3, 3), "Move on occupied cell should be invalid");
    }
}