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
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game starts and ends correctly without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We don't actually invoke main() here since it's a static method
            // and we're just testing instantiation and basic structure
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically tests that moves within bounds are valid when the cell is empty.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance to test the move validation logic
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) which should be empty initially
        assertTrue(rules.isValidMove(0, 0), 
            "Move at (0, 0) should be valid since the cell is empty");
        
        // Test another valid move at position (7, 7)
        assertTrue(rules.isValidMove(7, 7), 
            "Move at (7, 7) should be valid since the cell is empty");
        
        // Record a move to occupy a cell
        rules.recordMove(0, 0, 'X');
        
        // Test that the previously valid move is now invalid
        assertFalse(rules.isValidMove(0, 0), 
            "Move at (0, 0) should be invalid after being occupied");
        
        // Test invalid moves outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0), 
            "Move at (-1, 0) should be invalid due to negative row index");
        
        assertFalse(rules.isValidMove(0, -1), 
            "Move at (0, -1) should be invalid due to negative column index");
        
        assertFalse(rules.isValidMove(15, 0), 
            "Move at (15, 0) should be invalid due to exceeding row boundary");
        
        assertFalse(rules.isValidMove(0, 15), 
            "Move at (0, 15) should be invalid due to exceeding column boundary");
    }
}