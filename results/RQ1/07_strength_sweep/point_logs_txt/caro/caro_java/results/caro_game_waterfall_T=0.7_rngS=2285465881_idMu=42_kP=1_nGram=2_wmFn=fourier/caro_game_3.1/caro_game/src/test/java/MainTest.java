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
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
        
        // Verify that Game can be instantiated and methods can be called
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game);
            game.startGame();
            game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically tests that valid moves return true and invalid moves return false.
     */
    @Test
    public void testMoveValidationRule() {
        // Create a new Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test valid moves within the board boundaries
        assertTrue(rules.isValidMove(0, 0), "Valid move at (0,0) should return true");
        assertTrue(rules.isValidMove(9, 9), "Valid move at (9,9) should return true");
        assertTrue(rules.isValidMove(18, 18), "Valid move at (18,18) should return true");
        
        // Test invalid moves outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Invalid move at (-1,0) should return false");
        assertFalse(rules.isValidMove(0, -1), "Invalid move at (0,-1) should return false");
        assertFalse(rules.isValidMove(19, 0), "Invalid move at (19,0) should return false");
        assertFalse(rules.isValidMove(0, 19), "Invalid move at (0,19) should return false");
        
        // Test that after making a move, the position becomes invalid
        rules.makeMove(9, 9, 'X');
        assertFalse(rules.isValidMove(9, 9), "Move at (9,9) should be invalid after being taken");
    }
}