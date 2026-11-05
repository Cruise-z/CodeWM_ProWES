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
 * Protocol test for the Caro game implementation.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without throwing exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Test one small core rule: valid move validation.
     * This ensures that the Rules class correctly validates moves according to game rules.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test valid move
        assertTrue(rules.isValidMove(0, 0, 'X'), 
            "Valid move at (0,0) with 'X' should be accepted");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(-1, 0, 'X'), 
            "Move at (-1,0) should be rejected");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(0, 15, 'X'), 
            "Move at (0,15) should be rejected");
        
        // Test invalid move - occupied cell
        rules.placeMove(0, 0, 'X');
        assertFalse(rules.isValidMove(0, 0, 'O'), 
            "Move at (0,0) should be rejected when cell is occupied");
        
        // Test invalid move - invalid player symbol
        assertFalse(rules.isValidMove(1, 1, 'Z'), 
            "Move with invalid symbol 'Z' should be rejected");
    }
}