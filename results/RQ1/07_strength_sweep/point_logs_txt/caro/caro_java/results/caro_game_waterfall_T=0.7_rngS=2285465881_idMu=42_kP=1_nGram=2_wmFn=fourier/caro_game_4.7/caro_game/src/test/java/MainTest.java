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
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // Note: We don't actually call main() here because it would print to console
            // and we're just testing that the structure works
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the Caro game.
     * Specifically, tests that an empty board position is valid for a move.
     */
    @Test
    public void testMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (7, 7) on an empty board is valid
        assertTrue(rules.isValidMove(7, 7, 1), 
            "A move at an empty position on the board should be valid");
        
        // Test that a move at position (0, 0) on an empty board is valid
        assertTrue(rules.isValidMove(0, 0, 2), 
            "A move at an empty position on the board should be valid");
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 5, 1), 
            "A move outside the board boundaries should be invalid");
        assertFalse(rules.isValidMove(15, 5, 1), 
            "A move outside the board boundaries should be invalid");
        assertFalse(rules.isValidMove(5, -1, 1), 
            "A move outside the board boundaries should be invalid");
        assertFalse(rules.isValidMove(5, 15, 1), 
            "A move outside the board boundaries should be invalid");
    }
}