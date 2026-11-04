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
        // Verify that we can instantiate and run the main class
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that we can start and end the game without throwing exceptions
        // Note: This test doesn't actually verify game logic, just that the 
        // runtime wiring works as expected
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the Rules class.
     * Specifically tests that an invalid move (outside board bounds) is properly rejected.
     */
    @Test
    public void testMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that an invalid move outside board bounds is rejected
        assertFalse(rules.isValidMove(-1, 0, 1), "Move at row -1 should be invalid");
        assertFalse(rules.isValidMove(0, -1, 1), "Move at col -1 should be invalid");
        assertFalse(rules.isValidMove(15, 0, 1), "Move at row 15 should be invalid");
        assertFalse(rules.isValidMove(0, 15, 1), "Move at col 15 should be invalid");
        
        // Test that a valid move is accepted
        assertTrue(rules.isValidMove(7, 7, 1), "Valid move at center should be accepted");
        
        // Test that an invalid player number is rejected
        assertFalse(rules.isValidMove(0, 0, 0), "Player 0 should be invalid");
        assertFalse(rules.isValidMove(0, 0, 3), "Player 3 should be invalid");
    }
}