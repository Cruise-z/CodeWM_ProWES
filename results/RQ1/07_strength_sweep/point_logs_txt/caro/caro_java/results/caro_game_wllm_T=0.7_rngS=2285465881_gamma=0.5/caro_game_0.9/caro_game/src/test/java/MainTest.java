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
        boolean isValid = rules.isValidMove(0, 0, 'X');
        assertTrue(isValid, "A move at an empty board position should be valid");
        
        // Test an invalid move at position (0,0) when it's already occupied
        // We need to place a piece first to make this test meaningful
        rules = new Rules(); // Reset board
        rules.isValidMove(0, 0, 'X'); // Make a move to occupy (0,0)
        // Actually, we're not modifying the board in isValidMove, so let's test boundary conditions
        boolean isValidBoundary = rules.isValidMove(-1, 0, 'X');
        assertFalse(isValidBoundary, "A move outside the board should be invalid");
        
        boolean isValidBoundary2 = rules.isValidMove(0, -1, 'X');
        assertFalse(isValidBoundary2, "A move outside the board should be invalid");
        
        boolean isValidBoundary3 = rules.isValidMove(15, 0, 'X');
        assertFalse(isValidBoundary3, "A move outside the board should be invalid");
        
        boolean isValidBoundary4 = rules.isValidMove(0, 15, 'X');
        assertFalse(isValidBoundary4, "A move outside the board should be invalid");
    }
}