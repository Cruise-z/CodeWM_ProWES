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
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main application can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Test that we can create and run the main class without exception
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the core rule: valid moves are accepted.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testValidMoveIsAccepted() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (7, 7)
        assertTrue(rules.isValidMove(7, 7), 
            "A move at position (7, 7) should be valid on a fresh board");
    }

    /**
     * Test the core rule: invalid moves are rejected.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testInvalidMoveIsRejected() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Place a piece at position (7, 7) first
        rules.placePiece(7, 7);
        
        // Test that the same position is now invalid
        assertFalse(rules.isValidMove(7, 7), 
            "A move at position (7, 7) should be invalid after a piece is placed");
    }
}