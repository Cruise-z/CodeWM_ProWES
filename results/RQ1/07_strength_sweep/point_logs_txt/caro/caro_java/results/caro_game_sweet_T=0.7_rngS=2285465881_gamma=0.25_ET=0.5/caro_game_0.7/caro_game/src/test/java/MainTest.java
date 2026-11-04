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
     * Test that the main application can be instantiated and run without exceptions.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that we can instantiate and run the main class
        // The actual game logic is tested separately
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic functionality of the game rules.
     * Specifically tests that a valid move can be placed on the board.
     */
    @Test
    public void testBasicRuleFunctionality() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (7,7) is valid initially
        assertTrue(rules.isValidMove(7, 7), "Move at center should be valid initially");
        
        // Place a move at position (7,7)
        assertTrue(rules.placeMove(7, 7), "Should be able to place a move at (7,7)");
        
        // Test that the same position is no longer valid after placing a move
        assertFalse(rules.isValidMove(7, 7), "Position (7,7) should be occupied after placing a move");
        
        // Test that a move outside the board is invalid
        assertFalse(rules.isValidMove(-1, 5), "Move at (-1,5) should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Move at (15,5) should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Move at (5,-1) should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Move at (5,15) should be invalid");
    }
}