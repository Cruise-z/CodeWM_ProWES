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

package com.caro.game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main entry point can be invoked without exceptions.
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testMainEntryPoint() {
        // Simply invoke the main method to verify it doesn't throw exceptions
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    /**
     * Test the basic game orchestration functionality.
     * Verifies that Game can be instantiated and its methods can be called.
     */
    @Test
    public void testGameOrchestration() {
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that players are properly initialized
        // Note: We cannot directly access private fields, so we test through methods
        assertDoesNotThrow(() -> game.startGame());
        assertDoesNotThrow(() -> game.endGame());
    }

    /**
     * Test the core rule validation functionality.
     * Specifically tests that isValidMove returns correct results for valid and invalid moves.
     */
    @Test
    public void testCoreRuleValidation() {
        Rules rules = new Rules();
        assertNotNull(rules);
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(9, 9, 'X'));
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 0, 'X'));
        assertFalse(rules.isValidMove(0, -1, 'X'));
        assertFalse(rules.isValidMove(20, 0, 'X'));
        assertFalse(rules.isValidMove(0, 20, 'X'));
        
        // Test invalid move on occupied position
        rules.placeSymbol(5, 5, 'O');
        assertFalse(rules.isValidMove(5, 5, 'X'));
    }
}