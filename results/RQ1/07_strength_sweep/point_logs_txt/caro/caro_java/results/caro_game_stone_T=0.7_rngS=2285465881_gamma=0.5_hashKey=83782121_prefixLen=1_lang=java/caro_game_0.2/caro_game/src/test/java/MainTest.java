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
     * Tests that the main entry point can be invoked without exceptions.
     * This validates the basic runtime wiring of the application.
     */
    @Test
    public void testMainEntryPoint() {
        // Simply invoke the main method to verify it doesn't throw exceptions
        // The actual game logic is tested separately
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the game rules.
     * Specifically tests that a valid move is correctly identified.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) is valid initially
        assertTrue(rules.isValidMove(0, 0), 
            "A move at an empty position should be valid");
        
        // Make a move at (0,0)
        rules.makeMove(0, 0, 'X');
        
        // Test that the same position is now invalid
        assertFalse(rules.isValidMove(0, 0),
            "A move at an occupied position should be invalid");
    }
}