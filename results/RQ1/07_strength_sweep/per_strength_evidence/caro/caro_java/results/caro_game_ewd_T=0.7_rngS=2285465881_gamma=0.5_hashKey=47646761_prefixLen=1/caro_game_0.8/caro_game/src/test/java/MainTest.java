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
     * Tests that the main entry point can be called without exceptions.
     * This validates the basic runtime wiring of the application.
     */
    @Test
    public void testMainEntry() {
        // This test simply ensures that the main method can be called
        // without throwing any exceptions, verifying basic runtime wiring
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the game rules.
     * Specifically tests that a valid move is correctly identified.
     */
    @Test
    public void testValidMove() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (7, 7)
        assertTrue(rules.isValidMove(7, 7), 
            "A move at the center of the board should be valid");
        
        // Test an invalid move outside the board boundaries
        assertFalse(rules.isValidMove(-1, 5), 
            "A move with negative row index should be invalid");
        
        assertFalse(rules.isValidMove(5, 15), 
            "A move with column index exceeding board size should be invalid");
    }
}