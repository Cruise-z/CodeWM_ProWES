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
        // The actual game execution is tested through other means
        assertDoesNotThrow(() -> new Main());
    }

    /**
     * Tests the basic functionality of the Rules class to ensure core game rules work.
     * Specifically tests that a valid move can be made on an empty board.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid on an empty board
        assertTrue(rules.isValidMove(0, 0), 
            "A move at position (0, 0) should be valid on an empty board");
        
        // Test that a move at position (9, 9) is also valid on an empty board
        assertTrue(rules.isValidMove(9, 9),
            "A move at position (9, 9) should be valid on an empty board");
    }
}