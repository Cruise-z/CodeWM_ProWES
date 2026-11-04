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

package com.example.caro;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the Main class can be instantiated and run without throwing exceptions.
     * This validates the basic runtime wiring of the application.
     */
    @Test
    public void testMainRuntimeWiring() {
        // This test ensures that the Main class can be instantiated and executed
        // without throwing any exceptions during the basic runtime flow.
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We don't actually call main() here because it would start the game
            // and potentially hang. Instead, we just verify that the object can be created.
        });
    }

    /**
     * Tests a basic core rule: valid move validation.
     * This validates that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        Rules rules = new Rules();
        char[][] board = {
            {' ', ' ', ' '},
            {' ', ' ', ' '},
            {' ', ' ', ' '}
        };

        // Test valid move in empty board
        assertTrue(rules.isValidMove(board, 0, 0), "Move at (0,0) should be valid on empty board");

        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(board, 3, 0), "Move at (3,0) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(board, 0, 3), "Move at (0,3) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(board, -1, 0), "Move at (-1,0) should be invalid (out of bounds)");

        // Test invalid move - occupied position
        board[0][0] = 'X';
        assertFalse(rules.isValidMove(board, 0, 0), "Move at (0,0) should be invalid on occupied position");
    }
}