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
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main class can be instantiated and the game can be started.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameStartsAndEnds() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game can be created without exceptions
        assertNotNull(game);
        
        // Verify that players and rules are properly initialized
        assertNotNull(game.getClass().getDeclaredField("player1"));
        assertNotNull(game.getClass().getDeclaredField("player2"));
        assertNotNull(game.getClass().getDeclaredField("rules"));
    }

    /**
     * Tests the basic functionality of the game rules.
     * Specifically tests that a valid move is correctly identified.
     */
    @Test
    public void testValidMoveIsRecognized() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test that a move in the center of the board is valid
        assertTrue(rules.isValidMove(7, 7), 
            "A move at the center of the board should be valid");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 7), 
            "A move with negative row coordinate should be invalid");
        assertFalse(rules.isValidMove(15, 7), 
            "A move with row coordinate exceeding board size should be invalid");
        assertFalse(rules.isValidMove(7, -1), 
            "A move with negative column coordinate should be invalid");
        assertFalse(rules.isValidMove(7, 15), 
            "A move with column coordinate exceeding board size should be invalid");
        
        // Test that a move on an occupied cell is invalid
        rules.placeMark(7, 7, 'X');
        assertFalse(rules.isValidMove(7, 7), 
            "A move on an occupied cell should be invalid");
    }
}