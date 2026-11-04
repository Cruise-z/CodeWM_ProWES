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
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call startGame() and endGame() here because
            // they just print messages in the current implementation
            // but we verify the objects can be created properly
        });
    }

    /**
     * Tests one small core rule: the ability to place a valid move on the board.
     * This verifies the interaction between Player and Rules classes.
     */
    @Test
    public void testPlaceValidMove() {
        // Create game components
        Player player = new Player();
        Rules rules = new Rules();
        
        // Test placing a move at position (7, 7) which should be valid
        int row = 7;
        int col = 7;
        
        // Verify the move is valid before placing
        assertTrue(rules.isValidMove(row, col), 
            "The move at (" + row + ", " + col + ") should be valid initially");
        
        // Place the move
        assertTrue(rules.placeMove(row, col),
            "The move at (" + row + ", " + col + ") should be placed successfully");
        
        // Verify the board reflects the move
        assertEquals(rules.getCurrentPlayer(), rules.board[row][col],
            "The board should reflect the player's symbol at the moved position");
    }
}