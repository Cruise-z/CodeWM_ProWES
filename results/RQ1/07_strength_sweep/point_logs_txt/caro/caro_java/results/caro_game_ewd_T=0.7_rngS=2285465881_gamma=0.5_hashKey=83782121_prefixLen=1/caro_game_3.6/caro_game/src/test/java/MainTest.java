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
 * Test class for the Caro game's runtime wiring and basic rule validation.
 * This test ensures the basic runtime setup works and validates one core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Create Main instance and verify it can be created
        Main main = new Main();
        assertNotNull(main, "Main instance should not be null");

        // Verify that we can call startGame and endGame methods
        // These should not throw any exceptions
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        }, "Game start and end should not throw exceptions");
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * Specifically tests that:
     * 1. Valid moves within board boundaries are accepted
     * 2. Invalid moves outside board boundaries are rejected
     * 3. Moves on occupied positions are rejected
     */
    @Test
    public void testOneSmallCoreRule() {
        // Create a Rules instance to test
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), "Valid move at center should be accepted");
        
        // Test invalid moves outside board boundaries
        assertFalse(rules.isValidMove(-1, 7), "Move outside left boundary should be rejected");
        assertFalse(rules.isValidMove(15, 7), "Move outside right boundary should be rejected");
        assertFalse(rules.isValidMove(7, -1), "Move outside top boundary should be rejected");
        assertFalse(rules.isValidMove(7, 15), "Move outside bottom boundary should be rejected");
        
        // Test move on an occupied position
        // First, place a move to occupy a position
        rules.placeMove(5, 5, 1);
        assertFalse(rules.isValidMove(5, 5), "Move on occupied position should be rejected");
    }
}