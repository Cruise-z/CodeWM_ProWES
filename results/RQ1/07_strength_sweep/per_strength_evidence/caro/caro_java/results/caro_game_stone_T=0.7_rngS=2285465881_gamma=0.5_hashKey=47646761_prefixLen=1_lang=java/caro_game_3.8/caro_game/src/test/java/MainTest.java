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
     * Tests that the main entry point can be executed without exceptions.
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainEntry() {
        // This test mainly ensures that the Main class can be instantiated and run
        // without throwing exceptions. It doesn't verify game logic deeply.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests a small core rule: valid move validation.
     * Verifies that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMove() {
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), "Center position should be valid");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(-1, 5), "Negative row should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Row exceeding board size should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Negative column should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Column exceeding board size should be invalid");
        
        // Test invalid move - occupied position
        rules.placeStone(7, 7);
        assertFalse(rules.isValidMove(7, 7), "Occupied position should be invalid");
    }
}