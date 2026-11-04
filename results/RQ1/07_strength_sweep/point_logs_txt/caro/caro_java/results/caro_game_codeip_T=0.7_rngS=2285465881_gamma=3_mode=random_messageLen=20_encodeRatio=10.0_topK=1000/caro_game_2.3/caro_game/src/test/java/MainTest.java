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
    public void testMainApplicationStartup() {
        // Simply verify that the main class can be instantiated and executed
        // without throwing any exceptions. The actual game logic is tested
        // in more specific unit tests below.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the Rules class to ensure that
     * move validation works correctly for valid and invalid positions.
     */
    @Test
    public void testRulesMoveValidation() {
        Rules rules = new Rules();

        // Test valid moves within board boundaries
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(9, 9), "Move at (9,9) should be valid");
        assertTrue(rules.isValidMove(18, 18), "Move at (18,18) should be valid");

        // Test invalid moves outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19), "Move at (0,19) should be invalid");

        // Test invalid moves on occupied cells
        rules.placeSymbol('X', 5, 5);
        assertFalse(rules.isValidMove(5, 5), "Move at (5,5) should be invalid when occupied");
    }

    /**
     * Tests the win condition checking functionality of the Rules class.
     * Verifies that a win is detected when a player has five consecutive symbols.
     */
    @Test
    public void testRulesWinCondition() {
        Rules rules = new Rules();

        // Place five consecutive 'O' symbols horizontally
        rules.placeSymbol('O', 9, 5);
        rules.placeSymbol('O', 9, 6);
        rules.placeSymbol('O', 9, 7);
        rules.placeSymbol('O', 9, 8);
        rules.placeSymbol('O', 9, 9);

        // Check that the win condition is met for player 'O'
        assertTrue(rules.checkWinCondition('O', 9, 9),
                "Player 'O' should win with five consecutive symbols horizontally");

        // Reset board and test vertical win
        Rules rules2 = new Rules();
        rules2.placeSymbol('X', 5, 9);
        rules2.placeSymbol('X', 6, 9);
        rules2.placeSymbol('X', 7, 9);
        rules2.placeSymbol('X', 8, 9);
        rules2.placeSymbol('X', 9, 9);

        assertTrue(rules2.checkWinCondition('X', 9, 9),
                "Player 'X' should win with five consecutive symbols vertically");
    }
}