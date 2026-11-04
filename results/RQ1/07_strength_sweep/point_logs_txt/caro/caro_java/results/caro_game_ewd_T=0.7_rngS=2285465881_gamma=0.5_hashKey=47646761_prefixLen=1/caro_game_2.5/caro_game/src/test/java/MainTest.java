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
     * This verifies the basic runtime wiring of the application.
     */
    @Test
    public void testMainExecution() {
        // This test mainly ensures that the Main class can run without throwing
        // exceptions, verifying basic runtime wiring
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests the basic functionality of the Rules class for move validation.
     * Specifically tests that an empty board position is valid for a move.
     */
    @Test
    public void testRulesValidMove() {
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid on an empty board
        assertTrue(rules.isValidMove(0, 0), 
            "Position (0, 0) should be valid on an empty board");
        
        // Test that a move at position (7, 7) is valid on an empty board
        assertTrue(rules.isValidMove(7, 7), 
            "Position (7, 7) should be valid on an empty board");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0), 
            "Position (-1, 0) should be invalid due to negative row");
        assertFalse(rules.isValidMove(0, -1), 
            "Position (0, -1) should be invalid due to negative column");
        assertFalse(rules.isValidMove(15, 0), 
            "Position (15, 0) should be invalid due to exceeding row boundary");
        assertFalse(rules.isValidMove(0, 15), 
            "Position (0, 15) should be invalid due to exceeding column boundary");
    }
}