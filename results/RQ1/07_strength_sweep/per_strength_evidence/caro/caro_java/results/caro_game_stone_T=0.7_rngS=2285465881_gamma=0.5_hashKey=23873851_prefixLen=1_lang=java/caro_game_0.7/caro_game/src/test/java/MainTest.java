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
     * Test that the main entry point can be invoked without exceptions.
     * This validates the basic runtime wiring of the application.
     */
    @Test
    public void testMainEntryPoint() {
        // Simply invoke the main method to ensure no exceptions occur
        // This test ensures the runtime entry point works correctly
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic functionality of the Rules class.
     * Specifically tests that a valid move can be made on an empty board.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid on an empty board
        assertTrue(rules.isValidMove(0, 0, 'X'),
                "A move at position (0, 0) with symbol 'X' should be valid on an empty board");
    }

    /**
     * Test that placing a symbol updates the board correctly.
     */
    @Test
    public void testPlaceSymbolUpdatesBoard() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Place a symbol at position (5, 5)
        rules.placeSymbol(5, 5, 'O');
        
        // Verify that the symbol was placed correctly
        assertEquals('O', rules.getBoard()[5][5],
                "The symbol at position (5, 5) should be 'O'");
    }

    /**
     * Test that an invalid move (outside board boundaries) is rejected.
     */
    @Test
    public void testInvalidMoveOutsideBoundaries() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0, 'X'),
                "A move at position (-1, 0) should be invalid due to negative row");
        assertFalse(rules.isValidMove(0, -1, 'X'),
                "A move at position (0, -1) should be invalid due to negative column");
        assertFalse(rules.isValidMove(19, 0, 'X'),
                "A move at position (19, 0) should be invalid due to exceeding row boundary");
        assertFalse(rules.isValidMove(0, 19, 'X'),
                "A move at position (0, 19) should be invalid due to exceeding column boundary");
    }

    /**
     * Test that an invalid move (on an occupied cell) is rejected.
     */
    @Test
    public void testInvalidMoveOnOccupiedCell() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Place a symbol at position (10, 10)
        rules.placeSymbol(10, 10, 'X');
        
        // Test that placing another symbol at the same position is invalid
        assertFalse(rules.isValidMove(10, 10, 'O'),
                "A move at position (10, 10) should be invalid when already occupied");
    }
}