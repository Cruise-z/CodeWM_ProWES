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

import static org.junit.Assert.*;

import org.junit.Test;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that the Main class can properly instantiate and interact with Game,
     * Player, and Rules classes.
     */
    @Test
    public void testRuntimeWiring() {
        // Create instances of all key components
        Game game = new Game();
        Player player1 = game.getPlayer1();
        Player player2 = game.getPlayer2();
        Rules rules = game.getRules();

        // Verify that players have correct names
        assertEquals("Player 1", player1.getName());
        assertEquals("Player 2", player2.getName());

        // Verify that rules instance is not null
        assertNotNull(rules);

        // Verify that game has been initialized correctly
        assertNotNull(game);
    }

    /**
     * Tests one small core rule: move validation.
     * Ensures that the Rules class correctly validates moves on the board.
     */
    @Test
    public void testMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();

        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7));

        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 5));
        assertFalse(rules.isValidMove(15, 5));
        assertFalse(rules.isValidMove(5, -1));
        assertFalse(rules.isValidMove(5, 15));

        // Test invalid move on occupied cell
        rules.makeMoveOnBoard(7, 7); // Make a move to occupy the cell
        assertFalse(rules.isValidMove(7, 7)); // Try to make another move on the same cell
    }
}