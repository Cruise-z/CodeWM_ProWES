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
        // Simply verify that the Main class can be instantiated and its main method runs
        // without throwing any exceptions. This ensures basic runtime wiring works.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests a basic core rule: move validation.
     * Verifies that the game rules correctly validate moves on the board.
     */
    @Test
    public void testBasicMoveValidation() {
        // Create a rules instance to test
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(1, 1), "Center position should be valid initially");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Negative row should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Negative column should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Row beyond board size should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Column beyond board size should be invalid");
        
        // Test move on occupied cell
        rules.makeMove(0, 0, 'X'); // Make a move
        assertFalse(rules.isValidMove(0, 0), "Occupied cell should be invalid");
    }
}