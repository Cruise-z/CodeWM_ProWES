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
 * Protocol-level test for the Caro game.
 * This test ensures basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main class can be instantiated and the game can be started.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainGameStart() {
        // Verify that we can create a Main instance and start the game
        Main main = new Main();
        assertNotNull(main);
        
        // Note: We cannot easily test the actual game flow here due to
        // the print statements in the current implementation.
        // This test mainly ensures the classes can be wired together.
    }

    /**
     * Test the basic win condition checking for a horizontal win.
     * This verifies one small core rule.
     */
    @Test
    public void testHorizontalWinCondition() {
        // Create a sample board with a horizontal win for player 'X'
        char[][] board = {
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {'X', 'X', 'X', 'X', 'X', ' ', ' ', ' ', ' ', ' '}
        };

        Rules rules = new Rules();
        boolean win = rules.checkWinCondition(board, 'X');
        assertTrue(win, "Horizontal win condition should be detected");
    }

    /**
     * Test the basic win condition checking for a vertical win.
     * This verifies one small core rule.
     */
    @Test
    public void testVerticalWinCondition() {
        // Create a sample board with a vertical win for player 'O'
        char[][] board = {
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {'O', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {'O', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '}
        };

        Rules rules = new Rules();
        boolean win = rules.checkWinCondition(board, 'O');
        assertTrue(win, "Vertical win condition should be detected");
    }

    /**
     * Test the basic win condition checking for a diagonal win (top-left to bottom-right).
     * This verifies one small core rule.
     */
    @Test
    public void testDiagonalWinCondition() {
        // Create a sample board with a diagonal win for player 'X'
        char[][] board = {
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {'X', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '}
        };

        // Add more X's to form a diagonal win
        board[8][8] = 'X';
        board[7][7] = 'X';
        board[6][6] = 'X';
        board[5][5] = 'X';

        Rules rules = new Rules();
        boolean win = rules.checkWinCondition(board, 'X');
        assertTrue(win, "Diagonal win condition should be detected");
    }

    /**
     * Test the basic win condition checking when no win exists.
     * This verifies one small core rule.
     */
    @Test
    public void testNoWinCondition() {
        // Create a sample board with no win
        char[][] board = {
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {'X', 'O', 'X', 'O', 'X', 'O', 'X', 'O', 'X', 'O'}
        };

        Rules rules = new Rules();
        boolean win = rules.checkWinCondition(board);
        assertFalse(win, "No win condition should be detected");
    }

    /**
     * Test the validity of a move that is within bounds and empty.
     * This verifies one small core rule.
     */
    @Test
    public void testValidMove() {
        // Create a sample board
        char[][] board = {
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '}
        };

        Rules rules = new Rules();
        boolean valid = rules.isValidMove(5, 5, board);
        assertTrue(valid, "Move at (5,5) should be valid");
    }

    /**
     * Test the validity of a move that is out of bounds.
     * This verifies one small core rule.
     */
    @Test
    public void testInvalidMoveOutOfBounds() {
        // Create a sample board
        char[][] board = {
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '}
        };

        Rules rules = new Rules();
        boolean valid = rules.isValidMove(10, 5, board); // Out of bounds
        assertFalse(valid, "Move at (10,5) should be invalid due to out of bounds");
    }

    /**
     * Test the validity of a move that tries to place on an occupied cell.
     * This verifies one small core rule.
     */
    @Test
    public void testInvalidMoveOccupied() {
        // Create a sample board
        char[][] board = {
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
            {'X', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '}
        };

        Rules rules = new Rules();
        boolean valid = rules.isValidMove(9, 0, board); // Position already occupied
        assertFalse(valid, "Move at (9,0) should be invalid due to occupied cell");
    }
}