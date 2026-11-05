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
    public void testMainRuntimeWiring() {
        // Simply verify that the main class can be instantiated and run
        // without throwing any exceptions. The actual game logic is tested
        // in other components.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the game rules.
     * Specifically tests that a valid move can be made on an empty board.
     */
    @Test
    public void testBasicRuleValidation() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Verify that the initial board is empty
        char[][] board = rules.getBoard();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                assertEquals(' ', board[i][j], 
                    "Board should be initialized with empty spaces");
            }
        }
        
        // Test that a move at position (1,1) is valid on an empty board
        assertTrue(rules.isValidMove(1, 1), 
            "Move at center position (1,1) should be valid on empty board");
        
        // Make the move
        assertTrue(rules.makeMove(1, 1, 'X'), 
            "Move should be successful when valid");
        
        // Verify the move was recorded correctly
        assertEquals('X', board[1][1], 
            "Player X's move should be recorded on the board");
        
        // Test that a move at the same position is now invalid
        assertFalse(rules.isValidMove(1, 1), 
            "Move at occupied position (1,1) should be invalid");
    }
}