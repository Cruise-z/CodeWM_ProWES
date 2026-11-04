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
        // Verify that we can create instances without exceptions
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that Players can be created
        Player player1 = new Player("Player 1");
        Player player2 = new Player("Player 2");
        assertNotNull(player1);
        assertNotNull(player2);
        assertEquals("Player 1", player1.getName());
        assertEquals("Player 2", player2.getName());
        
        // Verify that Rules can be instantiated
        Rules rules = new Rules();
        assertNotNull(rules);
    }

    /**
     * Tests one small core rule: validating a move on the board.
     * This test ensures that the Rules.isValidMove method works correctly
     * for valid and invalid positions.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test valid moves within the board
        assertTrue(rules.isValidMove(0, 0));
        assertTrue(rules.isValidMove(7, 7));
        assertTrue(rules.isValidMove(14, 14));
        
        // Test invalid moves outside the board
        assertFalse(rules.isValidMove(-1, 0));
        assertFalse(rules.isValidMove(0, -1));
        assertFalse(rules.isValidMove(15, 0));
        assertFalse(rules.isValidMove(0, 15));
        
        // Test that a move becomes invalid after placing a stone
        rules.placeStone(7, 7, 1);
        assertFalse(rules.isValidMove(7, 7));
    }
}