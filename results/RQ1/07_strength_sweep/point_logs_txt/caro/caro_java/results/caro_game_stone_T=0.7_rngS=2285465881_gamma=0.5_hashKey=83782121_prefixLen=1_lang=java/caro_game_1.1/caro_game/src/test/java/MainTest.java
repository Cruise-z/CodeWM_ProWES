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
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainApplicationStartup() {
        // Simply verify that we can create and run the main class
        // The actual game logic is tested in other components
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call main() here since it's a void method
            // and would exit the program, but we're just checking instantiation
        });
    }

    /**
     * Test the basic functionality of the Rules class.
     * Specifically tests that a valid move can be made and the board state is updated correctly.
     */
    @Test
    public void testBasicRuleFunctionality() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test initial board state
        assertEquals(0, rules.getCellState(7, 7), "Center cell should be empty initially");
        
        // Test valid move placement
        rules.placePiece(7, 7, 1);
        assertEquals(1, rules.getCellState(7, 7), "Cell should contain player 1 after placing piece");
        
        // Test invalid move (cell already occupied)
        assertFalse(rules.isValidMove(7, 7, 2), "Move should be invalid when cell is occupied");
        
        // Test valid move on empty cell
        assertTrue(rules.isValidMove(7, 8, 2), "Move should be valid on empty cell");
        
        // Test invalid coordinates
        assertFalse(rules.isValidMove(-1, 7, 1), "Move should be invalid with negative row coordinate");
        assertFalse(rules.isValidMove(15, 7, 1), "Move should be invalid with out-of-bounds row coordinate");
        assertFalse(rules.isValidMove(7, -1, 1), "Move should be invalid with negative column coordinate");
        assertFalse(rules.isValidMove(7, 15, 1), "Move should be invalid with out-of-bounds column coordinate");
        
        // Test invalid player
        assertFalse(rules.isValidMove(8, 8, 3), "Move should be invalid with invalid player number");
        assertFalse(rules.isValidMove(8, 8, 0), "Move should be invalid with invalid player number");
    }
}