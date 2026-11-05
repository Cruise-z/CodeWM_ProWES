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
     * Tests that the Main class can be instantiated and executed without exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testMainExecution() {
        // This test ensures that the Main class can be executed
        // without throwing any exceptions during the basic setup
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the Rules class.
     * Specifically tests that a valid move is recognized as valid.
     */
    @Test
    public void testValidMove() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid when the cell is empty
        assertTrue(rules.isValidMove(0, 0, 'X'), 
                   "A move at an empty cell should be valid");
        
        // Place a symbol at (0, 0)
        rules.placeSymbol(0, 0, 'X');
        
        // Test that the same position is no longer valid after placing a symbol
        assertFalse(rules.isValidMove(0, 0, 'O'), 
                    "A move at an occupied cell should be invalid");
    }
}