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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that we can create an instance of Main
        Main main = new Main();
        assertNotNull(main, "Main instance should not be null");

        // Verify that we can create a Game instance through Main
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        // Verify that we can call startGame and endGame methods
        assertDoesNotThrow(() -> {
            game.startGame();
        }, "startGame should not throw an exception");

        assertDoesNotThrow(() -> {
            game.endGame();
        }, "endGame should not throw an exception");
    }

    /**
     * Tests one small core rule: move validation.
     * Specifically tests that an invalid move (outside board bounds) is correctly rejected.
     */
    @Test
    public void testMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        assertNotNull(rules, "Rules instance should not be null");

        // Test an invalid move outside board bounds
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1, 0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0, -1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15, 0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0, 15) should be invalid");

        // Test a valid move at the center of the board
        assertTrue(rules.isValidMove(7, 7), "Move at (7, 7) should be valid");

        // Test a valid move at the corner of the board
        assertTrue(rules.isValidMove(0, 0), "Move at (0, 0) should be valid");

        // Test a valid move at the edge of the board
        assertTrue(rules.isValidMove(0, 7), "Move at (0, 7) should be valid");

        // Test that an occupied position is invalid
        rules.recordMove(1, 7, 7); // Record a move at (7, 7)
        assertFalse(rules.isValidMove(7, 7), "Move at (7, 7) should be invalid after being occupied");
    }
}