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
     * Tests that the Main class can be instantiated and executed without exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testMainExecution() {
        // This test ensures that the Main class can be executed
        // without throwing any exceptions during the basic setup
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the Rules class.
     * Specifically tests the isValidMove method with a valid move.
     */
    @Test
    public void testRulesValidMove() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) with player symbol 'X'
        boolean result = rules.isValidMove(0, 0, 'X');
        
        // Verify that the move is valid
        assertTrue(result, "A move at an empty position should be valid");
    }
}