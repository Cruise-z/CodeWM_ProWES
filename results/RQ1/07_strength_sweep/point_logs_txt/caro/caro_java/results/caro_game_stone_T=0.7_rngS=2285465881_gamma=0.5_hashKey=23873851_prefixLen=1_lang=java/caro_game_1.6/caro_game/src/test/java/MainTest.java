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

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be instantiated and run without throwing exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that Main can be instantiated and its main method can be called
        // without throwing exceptions. This is a basic sanity check.
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests a small core rule: the ability to validate a move in the game.
     * This verifies the functionality of the Rules class.
     */
    @Test
    public void testRulesMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid move (within bounds and empty cell)
        assertTrue(rules.isValidMove(0, 0), "Valid move at (0,0) should be accepted");
        
        // Test invalid move (out of bounds)
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be rejected");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be rejected");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be rejected");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be rejected");
        
        // Test invalid move (occupied cell)
        rules.placeMark(0, 0, 'X'); // Place a mark at (0,0)
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be rejected after being occupied");
    }
}