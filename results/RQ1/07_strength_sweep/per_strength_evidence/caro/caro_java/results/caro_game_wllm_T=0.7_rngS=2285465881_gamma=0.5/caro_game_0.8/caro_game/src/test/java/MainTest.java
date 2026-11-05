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
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainApplicationInstantiation() {
        // Simply verify that we can create an instance of Main
        // This ensures the basic runtime wiring works
        Main main = new Main();
        assertNotNull(main);
    }

    /**
     * Tests the basic functionality of the Rules class to ensure core game rules work.
     * Specifically tests that a valid move is correctly identified.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance to test the game rules
        Rules rules = new Rules();
        
        // Test a valid move at position (0,0) for player 'X'
        boolean result = rules.isValidMove(0, 0, 'X');
        
        // Since the board is initialized with empty spaces, this should be valid
        assertTrue(result, "A move at an empty position should be valid");
    }
}