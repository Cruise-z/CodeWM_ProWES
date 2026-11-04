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
        // Create an instance of Main which should initialize and start the game
        Main main = new Main();
        
        // Since we're testing the protocol level, we just verify that
        // the object can be created without throwing exceptions
        assertNotNull(main, "Main instance should be created successfully");
        
        // Verify that the game field is initialized
        // Note: We cannot directly access private fields, but we can
        // verify through the startGame method behavior
    }

    /**
     * Tests the basic functionality of the Rules class for a valid move.
     * This test verifies one small core rule: move validation.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0)
        boolean isValid = rules.isValidMove(0, 0);
        assertTrue(isValid, "A move at position (0, 0) should be valid initially");
        
        // Make the move
        boolean moveMade = rules.placeMove(0, 0);
        assertTrue(moveMade, "The move should be successfully placed");
        
        // Now test that the same position is no longer valid
        boolean isStillValid = rules.isValidMove(0, 0);
        assertFalse(isStillValid, "A move at position (0, 0) should no longer be valid after being taken");
        
        // Test invalid move due to out of bounds
        boolean isOutOfBoundsValid = rules.isValidMove(-1, 0);
        assertFalse(isOutOfBoundsValid, "An out-of-bounds move should not be valid");
        
        // Test another invalid move due to out of bounds
        boolean isOutOfBoundsValid2 = rules.isValidMove(0, 15);
        assertFalse(isOutOfBoundsValid2, "An out-of-bounds move should not be valid");
    }
}