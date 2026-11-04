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
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Since startGame and endGame currently only print messages,
            // we just verify they don't throw exceptions
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: move validation in the Rules class.
     * Specifically checks that invalid moves are correctly rejected.
     */
    @Test
    public void testMoveValidation() {
        // Create a Rules instance to test
        Rules rules = new Rules();
        
        // Test invalid move: position outside board boundaries
        assertFalse(rules.isValidMove(-1, 0, 'X'), 
            "Move at negative row should be invalid");
        assertFalse(rules.isValidMove(0, -1, 'X'), 
            "Move at negative column should be invalid");
        assertFalse(rules.isValidMove(15, 0, 'X'), 
            "Move beyond board size should be invalid");
        assertFalse(rules.isValidMove(0, 15, 'X'), 
            "Move beyond board size should be invalid");
        
        // Test invalid move: position already occupied
        rules.makeMove(7, 7, 'X');
        assertFalse(rules.isValidMove(7, 7, 'O'), 
            "Move on occupied position should be invalid");
        
        // Test invalid move: invalid player symbol
        assertFalse(rules.isValidMove(0, 0, 'Z'), 
            "Invalid player symbol should be rejected");
        
        // Test valid move: within bounds, unoccupied, valid symbol
        assertTrue(rules.isValidMove(0, 0, 'X'), 
            "Valid move should be accepted");
        assertTrue(rules.isValidMove(14, 14, 'O'), 
            "Valid move at edge should be accepted");
    }
}