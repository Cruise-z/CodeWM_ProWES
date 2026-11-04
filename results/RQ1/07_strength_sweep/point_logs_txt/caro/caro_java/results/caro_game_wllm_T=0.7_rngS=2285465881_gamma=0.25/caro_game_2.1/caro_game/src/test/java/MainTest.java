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
        // Create the main class which should initialize and start the game
        Main main = new Main();
        
        // Verify that the game object was created
        assertNotNull(main);
        
        // Note: Actual game execution is tested through Game class methods
        // This test primarily checks that the runtime entry point works
    }

    /**
     * Tests the basic functionality of the Rules class.
     * Specifically tests that a move is valid when the position is empty.
     */
    @Test
    public void testValidMoveOnEmptyPosition() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) is valid when it's empty
        assertTrue(rules.isValidMove(0, 0), 
            "A move at an empty position should be valid");
        
        // Test that a move at position (7,7) is valid when it's empty  
        assertTrue(rules.isValidMove(7, 7),
            "A move at another empty position should be valid");
    }

    /**
     * Tests that a move is invalid when the position is out of bounds.
     */
    @Test
    public void testInvalidMoveOutOfBounds() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test that a move outside the board is invalid
        assertFalse(rules.isValidMove(-1, 0), 
            "A move with negative row index should be invalid");
        
        assertFalse(rules.isValidMove(0, -1),
            "A move with negative column index should be invalid");
        
        assertFalse(rules.isValidMove(15, 0),
            "A move beyond board size should be invalid");
        
        assertFalse(rules.isValidMove(0, 15),
            "A move beyond board size should be invalid");
    }

    /**
     * Tests that a move is invalid when the position is already occupied.
     */
    @Test
    public void testInvalidMoveOnOccupiedPosition() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Make a move to occupy a position
        rules.makeMove(0, 0, 'X');
        
        // Test that the same position is now invalid
        assertFalse(rules.isValidMove(0, 0),
            "A move on an occupied position should be invalid");
    }
}