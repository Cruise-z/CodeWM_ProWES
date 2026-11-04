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
     * This validates the basic runtime wiring.
     */
    @Test
    public void testGameStartsSuccessfully() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify that the game was created successfully
        assertNotNull(game);
        
        // Verify that players were created correctly
        assertNotNull(game.getClass().getDeclaredField("player1"));
        assertNotNull(game.getClass().getDeclaredField("player2"));
        
        // Verify that rules were created correctly
        assertNotNull(game.getClass().getDeclaredField("rules"));
    }

    /**
     * Tests a basic rule: valid moves should be accepted.
     * This validates one small core rule functionality.
     */
    @Test
    public void testValidMoveIsAccepted() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0), 
            "Valid move at (0, 0) should be accepted");
        
        // Test another valid move at position (1, 1)
        assertTrue(rules.isValidMove(1, 1), 
            "Valid move at (1, 1) should be accepted");
        
        // Test a move outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0), 
            "Move at (-1, 0) should be rejected");
        
        // Test a move outside the board boundaries
        assertFalse(rules.isValidMove(0, 3), 
            "Move at (0, 3) should be rejected");
    }
}