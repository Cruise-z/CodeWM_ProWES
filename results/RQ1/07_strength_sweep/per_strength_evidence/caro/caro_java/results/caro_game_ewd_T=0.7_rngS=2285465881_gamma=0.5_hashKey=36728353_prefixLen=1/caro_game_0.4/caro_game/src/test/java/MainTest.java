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
     * This validates the basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // This test ensures that the Main class can be instantiated and executed
        // without throwing exceptions, verifying basic runtime wiring.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the core rule validation for a valid move.
     * This validates one small core rule from the Rules class.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance to test the rule validation
        Rules rules = new Rules();
        
        // Test a valid move at position (7, 7)
        assertTrue(rules.isValidMove(7, 7, "Player 1"),
                "A move at an empty position should be valid");
        
        // Test that the move is actually recorded on the board
        rules.recordMove(7, 7, "Player 1");
        
        // Verify the move was recorded correctly
        assertEquals("Player 1", rules.getBoard()[7][7],
                "The move should be recorded on the board");
        
        // Test an invalid move at the same position (occupied)
        assertFalse(rules.isValidMove(7, 7, "Player 2"),
                "A move at an occupied position should be invalid");
    }

    /**
     * Tests the win condition checking functionality.
     * This validates another core rule from the Rules class.
     */
    @Test
    public void testWinConditionRule() {
        // Create a Rules instance to test the win condition
        Rules rules = new Rules();
        
        // Place 5 consecutive stones horizontally for Player 1
        for (int i = 0; i < 5; i++) {
            rules.recordMove(7, 7 + i, "Player 1");
        }
        
        // Check if Player 1 has won
        assertTrue(rules.checkWinCondition(7, 7, "Player 1"),
                "Player 1 should win with 5 consecutive horizontal stones");
        
        // Reset board and test vertical win
        Rules rules2 = new Rules();
        for (int i = 0; i < 5; i++) {
            rules2.recordMove(7 + i, 7, "Player 2");
        }
        
        // Check if Player 2 has won
        assertTrue(rules2.checkWinCondition(7, 7, "Player 2"),
                "Player 2 should win with 5 consecutive vertical stones");
    }
}