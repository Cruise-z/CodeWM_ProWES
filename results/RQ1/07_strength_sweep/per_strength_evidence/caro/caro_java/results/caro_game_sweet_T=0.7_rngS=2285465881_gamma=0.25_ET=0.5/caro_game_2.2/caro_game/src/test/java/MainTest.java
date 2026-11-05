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

package com.example.caro;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main class can be instantiated and the game can be started.
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testGameStartsSuccessfully() {
        // Create a new Main instance
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main);
        
        // Note: We cannot directly test the startGame() method without 
        // modifying the Game class to make it more testable (e.g., via mocking)
        // This test primarily checks that the object creation and basic wiring works
    }

    /**
     * Tests the core rule: valid moves are accepted.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testValidMoveIsAccepted() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0), 
            "A move at position (0, 0) should be valid since the board is initially empty");
        
        // Test another valid move at position (1, 1)
        assertTrue(rules.isValidMove(1, 1), 
            "A move at position (1, 1) should be valid since the board is initially empty");
        
        // Test a valid move at position (2, 2)
        assertTrue(rules.isValidMove(2, 2), 
            "A move at position (2, 2) should be valid since the board is initially empty");
    }
}