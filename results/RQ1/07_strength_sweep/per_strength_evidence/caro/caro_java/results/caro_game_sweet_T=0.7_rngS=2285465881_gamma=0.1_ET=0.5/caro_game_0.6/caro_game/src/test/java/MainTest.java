/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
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
     * Test that the main application can be instantiated and run without exceptions.
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainApplicationInstantiation() {
        // Simply verify that we can create an instance of Main
        // and that it doesn't throw exceptions during construction
        assertDoesNotThrow(() -> new Main());
    }

    /**
     * Test the basic game flow by creating a game instance and calling start/end methods.
     * This verifies the game orchestration functionality.
     */
    @Test
    public void testGameFlow() {
        // Create a game instance
        Game game = new Game();
        
        // Verify that game can be started and ended without exceptions
        assertDoesNotThrow(() -> game.startGame());
        assertDoesNotThrow(() -> game.endGame());
    }

    /**
     * Test the core rule validation functionality.
     * This verifies that the rules engine correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test that a move in an empty cell is valid
        assertTrue(rules.isValidMove(7, 7), "Move at center of board should be valid");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 5), "Move with negative row should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Move beyond board size should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Move with negative column should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Move beyond board size should be invalid");
        
        // Test that a move on an occupied cell is invalid
        rules.placeMove(7, 7); // Place a move
        assertFalse(rules.isValidMove(7, 7), "Move on occupied cell should be invalid");
    }
}