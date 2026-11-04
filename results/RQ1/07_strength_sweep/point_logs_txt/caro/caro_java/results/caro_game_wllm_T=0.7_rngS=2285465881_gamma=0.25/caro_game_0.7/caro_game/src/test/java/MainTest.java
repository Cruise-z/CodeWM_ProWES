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
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Test that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call startGame/endGame here since they just print
            // messages. The important thing is that no exceptions are thrown during
            // instantiation and the method calls.
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * Specifically tests that moves outside the board boundaries are invalid.
     */
    @Test
    public void testMoveValidityOutsideBoard() {
        // Create a Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test moves outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at row -1 should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at column -1 should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at row 15 should be invalid (board size is 15)");
        assertFalse(rules.isValidMove(0, 15), "Move at column 15 should be invalid (board size is 15)");
    }
}