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
     * Tests that the main application can be initialized and executed without exceptions.
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainApplicationInitialization() {
        // Verify that we can instantiate the Main class
        assertDoesNotThrow(() -> new Main(), "Main class should be instantiable");

        // Verify that we can instantiate the Game class
        assertDoesNotThrow(() -> new Game(), "Game class should be instantiable");

        // Verify that we can instantiate the Player class
        assertDoesNotThrow(() -> new Player("Test Player"), "Player class should be instantiable");

        // Verify that we can instantiate the Rules class
        assertDoesNotThrow(() -> new Rules(), "Rules class should be instantiable");
    }

    /**
     * Tests the basic validity of a move in the Caro game.
     * This verifies one small core rule: move validation on an empty board.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (7,7) is valid on an empty board
        assertTrue(rules.isValidMove(7, 7), 
                   "Move at position (7,7) should be valid on an empty board");
        
        // Test that a move at position (0,0) is valid on an empty board
        assertTrue(rules.isValidMove(0, 0), 
                   "Move at position (0,0) should be valid on an empty board");
        
        // Test that a move at position (14,14) is valid on an empty board
        assertTrue(rules.isValidMove(14, 14), 
                   "Move at position (14,14) should be valid on an empty board");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 7), 
                    "Move at position (-1,7) should be invalid due to boundary check");
        assertFalse(rules.isValidMove(7, -1), 
                    "Move at position (7,-1) should be invalid due to boundary check");
        assertFalse(rules.isValidMove(15, 7), 
                    "Move at position (15,7) should be invalid due to boundary check");
        assertFalse(rules.isValidMove(7, 15), 
                    "Move at position (7,15) should be invalid due to boundary check");
    }
}