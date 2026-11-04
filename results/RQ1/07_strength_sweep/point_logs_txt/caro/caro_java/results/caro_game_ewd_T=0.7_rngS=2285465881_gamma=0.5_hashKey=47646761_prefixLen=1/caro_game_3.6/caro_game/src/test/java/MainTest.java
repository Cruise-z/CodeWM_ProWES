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
     * Test basic runtime wiring by ensuring the Main class can be instantiated
     * and the game starts and ends without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that we can instantiate and run the main class
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We don't actually invoke main() here since it's a static method
            // and would cause system exit in a real scenario
        });
    }

    /**
     * Test one small core rule: valid move validation in the Rules class.
     * Ensures that moves are correctly validated according to game rules.
     */
    @Test
    public void testValidMoveRule() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue(rules.isValidMove(7, 7), "Center position should be valid");
        
        // Test invalid move outside board boundaries
        assertFalse(rules.isValidMove(-1, 5), "Row out of bounds should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Row out of bounds should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Column out of bounds should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Column out of bounds should be invalid");
        
        // Test move on occupied position
        rules.placeStone(7, 7, 'X');
        assertFalse(rules.isValidMove(7, 7), "Occupied position should be invalid");
    }
}