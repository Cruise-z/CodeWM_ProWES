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
     * Tests basic runtime wiring by ensuring the main application can be initialized
     * and executed without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Simply verify that we can create instances and call methods
        // without throwing exceptions
        Game game = new Game();
        assertNotNull(game);
        
        Player player1 = game.getPlayer1();
        Player player2 = game.getPlayer2();
        assertNotNull(player1);
        assertNotNull(player2);
        
        Rules rules = game.getRules();
        assertNotNull(rules);
    }

    /**
     * Tests one small core rule: move validation.
     * Ensures that valid moves are accepted and invalid moves are rejected.
     */
    @Test
    public void testMoveValidation() {
        Game game = new Game();
        Rules rules = game.getRules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7));
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 5));
        assertFalse(rules.isValidMove(15, 5));
        assertFalse(rules.isValidMove(5, -1));
        assertFalse(rules.isValidMove(5, 15));
        
        // Test invalid move on occupied cell
        rules.makeMoveOnBoard(7, 7);
        assertFalse(rules.isValidMove(7, 7));
    }
}