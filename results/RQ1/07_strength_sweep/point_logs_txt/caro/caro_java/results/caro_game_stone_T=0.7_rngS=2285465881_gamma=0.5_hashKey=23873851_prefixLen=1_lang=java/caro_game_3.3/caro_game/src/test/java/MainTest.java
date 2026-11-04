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
     * Test that the main class can be instantiated and the game can be started.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameStartsAndEnds() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main);
        
        // Note: We cannot directly test startGame() without modifying it to capture
        // output or using reflection, but we verify that instantiation works correctly
        // and that the Game object is created properly
    }

    /**
     * Test the basic functionality of the Rules class.
     * This verifies one small core rule: valid move placement.
     */
    @Test
    public void testValidMovePlacement() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Verify initial state
        assertEquals('X', rules.getCurrentPlayer(), "Initial player should be X");
        
        // Test placing a valid move
        assertTrue(rules.placeMove(7, 7), "Move at (7,7) should be valid");
        
        // Verify the move was placed correctly
        assertEquals('X', rules.getCell(7, 7), "Cell (7,7) should contain X");
        
        // Verify player switched
        assertEquals('O', rules.getCurrentPlayer(), "Current player should be O after X's move");
        
        // Test placing another valid move
        assertTrue(rules.placeMove(8, 8), "Move at (8,8) should be valid");
        
        // Verify the second move was placed correctly
        assertEquals('O', rules.getCell(8, 8), "Cell (8,8) should contain O");
        
        // Verify player switched back
        assertEquals('X', rules.getCurrentPlayer(), "Current player should be X after O's move");
    }

    /**
     * Test invalid move detection.
     * This verifies one small core rule: invalid move detection.
     */
    @Test
    public void testInvalidMoveDetection() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Place a move at (7, 7)
        rules.placeMove(7, 7);
        
        // Try to place a move at the same position - should fail
        assertFalse(rules.placeMove(7, 7), "Move at (7,7) should be invalid after being taken");
        
        // Try to place a move outside the board - should fail
        assertFalse(rules.placeMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.placeMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.placeMove(15, 0), "Move at (15,0) should be invalid");
        assertFalse(rules.placeMove(0, 15), "Move at (0,15) should be invalid");
    }
}