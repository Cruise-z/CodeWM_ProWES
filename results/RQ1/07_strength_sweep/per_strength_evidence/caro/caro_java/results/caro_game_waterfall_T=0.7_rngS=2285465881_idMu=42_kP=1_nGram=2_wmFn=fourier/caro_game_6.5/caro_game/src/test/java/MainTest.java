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
     * Tests one small core rule: the ability of the Rules class to validate moves correctly.
     * Specifically tests that:
     * 1. Valid moves are accepted
     * 2. Invalid moves (out of bounds) are rejected
     * 3. Invalid moves (occupied positions) are rejected
     */
    @Test
    public void testMoveValidationRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test 1: Valid move in the center of the board should be accepted
        assertTrue(rules.isValidMove(7, 7, 1), 
            "Valid move in center should be accepted");
        
        // Test 2: Move outside board boundaries should be rejected
        assertFalse(rules.isValidMove(-1, 7, 1), 
            "Move with negative row should be rejected");
        assertFalse(rules.isValidMove(15, 7, 1), 
            "Move with out-of-bound row should be rejected");
        assertFalse(rules.isValidMove(7, -1, 1), 
            "Move with negative column should be rejected");
        assertFalse(rules.isValidMove(7, 15, 1), 
            "Move with out-of-bound column should be rejected");
        
        // Test 3: Move on an occupied position should be rejected
        // First make a move to occupy a position
        rules.isValidMove(5, 5, 1); // This should succeed
        rules.checkWinCondition(5, 5, 1); // This will update the board
        
        assertFalse(rules.isValidMove(5, 5, 2), 
            "Move on occupied position should be rejected");
        
        // Test 4: Invalid player number should be rejected
        assertFalse(rules.isValidMove(7, 7, 0), 
            "Invalid player number 0 should be rejected");
        assertFalse(rules.isValidMove(7, 7, 3), 
            "Invalid player number 3 should be rejected");
    }
}