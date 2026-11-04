/*
 * Copyright 2023 Caro Game Developers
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
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that the Main class can instantiate and interact with Game,
     * Player, and Rules classes correctly.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that we can create instances of all core classes
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");

        Player player1 = game.getPlayer1();
        Player player2 = game.getPlayer2();
        assertNotNull(player1, "Player1 instance should not be null");
        assertNotNull(player2, "Player2 instance should not be null");

        Rules rules = game.getRules();
        assertNotNull(rules, "Rules instance should not be null");

        // Verify that players have correct names
        assertEquals("Player 1", player1.getName(), "Player1 should have name 'Player 1'");
        assertEquals("Player 2", player2.getName(), "Player2 should have name 'Player 2'");
    }

    /**
     * Tests one small core rule: move validation.
     * Verifies that the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testMoveValidationRule() {
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), "Center position should be valid");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 5), "Row below board should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Row above board should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Column left of board should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Column right of board should be invalid");
        
        // Test invalid move on occupied position
        rules.placeMark(7, 7, 'X'); // Place a mark
        assertFalse(rules.isValidMove(7, 7), "Occupied position should be invalid");
    }
}