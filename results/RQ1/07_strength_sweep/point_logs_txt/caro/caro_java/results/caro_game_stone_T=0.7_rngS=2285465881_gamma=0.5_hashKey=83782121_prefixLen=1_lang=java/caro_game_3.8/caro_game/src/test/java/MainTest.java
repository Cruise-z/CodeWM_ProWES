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
 * Test class for the Caro game protocol.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that we can create a Main instance
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that we can create a Game instance
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that we can call startGame and endGame methods
        assertDoesNotThrow(() -> {
            game.startGame();
            game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * Specifically tests that moves within bounds on an empty board are valid.
     */
    @Test
    public void testMoveValidity() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test valid moves within bounds
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(9, 9), "Move at (9,9) should be valid");
        assertTrue(rules.isValidMove(18, 18), "Move at (18,18) should be valid");
        
        // Test invalid moves outside bounds
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19), "Move at (0,19) should be invalid");
        
        // Test that a move on an occupied cell is invalid
        rules.placePiece(5, 5, 1);
        assertFalse(rules.isValidMove(5, 5), "Move at (5,5) should be invalid after placement");
    }
}