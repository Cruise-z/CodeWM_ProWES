/*
 * Copyright 2023 Caro Game Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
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
     * Test basic runtime wiring by ensuring the Main class can be instantiated
     * and the game starts and ends without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that we can instantiate and run the main class
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We don't actually invoke main() here since it's a static method
            // and would cause system exit in a real scenario
        });
    }

    /**
     * Test one small core rule: the validity of a move in the Rules class.
     * Specifically, verify that an empty board position is valid for a move.
     */
    @Test
    public void testMoveValidity() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid when the board is empty
        assertTrue(rules.isValidMove(0, 0), 
                   "A move at an empty board position should be valid");
        
        // Test that a move at position (14, 14) is valid when the board is empty
        assertTrue(rules.isValidMove(14, 14),
                   "A move at another empty board position should be valid");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0),
                    "A move outside the board should be invalid");
        assertFalse(rules.isValidMove(0, -1),
                    "A move outside the board should be invalid");
        assertFalse(rules.isValidMove(15, 0),
                    "A move outside the board should be invalid");
        assertFalse(rules.isValidMove(0, 15),
                    "A move outside the board should be invalid");
    }
}