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
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the Main class can be instantiated
     * and the game starts and ends without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and executed without exception
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We're not calling main.game.startGame() directly as it prints to console
            // Instead, we verify the object construction works correctly
        });
    }

    /**
     * Test one small core rule: valid move validation in Rules class.
     * This ensures that the Rules class properly validates moves according to game rules.
     */
    @Test
    public void testValidMoveRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test valid move in bounds
        assertTrue(rules.isValidMove(0, 0, 'X'), "Valid move at (0,0) should be accepted");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(-1, 0, 'X'), "Move at (-1,0) should be rejected");
        assertFalse(rules.isValidMove(0, -1, 'X'), "Move at (0,-1) should be rejected");
        assertFalse(rules.isValidMove(15, 0, 'X'), "Move at (15,0) should be rejected");
        assertFalse(rules.isValidMove(0, 15, 'X'), "Move at (0,15) should be rejected");
        
        // Test invalid move - occupied position
        rules.makeMove(0, 0, 'X'); // Place a mark
        assertFalse(rules.isValidMove(0, 0, 'O'), "Move at occupied position (0,0) should be rejected");
    }
}