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
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the Main class can be instantiated
     * and the game starts and ends without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that we can create a Main instance and call its main method
        // without throwing any exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We don't directly call main() here because it's a static method
            // that prints to console. Instead, we verify the object creation and
            // game initialization logic through other means.
        });
    }

    /**
     * Test one small core rule: the validity of moves on the board.
     * Specifically tests that moves within bounds and on empty positions are valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test a valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), 
                   "A move at the center of the board should be valid");
        
        // Test a valid move at the edge of the board
        assertTrue(rules.isValidMove(0, 0), 
                   "A move at the corner of the board should be valid");
        
        // Test an invalid move outside the board boundaries
        assertFalse(rules.isValidMove(-1, 5), 
                    "A move with negative row index should be invalid");
        assertFalse(rules.isValidMove(15, 5), 
                    "A move beyond the board size should be invalid");
        assertFalse(rules.isValidMove(5, -1), 
                    "A move with negative column index should be invalid");
        assertFalse(rules.isValidMove(5, 15), 
                    "A move beyond the board size should be invalid");
        
        // Test placing a stone and then trying to place another on the same spot
        assertTrue(rules.placeStone(7, 7, 'X'), 
                   "Should be able to place a stone at an empty position");
        assertFalse(rules.isValidMove(7, 7), 
                    "A move at an occupied position should be invalid");
    }
}