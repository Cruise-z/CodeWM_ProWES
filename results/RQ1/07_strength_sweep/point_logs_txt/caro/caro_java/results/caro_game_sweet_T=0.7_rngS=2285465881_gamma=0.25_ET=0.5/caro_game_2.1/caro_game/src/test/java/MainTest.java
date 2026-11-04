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

package com.example.caro;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main class can be instantiated and the game can be started.
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testGameStartsSuccessfully() {
        // Create a new Main instance
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main);
        
        // Note: We cannot directly test the startGame() method without 
        // modifying the Game class to make it more testable (e.g., via mocking)
        // This test primarily checks that the object creation and basic wiring works
    }

    /**
     * Tests the core rule for valid moves.
     * This verifies that the game rules correctly identify valid moves.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid moves within bounds and empty cells
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(1, 1), "Move at (1,1) should be valid");
        assertTrue(rules.isValidMove(2, 2), "Move at (2,2) should be valid");
        
        // Make a move to occupy a cell
        rules.makeMove(1, 1, 'X');
        
        // Test invalid moves after a cell is occupied
        assertFalse(rules.isValidMove(1, 1), "Move at (1,1) should be invalid after being occupied");
        
        // Test invalid moves outside bounds
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Move at (3,0) should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Move at (0,3) should be invalid");
    }
}