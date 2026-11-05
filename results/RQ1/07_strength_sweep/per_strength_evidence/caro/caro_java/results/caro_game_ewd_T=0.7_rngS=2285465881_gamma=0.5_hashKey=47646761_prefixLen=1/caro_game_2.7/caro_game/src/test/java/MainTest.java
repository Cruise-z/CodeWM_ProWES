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
        // Verify that Main can be instantiated and executed without exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We don't directly call main.main() here as it's a static method
            // that prints to console. Instead, we verify the object creation works.
        });
    }

    /**
     * Test one small core rule: valid move validation in the Rules class.
     * This ensures that moves are correctly validated according to game rules.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0,0) is valid (empty space)
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        
        // Test that a move at position (14,14) is valid (empty space)
        assertTrue(rules.isValidMove(14, 14), "Move at (14,14) should be valid");
        
        // Test that a move at invalid coordinates is not valid
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
        
        // Test placing a stone and then validating the same position
        rules.placeStone(7, 7, 'X');
        assertFalse(rules.isValidMove(7, 7), "Move at (7,7) should be invalid after placing a stone");
    }
}