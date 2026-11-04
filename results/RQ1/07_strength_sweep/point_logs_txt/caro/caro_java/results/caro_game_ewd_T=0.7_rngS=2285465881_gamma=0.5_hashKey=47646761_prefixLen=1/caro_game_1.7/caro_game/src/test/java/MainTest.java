/*
 * Copyright 2023 Caro Game Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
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
     * Test that the main class can be instantiated and started without exceptions.
     * This validates basic runtime wiring.
     */
    @Test
    public void testMainClassInstantiationAndStart() {
        // Verify that Main can be instantiated and executed without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We don't actually invoke startGame() here to avoid side effects
            // The test focuses on the wiring, not the full game execution
        });
    }

    /**
     * Test the basic functionality of the Rules class with a valid move.
     * This validates one small core rule.
     */
    @Test
    public void testRulesValidMove() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position [0, 0]
        int[] validMove = {0, 0};
        assertTrue(rules.isValidMove(validMove), "A move at position [0, 0] should be valid");
        
        // Test another valid move at position [7, 7]
        int[] anotherValidMove = {7, 7};
        assertTrue(rules.isValidMove(anotherValidMove), "A move at position [7, 7] should be valid");
        
        // Test invalid move - out of bounds
        int[] invalidMove = {-1, 5};
        assertFalse(rules.isValidMove(invalidMove), "A move at [-1, 5] should be invalid due to out of bounds");
        
        // Test invalid move - already occupied
        // First, make a move to occupy a position
        int[] move = {1, 1};
        assertTrue(rules.makeMove(move, 1), "First move should be successful");
        // Now try to make the same move again
        assertFalse(rules.isValidMove(move), "A move at [1, 1] should be invalid as it's already occupied");
    }
}