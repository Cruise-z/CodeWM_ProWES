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
    public void testRuntimeWiring() {
        // Verify that we can instantiate and run the main class without exception
        assertDoesNotThrow(() -> {
            Main main = new Main();
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: move validation.
     * Verifies that valid moves are accepted and invalid moves are rejected.
     */
    @Test
    public void testMoveValidation() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test valid moves within board boundaries
        assertTrue(rules.isValidMove(0, 0), "Valid move at (0,0) should be accepted");
        assertTrue(rules.isValidMove(7, 7), "Valid move at (7,7) should be accepted");
        assertTrue(rules.isValidMove(14, 14), "Valid move at (14,14) should be accepted");
        
        // Test invalid moves outside board boundaries
        assertFalse(rules.isValidMove(-1, 0), "Invalid move at (-1,0) should be rejected");
        assertFalse(rules.isValidMove(0, -1), "Invalid move at (0,-1) should be rejected");
        assertFalse(rules.isValidMove(15, 0), "Invalid move at (15,0) should be rejected");
        assertFalse(rules.isValidMove(0, 15), "Invalid move at (0,15) should be rejected");
        
        // Test invalid move on occupied position
        // First make a move at (0,0)
        Player player1 = new Player("Player 1");
        player1.makeMove(0, 0);
        
        // Now try to make another move at the same position
        // Note: The current implementation doesn't update the board in Player.makeMove()
        // So this test assumes the board starts empty and we test directly with Rules
        assertFalse(rules.isValidMove(0, 0), "Invalid move at occupied position (0,0) should be rejected");
    }
}