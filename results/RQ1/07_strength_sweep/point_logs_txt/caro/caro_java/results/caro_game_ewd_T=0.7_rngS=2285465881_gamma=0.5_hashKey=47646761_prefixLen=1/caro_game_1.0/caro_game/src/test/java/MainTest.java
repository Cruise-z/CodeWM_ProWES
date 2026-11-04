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
     * Test that the main method can be invoked without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainMethodDoesNotThrow() {
        // This test simply ensures that the main method runs without throwing an exception
        // It does not verify game logic, only that the runtime entry point works
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the basic functionality of the Rules class.
     * Specifically tests the isValidMove method with valid and invalid inputs.
     */
    @Test
    public void testRulesIsValidMove() {
        Rules rules = new Rules();
        
        // Test valid move
        assertTrue(rules.isValidMove(0, 0, 'X'), "Valid move at (0,0) with 'X' should be valid");
        
        // Test invalid move - position out of bounds
        assertFalse(rules.isValidMove(-1, 0, 'X'), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15, 'X'), "Move at (0,15) should be invalid");
        
        // Test invalid move - position occupied
        rules.placeSymbol(0, 0, 'O');
        assertFalse(rules.isValidMove(0, 0, 'X'), "Move at (0,0) should be invalid when occupied");
        
        // Test invalid move - invalid player symbol
        assertFalse(rules.isValidMove(1, 1, 'Z'), "Move with invalid symbol 'Z' should be invalid");
    }
}